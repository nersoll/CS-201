
import java.util.ArrayList;
import java.util.Comparator;

public class main {
    public static void main(String[] args) {
    }
    private class Test {
        public void test() {
            PeopleRecord record = new PeopleRecord("John Doe", 30, "123 Main St");
            System.out.println("Name: " + record.getName());
            System.out.println("Age: " + record.getAge());
            System.out.println("Address: " + record.getAddress());
        }
    }
}
class PeopleRecord{
    private String name;
    private String surname;
    private String work;
    private String address;
    private String city;
    private String state;
    private String phone;
    private String email;
    private String website;
    //constructor class will starts here
    PeopleRecord(String name, String surname, String work, String address, String city, String state, String phone, String email, String website){
        this.name = name;
        this.surname = surname;
        this.work = work;
        this.address = address;
        this.city = city;
        this.state = state;
        this.phone = phone;
        this.email = email;
        this.website = website;
    }
    //getters class will starts here 
    public String getName(){
        return name;
    }
    public String getSurname(){
        return surname;
    }
    public String getWork(){
        return work;
    }
    public String getAddress(){
        return address;
    }
    public String getCity(){
        return city;
    }
    public String getState(){
        return state;
    }
    public String getPhone(){
        return phone;
    }
    public String getEmail(){
        return email;
    }
    public String getWebsite(){
        return website;
    }

    //compareTo method will starts here
    public int compareTo(PeopleRecord other){
        int answer = this.name.compareTo(other.name);
        if(answer == 0){
            answer = this.surname.compareTo(other.surname);
        }
        return answer;
    }
}

class MyHeap<PeopleRecord> {
    private ArrayList<PeopleRecord> data = new ArrayList<>();

    int size() { return data.size(); }
    boolean isEmpty() { return data.isEmpty(); }

    PeopleRecord peek() {
        if (data.isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        return data.get(0);
    }

    void insert(PeopleRecord item) {
        data.add(item);
        siftUp(data.size() - 1);
    }

    PeopleRecord remove() {
        if (data.isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        PeopleRecord root = data.get(0);
        if (data.size() == 1) {
            data.remove(0);
        } else {
            data.set(0, data.get(data.size() - 1));
            data.remove(data.size() - 1);
            siftDown(0);
        }
        return root;
    }

    private void siftUp(int i) {
        while(i > 0){
            int p = (i - 1) / 2;
            if(data.get(i).compareTo(data.get(p)) < 0){
                swap(i, p);
                i = p;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        PeopleRecord tmp = data.get(i);
        data.set(i, data.get(j));
        data.set(j, tmp);
    }
    private void siftDown(int i){
        int lChild = i*2 + 1;
        int rChild = i * 2 + 2;
        int smallest = i;
        if(lChild < data.size() && data.get(lChild).compareTo(data.get(smallest)) < 0){
            smallest = lChild;
        }
        if(rChild < data.size() && data.get(rChild).compareTo(data.get(smallest)) < 0){
            smallest = rChild;
        }
        if(smallest != i){
            swap(i, smallest);
            siftDown(smallest);
        }
    }
}

class MyHashmap<PeopleRecord> {
    private ArrayList<PeopleRecord> data = new ArrayList<>();

    int size() { return data.size(); }
    boolean isEmpty() { return data.isEmpty(); }

    void put(PeopleRecord item) {
        data.add(item);
    }

    PeopleRecord get(int index) {
        if (index < 0 || index >= data.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        return data.get(index);
    }

    void remove(int index) {
        if (index < 0 || index >= data.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        data.remove(index);
    }

}

class DatabaseProcessing{

}
