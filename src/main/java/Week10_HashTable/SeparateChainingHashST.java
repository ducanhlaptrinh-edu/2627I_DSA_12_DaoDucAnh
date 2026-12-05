package Week10_HashTable;

import java.util.LinkedList;
import java.util.Queue;

public class SeparateChainingHashST<Key,Value>{
    private static final int INIT_CAPACITY = 4;
    private int n; // the number of key-val;
    private int m ; // size of hashtable;
    private Node[] st;

    private static class Node{
        private Object key;
        private Object val;
        private Node next;
        public Node(Object key, Object val, Node next){
            this.key = key;
            this.val = val;
            this.next = next;
        }
    }
    public SeparateChainingHashST(){
        this(INIT_CAPACITY);
    }
    public SeparateChainingHashST(int m){
        this.m = m;
        this.st = new Node[m];
    }
    private int hash(Key key){
        return (key.hashCode() & 0x7fffffff) % m;
    }
    public int size(){
        return n;
    }
    public boolean isEmpty(){
        return size() == 0;
    }
    public boolean contains(Key key){
        if(key == null){ throw new IllegalArgumentException("key can't be null"); }
        return get(key) != null ;
    }

    @SuppressWarnings("unchecked")
    public Value get(Key key){
        if(key == null){ throw new IllegalArgumentException("key can't be null"); }
        int i = hash(key);
        for(Node x = st[i]; x != null; x = x.next){
            if(key.equals(x.key)){
                return (Value) x.val;
            }
        }
        return null;
    }

    public void put(Key key,Value value){
        if(key == null){ throw new IllegalArgumentException("key can't be null"); }
        if(value == null){
            delete(key);
            return;
        }
        if(n >= m*10) resize(2*m);
        int i = hash(key);
        for(Node x = st[i]; x != null; x = x.next){
            if(key.equals(x.key)){
                x.val = value;
                return;
            }
        }
        st[i] = new Node(key, value, st[i]);
        n++;
    }

    public void delete(Key key){
        if(key == null) throw new IllegalArgumentException("key can't be null");
        int i = hash(key);
        st[i] = delete(st[i], key);
        if(m > INIT_CAPACITY && n < 2*m){resize(m/2);}
    }

    private Node delete(Node x, Key key){
        if(x == null) return null;
        if(key.equals(x.key)){
            n--;
            return x.next;
        }
        x.next = delete(x.next, key);
        return x;
    }

    @SuppressWarnings("unchecked")
    public void resize(int newCap){
        SeparateChainingHashST<Key, Value> temp = new SeparateChainingHashST(newCap);
        for(int i = 0; i < m; i++){
            for(Node x = st[i]; x != null; x = x.next){
                temp.put((Key) x.key, (Value) x.val);
            }
        }
        this.m = temp.m;
        this.n = temp.n;
        this.st = temp.st;
    }

    @SuppressWarnings("unchecked")
    public Iterable<Key> keys(){
        Queue<Key> queue = new LinkedList<>();
        for(int i = 0; i < m; i++){
            for(Node x = st[i]; x != null; x = x.next){
                queue.add((Key) x.key);
            }
        }
        return queue;
    }
}
