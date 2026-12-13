import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;

public class DatabaseProcessing {
    private MyBST bst;


    public DatabaseProcessing() {
        bst = new MyBST();
    }
    //reading data from a file and inserting it into the BST
    public void loadData(String fileName) throws Exception {
       File file = new File(fileName);
       Scanner input = new Scanner(file);
       while(input.hasNextLine()){
        String line = input.nextLine();
        String[] dataNum = line.split(";", -1);

        if(dataNum.length != 13){
            continue;
        }
        //creating a new PeopleRecord object and inserting it into the BST
        PeopleRecord record = new PeopleRecord(
            dataNum[0], dataNum[1], dataNum[2], 
            dataNum[3], dataNum[4], dataNum[5], 
            dataNum[6], dataNum[7], dataNum[8], 
            dataNum[9], dataNum[10], dataNum[11], dataNum[12]
        );
        bst.insert(record);
       }
       //closing Scanner for memory saving
       input.close();
    }
    //searching for a record in the BST
    public ArrayList<PeopleRecord> search(String name, String surname) {
        return bst.search(name, surname);
    }

    //heap sort
    public ArrayList<PeopleRecord> sort(){
        ArrayList<PeopleRecord> records = bst.getAllRecords();
        ArrayList<PeopleRecord> sortedRecords = new ArrayList<>();

        MyHeap heap = new MyHeap();

        //insert all unordered items into the heap
        for(int i = 0; i < records.size(); i++){
            heap.insert(records.get(i));
        }

        //repeatedly remove items in sorted order
        while(!heap.isEmpty()){
            sortedRecords.add(heap.remove());
        }

        return sortedRecords;
    }

    public static void main(String[] args) throws Exception {
        DatabaseProcessing db = new DatabaseProcessing();
        db.loadData("people.txt");
        ArrayList<PeopleRecord> results = db.search("James", "Miller");
        for (PeopleRecord record : results) {
            System.out.println(record.getName() + " " + record.getSurname());
        }
    }
}