import java.util.ArrayList;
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
