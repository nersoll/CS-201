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
    //Reference: L5-5 Heap, PriorityQueue, slide 28
    public ArrayList<PeopleRecord> sort(){
        ArrayList<PeopleRecord> records = bst.getAllRecords();
        ArrayList<PeopleRecord> srRecords = new ArrayList<>();

        MyHeap heap = new MyHeap();

        //insert all unordered items into the heap
        for(int i = 0; i < records.size(); i++){
            heap.insert(records.get(i));
        }

        //repeatedly remove items in sr order
        while(!heap.isEmpty()){
            srRecords.add(heap.remove());
        }

        return srRecords;
    }

    public ArrayList<String> getMostFrequentWords(int count, int len) throws ShortLengthException {

            if(len < 3){
                throw new ShortLengthException("Length must be at least 3");
            }
            //myhashmap to store the words and their frequencies
            MyHashMap<String, Integer> map = new MyHashMap<>();
            //get all records from the BST
            ArrayList<PeopleRecord> records = bst.getAllRecords();
            ArrayList<String> words = new ArrayList<>();
            ArrayList<String> result = new ArrayList<>();
            //this for loop will go through all the records and get the words from the name, surname, work, address, city, county, state fields
            for(int i = 0; i < records.size(); i++){
                PeopleRecord record = records.get(i);
                //declare an array of strings to hold the fields we want to check for words
                String[] fields = {
                    record.getName(),
                    record.getSurname(),
                    record.getWork(),
                    record.getAddress(),
                    record.getCity(),
                    record.getCounty(),
                    record.getState()
                };
                //should work now with the new fields added to the PeopleRecord class
                for(int j = 0; j < fields.length; j++){
                    String[] word = fields[j].toLowerCase().split("[^a-z]+");
                    //this for loop will go through all the words in the fields and add them to the hashmap if they are at least len characters long
                    for(int k = 0; k < word.length; k++){
                        if(word[k].length() >= len){//this if statement will check if the word is at least len characters long

                            Integer frequency = map.get(word[k]);
                            //and this if statement will check if the word is already in the hashmap and if it is it will increment the frequency by 1
                            if(frequency == null){
                                map.put(word[k], 1);
                                words.add(word[k]);
                            } else {
                                map.put(word[k], frequency + 1);
                            }
                        }
                    }
                }
                
        }

        //goal is to find the most frequent words
        //we need to select the top count words and their frequencies

        for(int i = 0; i < count && !words.isEmpty(); i++){
            int maxIndex = 0;

            for(int j = 1; j < words.size(); j++){
                if(map.get(words.get(j)) > map.get(words.get(maxIndex))){
                    maxIndex = j;
                }
            }

            String topWord = words.get(maxIndex);
            result.add(topWord + ": " + map.get(topWord));
            words.remove(maxIndex);
        }

        return result;
    }
    //main method for testing
    
    public static void main(String[] args) throws Exception {
        DatabaseProcessing db = new DatabaseProcessing();

        //init bst and hashmap
        System.out.println("--- init ---");
        // loadData + getInfo
        db.loadData("people.txt");
        int[] info = db.bst.getInfo();
        System.out.println("Nodes: " + info[0] + " = 500?, height: " + info[1]);

        // search for several cases and check the size of the returned arraylist
        System.out.println("\n--- search ---");
        System.out.println("James Butt: " + db.search("James", "Butt").size() + " = 1?");
        System.out.println("Minna Amigon: " + db.search("Mina", "Amigon").size() + " = 1?");
        System.out.println("John Doe: " + db.search("John", "Doe").size() + " = 0?");

        // Sort records and print top 5
        System.out.println("\n--- sort ---");
        ArrayList<PeopleRecord> sr = db.sort();
        for (int i = 0; i < 5; i++) {
            System.out.println(sr.get(i).getName() + " " + sr.get(i).getSurname());
        }
        boolean ok = sr.size() == 500;
        for (int i = 1; i < sr.size(); i++) {
            if (sr.get(i - 1).getName().compareTo(sr.get(i).getName()) > 0) {
                ok = false;
            }
        }
        System.out.println("500 records in alphabetical order: " + ok);

        // getMostFrequentWords + exception
        System.out.println("\n--- getMostFrequentWords(10, 4) ---");
        System.out.println(db.getMostFrequentWords(10, 4));
        
        try {
            db.getMostFrequentWords(10, 2);
            System.out.println("ShortLengthException thrown: false");
        } catch (ShortLengthException e) {
            System.out.println("ShortLengthException thrown: true (" + e.getMessage() + ")");
        }

        // MyHashmap tests
        System.out.println("\n--- MyHashmap ---");
        MyHashMap<String, Integer> map = new MyHashMap<>();
        for (int i = 0; i < 100; i++) {
            map.put("key" + i, i);    // 100 keys -> collisions and resizing
        }
        map.put("key5", 555);
        map.delete("key3");
        System.out.println("get(key49) = " + map.get("key49") + " = 49?");
        System.out.println("get(key5) = " + map.get("key5") + " = 555?");
        System.out.println("search(key3) after delete = " + map.search("key3") + " = false?");
        System.out.println("size = " + map.size() + " = 99?");

        // bonus: sort by birthday + comparatore
        System.out.println("\n--- bonus: 3 oldest people ---");
        MyHeap byAge = new MyHeap(PeopleRecord.BY_BIRTHDAY);
        for (PeopleRecord p : sr) {
            byAge.insert(p);
        }
        for (int i = 0; i < 3; i++) {
            PeopleRecord p = byAge.remove();
            System.out.println(p.getName() + " " + p.getSurname() + " " + p.getBirthday());
        }

        // bonus: draw the top 3 levels of the BST
        System.out.println("\n--- bonus: BST top levels (print from left to right) ---");
        db.bst.printTree(3);
    }
}
