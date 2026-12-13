import java.util.ArrayList;
import java.util.Comparator;
class MyHeap {
    private ArrayList<PeopleRecord> data = new ArrayList<>();
    

    //BONUS part
    // by default ordering recordws by name
    private Comparator<PeopleRecord> order = (a, b) -> a.compareTo(b);
    MyHeap() {}
    // sorting by birthday
    MyHeap(Comparator<PeopleRecord> order) { this.order = order; }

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
            if(order.compare(data.get(i), data.get(p)) < 0){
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
        if(lChild < data.size() && order.compare(data.get(lChild), data.get(smallest)) < 0){
            smallest = lChild;
        }
        if(rChild < data.size() && order.compare(data.get(rChild), data.get(smallest)) < 0){
            smallest = rChild;
        }
        if(smallest != i){
            swap(i, smallest);
            siftDown(smallest);
        }
    }
}
