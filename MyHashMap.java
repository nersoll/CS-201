import java.util.ArrayList;
class MyHashmap<K, V>{
    
    private static class Entry<K, V> {
        K key;
        V value;
        boolean deleted;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.deleted = false;
        }
    }

    private ArrayList<Entry<K, V>> table;
    private int capacity;
    private int size;
    private int used;

    private static final int IN_CAPACITY = 11;

    int size(){ return data.size(); }
    boolean isEmpty(){ return data.isEmpty(); }

    void put(PeopleRecord item){
        data.add(item);
    }

    PeopleRecord get(int index){
        if (index < 0 || index >= data.size()){
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        return data.get(index);
    }

    void remove(int index){
        if (index < 0 || index >= data.size()){
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        data.remove(index);
    }

    private int hash(int key){
        return key % data.size();
    }
    private int QuadraticProbing(int k, int i){
        return (k + i*i) % data.size();
    }

    private void resize(){
        ArrayList<PeopleRecord> nw = new ArrayList<>(size() * 2);
        for (PeopleRecord item : data){
            nw.add(item);
        }
        data = nw;
    }
}
