import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;

public class DatabaseProcessing {
    private MyBST bst;


    public DatabaseProcessing() {
        bst = new MyBST();
    }
    //reading data from a file and inserting it into the BST
    public void loadDataFromFile(String filename) throws Exception {
       File file = new File(fileName);
       Scanner input = new Scanner(file);
       while(input.hasNextLine()){
        String line = input.nextLine();
        String[] dataNum = line.split(";", -1);
        
        if(data.length != 13){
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
}  