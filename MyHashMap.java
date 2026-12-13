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
    private int used;
    private int size;
    private int capacity;

    private static final int IN_CAPACITY = 11;

    int size(){
        return size;
    }
    boolean isEmpty(){
        return size == 0;
    }
    int capacity(){
        return capacity;
    }

    public MyHashmap() {
        capacity = IN_CAPACITY;
        table = newHashTable(capacity);
        size = 0;
        used = 0;
    }
    private ArrayList<Entry<K, V>> newHashTable(int c) {
        ArrayList<Entry<K, V>> t = new ArrayList<>(c);
        for (int i = 0; i < c; i++) {
            t.add(null);
        }
        return t;
    }
    
    static int myHash(String s) {
        int code = 0;
        for (int i = 0; i < s.length(); i++) {
            code = 31 * code + s.charAt(i);
        }
        return code;
    }
    private int hash(int key){
        return key % size();
    }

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
