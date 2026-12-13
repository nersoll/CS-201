import java.util.ArrayList;
/*https://www.youtube.com/watch?v=ehktDaIciVE&t=225s #for reference what do I mean
To handle the deletion properly we will use the lazy deletion technique
"Tombstone," I was introduced with this concept in my highschool
and found it quite helpful to implement it here
Basically, it just labeling the removed element as deleted, so that the probing 
can still work for other elements
I will probably recommend for the future classes
to make an emphasis on this material because it is crucial for the quadratic probing
 */
class MyHashMap<K, V>{
    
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
    //classic variables
    private ArrayList<Entry<K, V>> table;
    private int used;
    private int size;
    private int capacity;

    private static final int IN_CAPACITY = 11;
    //classic methods
    int size(){
        return size;
    }
    boolean isEmpty(){
        return size == 0;
    }
    int capacity(){
        return capacity;
    }
    //constructor
    public MyHashMap() {
        capacity = IN_CAPACITY;
        table = newHashTable(capacity);
        size = 0;
        used = 0;
    }
    //helper methods
    private ArrayList<Entry<K, V>> newHashTable(int c) {
        ArrayList<Entry<K, V>> t = new ArrayList<>(c);
        for (int i = 0; i < c; i++) {
            t.add(null);
        }
        return t;
    }
    
    private int myHash(String s) {
        int code = 0;
        for (int i = 0; i < s.length(); i++) {
            code = 31 * code + s.charAt(i);
        }
        // Used to protect from overflow and make the value 
        // non negative
        return Math.floorMod(code, capacity);
    }

    private int QuadraticProbing(int k, int i) {
        // Js quadratic probing function based on the position
        return (int) ((k + (long) i * i) % capacity);
    }

    private int slot(K key) {
        // finds where the key is, returns -1 if its not in the table
        int k = myHash(key.toString());
        for (int i = 0; i < capacity; i++) {
            //we go by capacity times to ensure that all slots were checked
            //more it is unnecessary
            int j = QuadraticProbing(k, i);
            Entry<K, V> entry = table.get(j);

            if (entry == null) {
                // empty cell means the key was never put here
                return -1;
            }
            if (!entry.deleted && entry.key.equals(key)) {
                // found it
                return j;
            }
            // deleted cell or other key, so just keep going
        }
        return -1;
    }

    private int nextPrime(int n) {
        //This function is needed to help resize it
        //appropriately with the least amount of multipliers
        while (!isPrime(n)) {
            n++;
            
        }
        return n;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {

            if (n % i == 0){
                return false;

            } 
        }
        return true;
    }

    // finds first cell where we can put a new key (empty or deleted)
    private int freeSlot(K key) {
        int k = myHash(key.toString());
        for (int i = 0; i < capacity; i++) {
            //find a free spot
            int j = QuadraticProbing(k, i);
            Entry<K, V> entry = table.get(j);
            if (entry == null || entry.deleted) {
                return j;
            }
        }
        return -1; // just to be here. It should never been cz of resizing
    }

    // add new key or replace value if key is already there
    public void put(K key, V value) {
        if (key == null) return;

        // already in the table -> just update value
        int idx = slot(key);
        if (idx != -1) {
            table.get(idx).value = value;
            return;
        }

        // quadratic probing only works good if table is less than half full
        //in the other case it can go for a lot of time to find some free slot
        if (used + 1 > capacity / 2) {
            resize();
        }

        idx = freeSlot(key);
        if (table.get(idx) == null) {
            used++; // new cell taken (reusing deleted cell doesnt change used)
        }
        table.set(idx, new Entry<>(key, value));
        size++;
    }

    public V get(K key) {
        //get values by processing key through hash function in slot
        //return the index value 
        if (key == null) return null;

        int idx = slot(key);
        
        if (idx == -1) {
            return null;
        }
        return table.get(idx).value;
    }

    public boolean search(K key) {
        // returns true if key is in the map, otherwise false :(
        if (key == null){
            return false;
        }
        return slot(key) != -1;
    }

    // lazy delete, we just mark it so probing still works for other keys
    public V delete(K key) {
        if (key == null) return null;
        int idx = slot(key);
        if (idx == -1) {
            return null;
        }
        Entry<K, V> e = table.get(idx);
        e.deleted = true;
        size--;

        return e.value;
    }
     // make table about 2x bigger (prime size) and put everything back
    private void resize() {
        ArrayList<Entry<K, V>> old = table;
        capacity = nextPrime(capacity * 2);
        table = newHashTable(capacity);
        size = 0;
        used = 0;
        for (Entry<K, V> e : old) {
            if (e != null && !e.deleted) { 
                // deleted ones are thrown away here
                put(e.key, e.value);
            }
        }
    }


}
