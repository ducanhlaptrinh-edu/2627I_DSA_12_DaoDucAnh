package week9_LLRB;

public class RedBlackBST <Key extends  Comparable<Key>, Value> {
    private static final boolean RED = true;
    private static final boolean BLACK = false;
    private Node root;
    private class Node{
        Key key;
        Value value;
        Node left, right;
        boolean color;
        Node(Key key, Value value, boolean color){
            this.key = key;
            this.value = value;
            this.color = color;
        }
    }
    private boolean isRed(Node x){
        if(x == null){return false;} // Null node is always black
        return x.color == RED;
    }
    private Node rotateLeft(Node h){
        Node x = h.right;
        h.right = x.left;
        x.left = h;
        x.color = h.color;
        h.color = RED;
        return x;
    }
    private Node rotateRight(Node h){
        Node x = h.left;
        h.left = x.right;
        x.right = h;
        x.color = h.color;
        h.color = RED;
        return x;
    }
    private void flipColor(Node h){
        h.color = RED;
        h.left.color = BLACK;
        h.right.color = BLACK;
    }
    public void put(Key key, Value value){
        root = put(root, key, value);
        root.color = BLACK; // root node is always black;
    }
    private Node put(Node h, Key key, Value value){
        if(h == null){return new Node(key, value, RED);}
        int cmp = key.compareTo(h.key);
        if(cmp < 0){h.left = put(h.left,key,value);}
        else if(cmp > 0){h.right = put(h.right,key,value);}
        else h.value = value;
        if(isRed(h.right) && !isRed(h.left)) h = rotateLeft(h);
        if(isRed(h.left) && isRed(h.left.left)) h = rotateRight(h);
        if(isRed(h.left) && isRed(h.right)) flipColor(h);
        return h;
    }
}
