import java.util.HashSet;
import java.util.Set;

public class HashMap<K, V> {
    static class Node<K, V> {
        final int hash;
        final K key;
        V value;
        Node<K, V> next;

        Node(int hash, K key, V value) {
            this.hash = hash;
            this.key = key;
            this.value = value;
        }
    }

    private Node<K, V>[] table;
    int tableLength;
    int size;
    int maxBucketSize;
    Set<K> keys;

    public HashMap() {
        @SuppressWarnings("unchecked")
        Node<K, V>[] table = (Node<K, V>[]) new Node[tableLength = 8];
        this.table = table;
        size = 0;
        maxBucketSize = 0;
        keys = new HashSet<>();
    }

    private void updateMaxBucketSize() {
        maxBucketSize = findMaxBucketSize();
    }

    private void grow() {
        int newTableLength = tableLength * 2;
        @SuppressWarnings("unchecked")
        Node<K, V>[] newTable = (Node<K, V>[]) new Node[newTableLength];
        for (int i = 0; i < tableLength; i++) {
            Node<K, V> node = table[i];
            while (node != null) {
                int newIndex = node.hash & (newTableLength - 1);
                Node<K, V> nextNode = node.next;
                if (newTable[newIndex] == null) {
                    newTable[newIndex] = node;
                } else {
                    Node<K, V> newBucket = newTable[newIndex];
                    while (newBucket.next != null) {
                        newBucket = newBucket.next;
                    }
                    newBucket.next = node;
                }
                node.next = null;
                node = nextNode;
            }
        }
        table = newTable;
        tableLength = newTableLength;
        updateMaxBucketSize();
    }


    public boolean put(K key, V value) {
        if (maxBucketSize >= tableLength / 2) {
            grow();
        }

        int hash = key.hashCode();
        int index = hash & (tableLength - 1);
        keys.add(key);

        Node<K, V> bucket = table[index];
        if (bucket == null) {
            table[index] = new Node<>(hash, key, value);
            updateMaxBucketSize();
            size++;
            return true;
        }
        while (true) {
            if (bucket.hash == hash && bucket.key.equals(key)) {
                bucket.value = value;
                return true;
            }
            if (bucket.next == null) break;
            bucket = bucket.next;
        }
        bucket.next = new Node<>(hash, key, value);
        updateMaxBucketSize();
        size++;
        return true;
    }

    public V get(K key) {
        if (key == null || !keys.contains(key)) return null;

        int hash = key.hashCode();
        Node<K, V> bucket = table[hash & (tableLength - 1)];

        while (bucket != null) {
            if (bucket.key.equals(key)) {
                return bucket.value;
            } else {
                bucket = bucket.next;
            }
        }
        return null;
    }

    public boolean remove(K key) {
        for (int i = 0; i < tableLength; i++) {
            Node<K, V> prevNode = null;
            Node<K, V> node = table[i];
            while (node != null) {
                if (key.equals(node.key)) {
                    if (prevNode == null) {
                        table[i] = node.next;
                    } else {
                        prevNode.next = node.next;
                    }
                    node.next = null;
                    keys.remove(key);
                    size--;
                    return true;
                }
                prevNode = node;
                node = node.next;
            }
        }
        updateMaxBucketSize();
        return false;
    }

    private int findMaxBucketSize() {
        int res = 0;
        for (Node<K, V> node : table) {
            int cnt = 0;
            while (node != null) {
                cnt++;
                node = node.next;
            }
            if (cnt > res) {
                res = cnt;
            }
        }
        return res;
    }

    public int getSize() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < tableLength; i++) {
            s.append("bucket ").append(i).append(" - ");
            Node<K, V> node = table[i];
            while (node != null) {
                s.append("k:").append(node.key).append(" v:").append(node.value).append("; ");
                node = node.next;
            }
            s.append("\n");
        }
        return s.toString();
    }
}
