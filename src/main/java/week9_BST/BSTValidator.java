package week9_BST;

public class BSTValidator <Key extends Comparable<Key>,Value> {
    private class Node{
        private Key key;
        private Value value;
        private Node left, right;
        private int count;
        public Node(Key key, Value value, int count){
            this.key = key;
            this.value = value;
            this.count = count;
        }
    }
    private Node root;
    public boolean isBST(){
        return isBST(root, null, null);
    }
    private boolean isBST(Node x , Key min, Key max){
        if(x == null){return true;}
        if(min != null && x.key.compareTo(min) <= 0) return false;
        if(max != null && x.key.compareTo(max) >= 0) return false;
        return isBST(x.left, min, x.key) && isBST(x.right, x.key, max);
    }
}
