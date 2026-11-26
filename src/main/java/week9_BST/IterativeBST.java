package week9_BST;

import java.util.LinkedList;
import java.util.Queue;

public class IterativeBST <Key extends Comparable<Key>,Value> {
    private class Node{
        Key key;
        Value value;
        Node left, right;
        int size;
    }
    private Node root;

    public int size(Node x){
        if(x == null) return 0;
        return x.size;
    }
    public Key min(){
        if(root == null) return null;
        Node x = root;
        while(x.left != null){
            x = x.left;
        }
        return x.key;
    }
    public Key max(){
        if(root == null) return null;
        Node x = root;
        while(x.right != null){
            x = x.right;
        }
        return x.key;
    }

    // the biggest key <= specific key;
    public Key floor(Key key){
        if(root == null) return null;
        Key tmp = null;
        Node x = root;
        while(x != null){
            int cmp = key.compareTo(x.key);
            if(cmp == 0) return x.key;
            if(cmp < 0) x = x.left ;
            else{
                tmp = x.key;
                x = x.right;
            }
        }
        return tmp;
    }

    // the smallest key >= specific key;
    public Key ceiling(Key key){
        if(root == null) return null;
        Key tmp = null;
        Node x = root;
        while(x != null){
            int cmp = key.compareTo(x.key);
            if(cmp == 0) return x.key;
            else if(cmp > 0) x = x.right;
            else {
                tmp = x.key;
                x = x.left;
            }
        }
        return tmp;
    }

    public int rank(Key key){
        Node x = root;
        int currentRank = 0;
        while(x != null){
            int cmp = key.compareTo(x.key);
            if(cmp < 0) x = x.left;
            else if(cmp > 0){
                currentRank += size(x.left) + 1;
                x = x.right;
            }else{
                currentRank += size(x.left);
                return currentRank;
            }
        }
        return currentRank;
    }

    // k-indexed (0-indexed array corresponds how many keys less than current key);
    public Key select(int k){
        Node x = root;
        while(x != null){
            int leftSize = size(x.left);
            if(leftSize > k){
                x = x.left;
            }else if(leftSize < k){
                k = leftSize - 1;
                x = x.right;
            }else{
                return x.key;
            }
        }
        return null;
    }
    public Iterable<Key> keys(Key lo, Key hi){
        Queue<Key> queue = new LinkedList<>();
        keys(root, queue, lo, hi);
        return queue;
    }
    private void keys(Node x, Queue<Key> queue, Key lo, Key hi){
        if(x == null) return;
        int cmpLo = lo.compareTo(x.key);
        int cmpHi = hi.compareTo(x.key);
        if(cmpLo < 0) keys(x.left, queue, lo, hi);
        if(cmpLo >= 0 && cmpHi <= 0) queue.add(x.key);
        if(cmpHi > 0) keys(x.right, queue, lo, hi);
    }
}
