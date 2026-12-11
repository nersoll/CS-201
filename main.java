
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

class MyHeap<T> {
    private ArrayList<T> data = new ArrayList<>();


    int size() { return data.size(); }
    boolean isEmpty() { return data.isEmpty(); }

    T peek() {
        if (data.isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        return data.get(0);
    }

    void insert(T item) {
        data.add(item);
        siftUp(data.size() - 1);
    }

    T remove() {
        if (data.isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        T root = data.get(0);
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
        // TODO: while i > 0 and data[i] comes before data[parent]: swap, i = parent
    }

    private void siftDown(int i) {
        // TODO: find the "smaller" child (check that the right child exists!)
        // if that child comes before data[i]: swap, continue; else stop
    }

    private void swap(int i, int j) {
        // TODO: use data.set(...)
    }
}

class MyHashmap {

}

class DatabaseProcessing{

}
