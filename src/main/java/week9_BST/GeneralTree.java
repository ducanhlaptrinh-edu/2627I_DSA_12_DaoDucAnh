package week9_BST;

public class GeneralTree {
    private TreeNode[] nodes;
    private int size;
    private class TreeNode {
        Object data;
        int firstChild;
        int nextSibling;

        public TreeNode(Object data) {
            this.data = data;
            this.firstChild = -1;
            this.nextSibling = -1;
        }
    }
    public GeneralTree(int capacity) {
        nodes = new TreeNode[capacity];
        size = 0;
    }

    public int addNode(Object data) {
        if (size >= nodes.length) throw new RuntimeException("Full");
        nodes[size] = new TreeNode(data);
        return size++;
    }

    public void setFirstChild(int parentIndex, int childIndex) {
        nodes[parentIndex].firstChild = childIndex;
    }

    public void setNextSibling(int leftSiblingIndex, int rightSiblingIndex) {
        nodes[leftSiblingIndex].nextSibling = rightSiblingIndex;
    }

    public int findFirstChild(int u) {
        if (u < 0 || u >= size) return -1;
        return nodes[u].firstChild;
    }

    public int findNextSibling(int u) {
        if (u < 0 || u >= size) return -1;
        return nodes[u].nextSibling;
    }

    public int findParent(int u) {
        if (u <= 0 || u >= size) return -1;

        for (int i = 0; i < size; i++) {
            int currentChild = nodes[i].firstChild;
            while (currentChild != -1) {
                if (currentChild == u) {
                    return i;
                }
                currentChild = nodes[currentChild].nextSibling;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        GeneralTree tree = new GeneralTree(10);

        int nodeA = tree.addNode("A");
        int nodeB = tree.addNode("B");
        int nodeC = tree.addNode("C");
        int nodeD = tree.addNode("D");
        int nodeE = tree.addNode("E");
        int nodeF = tree.addNode("F");
        int nodeG = tree.addNode("G");

        tree.setFirstChild(nodeA, nodeB);
        tree.setNextSibling(nodeB, nodeC);
        tree.setNextSibling(nodeC, nodeD);

        tree.setFirstChild(nodeB, nodeE);
        tree.setNextSibling(nodeE, nodeF);

        tree.setFirstChild(nodeD, nodeG);

        System.out.println(tree.findFirstChild(0));
        System.out.println(tree.findNextSibling(1));
        System.out.println(tree.findNextSibling(3));
        System.out.println(tree.findParent(5));
        System.out.println(tree.findParent(6));
        System.out.println(tree.findParent(0));
    }
}