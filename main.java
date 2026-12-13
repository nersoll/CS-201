import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws Exception {

        // test loadData
        System.out.println("PROGRAM START: Loading people.txt:");
        DatabaseProcessing db = new DatabaseProcessing();
        db.loadData("people.txt");
        System.out.println("loaded!");

        // also make my own bst and heap so i can test them
        MyBST bst = new MyBST();
        MyHeap heap = new MyHeap();
        Scanner sc = new Scanner(new File("people.txt"));
        int lines = 0;
        while (sc.hasNextLine()) {
            String[] d = sc.nextLine().split(";", -1);
            if (d.length != 13) continue;
            PeopleRecord p = new PeopleRecord(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], d[8], d[9], d[10], d[11], d[12]);
            bst.insert(p);
            heap.insert(p);
            lines++;
        }
        sc.close();
        System.out.println("number of lines in file: " + lines);

        // test getInfo
        System.out.println("\n--- BST info ---");
        int[] info = bst.getInfo();
        System.out.println("nodes: " + info[0]);
        System.out.println("height: " + info[1]);

        // test search
        System.out.println("\n--- Search ---");
        ArrayList<PeopleRecord> res = db.search("James", "Butt");
        System.out.println("James Butt found " + res.size() + " times");
        for (PeopleRecord p : res) {
            System.out.println(p.getName() + " " + p.getSurname() + ", " + p.getWork() + ", " + p.getAddress() + ", " + p.getCity() + ", " + p.getState() + ", " + p.getPhone() + ", " + p.getEmail() + ", " + p.getBirthday());
        }

        res = db.search("James", "Miller"); // this name is in the file more than once
        System.out.println("James Miller found " + res.size() + " times");
        for (PeopleRecord p : res) {
            System.out.println(p.getName() + " " + p.getSurname() + ", " + p.getCity() + ", " + p.getState());
        }

        res = db.search("John", "Doe"); // should not be found
        System.out.println("John Doe found " + res.size() + " times");

        // test sorting with heap
        System.out.println("\n--- Sorting with heap ---");
        System.out.println("heap size: " + heap.size());
        System.out.println("smallest (peek): " + heap.peek().getName() + " " + heap.peek().getSurname());

        ArrayList<PeopleRecord> sorted = new ArrayList<>();
        while (!heap.isEmpty()) {
            sorted.add(heap.remove());
        }
        System.out.println("first 10 people after sorting:");
        for (int i = 0; i < 10; i++) {
            System.out.println((i + 1) + ". " + sorted.get(i).getName() + " " + sorted.get(i).getSurname());
        }

        // check that its actually sorted
        boolean ok = true;
        for (int i = 1; i < sorted.size(); i++) {
            if (sorted.get(i - 1).compareTo(sorted.get(i)) > 0) {
                ok = false;
            }
        }
        System.out.println("is sorted: " + ok);
        System.out.println("heap empty now: " + heap.isEmpty());

        // compare with bst inorder (should be the same order)
        ArrayList<PeopleRecord> all = bst.getAllRecords();
        System.out.println("\n--- BST in order ---");
        System.out.println("first 5 from bst:");
        for (int i = 0; i < 5; i++) {
            System.out.println((i + 1) + ". " + all.get(i).getName() + " " + all.get(i).getSurname());
        }
    }
}