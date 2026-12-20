package cn.test016.t_collection;

public class MyHashMap<K, V> {
    static final int DEFAULT_INITIAL_CAPACITY = 16;
    static final int MAXIMUM_CAPACITY = 1 << 30;
    static final float DEFAULT_LOAD_FACTOR = 0.75f;
    final float loadFactor;// 默认的扩载因子
    int threshold;// 扩载临界值
    transient Entry<K, V>[] table;
    transient volatile int modCount;
    transient int size;
    public MyHashMap() {
        this.loadFactor = DEFAULT_LOAD_FACTOR;
        threshold = (int) (DEFAULT_INITIAL_CAPACITY * DEFAULT_LOAD_FACTOR);
        table = new Entry[DEFAULT_INITIAL_CAPACITY];
        init();
    }

    void init() {
    }

    public V put(K key, V value) {
        if (key == null)
            return putForNullKey(value);
        int hash = hash(key.hashCode());
        int i = indexFor(hash, table.length);
        for (Entry<K, V> e = table[i]; e != null; e = e.next) {
            Object k;
            if (e.hash == hash && ((k = e.key) == key || key.equals(k))) {
                V oldValue = e.value;
                e.value = value;
                e.recordAccess(this);
                return oldValue;
            }
        }

        modCount++;
        addEntry(hash, key, value, i);
        return null;
    }

    static int indexFor(int h, int length) {
        return h & (length - 1);
    }

    static int hash(int h) {
        h ^= (h >>> 20) ^ (h >>> 12);
        return h ^ (h >>> 7) ^ (h >>> 4);
    }

    private V putForNullKey(V value) {
        for (Entry<K, V> e = table[0]; e != null; e = e.next) {
            if (e.key == null) {
                V oldValue = e.value;
                e.value = value;
                e.recordAccess(this);
                return oldValue;
            }
        }
        modCount++;
        addEntry(0, null, value, 0);
        return null;
    }

    void addEntry(int hash, K key, V value, int bucketIndex) {
        Entry<K, V> e = table[bucketIndex];
        table[bucketIndex] = new Entry<K, V>(hash, key, value, e);
        if (size++ >= threshold)
            resize(2 * table.length);
    }

    void resize(int newCapacity) {
        Entry<K, V>[] oldTable = table;
        int oldCapacity = oldTable.length;
        if (oldCapacity == MAXIMUM_CAPACITY) {
            threshold = Integer.MAX_VALUE;
            return;
        }

        Entry<K, V>[] newTable = new Entry[newCapacity];
        transfer(newTable);
        table = newTable;
        threshold = (int) (newCapacity * loadFactor);
    }

    void transfer(Entry<K, V>[] newTable) {
        Entry<K, V>[] src = table;
        int newCapacity = newTable.length;
        for (int j = 0; j < src.length; j++) {
            Entry<K, V> e = src[j];
            if (e != null) {
                src[j] = null;
                do {
                    int i = indexFor(e.hash, newCapacity);
                    Entry<K, V> next = e.next;
                    e.next = newTable[i];
                    newTable[i] = e;
                    e = next;
                } while (e != null);
            }
        }
    }

    static class Entry<K, V> {
        final K key;
        V value;
        Entry<K, V> next;
        final int hash;

        Entry(int h, K k, V v, Entry<K, V> n) {
            value = v;
            next = n;
            key = k;
            hash = h;
        }
        void recordAccess(MyHashMap<K, V> m) {
        }
    }
    
    public static void main(String[] args) {
        MyHashMap<String, String> my = new MyHashMap<>();
        my.put("1111111", "1111111");
        my.put("2222222", "1111111");
        my.put("3333333", "1111111");
        my.put("4444444", "1111111");
        my.put("5555555", "1111111");
        my.put("6666666", "1111111");
        my.put("7777777", "1111111");
        my.put("8888888", "1111111");
        my.put("9999999", "1111111");
        my.put("0000000", "1111111");
        my.put("aaaaaaa", "1111111");
        my.put("bbbbbbb", "1111111");
        my.put("ccccccc", "1111111");
        my.put("ddddddd", "1111111");
        my.put("eeeeeee", "1111111");
        my.put("fffffff", "1111111");
        my.put("1111111a", "1111111");
        my.put("2222222a", "1111111");
        my.put("3333333a", "1111111");
        my.put("4444444a", "1111111");
        my.put("5555555a", "1111111");
        my.put("6666666a", "1111111");
        my.put("7777777a", "1111111");
        my.put("8888888a", "1111111");
        my.put("9999999a", "1111111");
        my.put("0000000a", "1111111");
        my.put("aaaaaaaa", "1111111");
        my.put("bbbbbbba", "1111111");
        my.put("ccccccca", "1111111");
        my.put("ddddddda", "1111111");
        my.put("eeeeeeea", "1111111");
        my.put("fffffffa", "1111111");
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
}
