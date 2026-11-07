package week9_BST;

public class BST<Key extends Comparable<Key>,Value>{
    private Node root;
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
    //auxiliary func : size
    public int size() {return size(root);}
    private int size(Node x){
        if(x == null) return 0;
        return x.count;
    }
    // main func : get
    public Value get(Key key){
        Node x = root;
        while(x != null){
            int cmp = key.compareTo(x.key);
            if(cmp < 0) x = x.left;
            else if(cmp > 0) x = x.right;
            else return x.value;
        }
        return null;
    }
    // main func : put
    public void put(Key key, Value value){
        root = put(root, key, value);
    }
    private Node put(Node x, Key key, Value value){
        if(x == null) return new Node(key, value, 1);
        int cmp = key.compareTo(x.key);
        if(cmp < 0) x.left = put(x.left, key, value);
        else if(cmp > 0) x.right = put(x.right, key, value);
        else x.value = value;
        x.count = size(x.left) + size(x.right) + 1;
        return x;
    }
    // main func : rank
    public int rank(Key key){
        return rank(key, root);
    }
    private int rank(Key key, Node x){
        if(x == null) return 0;
        int cmp = key.compareTo(x.key);
        if(cmp < 0) return rank(key, x.left);
        else if(cmp > 0) return 1 + size(x.left) + rank(key, x.right);
        else return size(x.left); // if equal, the number of smaller is all the left subtree;
    }
    // main func : min
    private Node min(Node x){
        if(x.left == null) return x;
        return min(x.left);
    }
    private Node deleteMin(Node x){
        if(x.left == null) return x.right;
        x.left = deleteMin(x.left);
        x.count = size(x.left) + size(x.right) + 1;
        return x;
    }
    // main func : hibbard delete
    public void delete(Key key){
        root = delete(root, key);
    }
    private Node delete(Node x, Key key){
        if(x == null) return null;
        int cmp = key.compareTo(x.key);
        if(cmp < 0) x.left = delete(x.left, key);
        else if(cmp > 0) x.right = delete(x.right, key);
        else {
            // case 0 and 1 : have no child or only 1
            if(x.left == null) return x.right;
            if(x.right == null) return x.left;
            // case 2 : have two child;
            Node t = x;
            x = min(t.right);
            x.right = deleteMin(t.right);
            x.left = t.left;
        }
        x.count = size(x.left) + size(x.right) + 1;
        return x;
    }
    // inorder traversing of a BST;
    public void morrisInorder(Node root){
        Node current = root;
        while(current != null){
            if(current.left == null){
                System.out.print(current.key + " ");
                current = current.right;
            }
            else{
                // finding predencessor;
                Node pre = current.left;
                while(pre.right != null && pre.right != current){
                    pre = pre.right;
                }
                if(pre.right == null){
                    pre.right = current;
                    current = current.left;
                }else{
                    pre.right = null;
                    System.out.print(current.key + " ");
                    current = current.right;
                }
            }
        }
    }
}
