package week9_BST;

import java.util.Scanner;

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution_U6 {
    //AVL

    static class Node {
        int val;
        int ht;
        Node left;
        Node right;

        static Node newNode(int data) {
            Node temp = new Node();
            temp.val = data;
            temp.left = null;
            temp.right = null;
            return temp;
        }


        static int ht_hidden(Node T)
        {
            int lh, rh;
            if (T == null)
            {
                return(0);
            }
            if (T.left == null)
            {
                lh = 0;
            }
            else
            {
                lh = 1 + T.left.ht;
            }
            if (T.right == null)
            {
                rh = 0;
            }
            else
            {
                rh = 1 + T.right.ht;
            }
            if (lh > rh)
            {
                return(lh);
            }
            return(rh);
        }
        static Node rotate_right_hidden(Node x)
        {
            Node y;
            y = x.left;
            x.left = y.right;
            y.right = x;
            x.ht = ht_hidden(x);
            y.ht = ht_hidden(y);
            return(y);
        }
        static Node  rotate_left_hidden(Node x)
        {
            Node y;
            y = x.right;
            x.right = y.left;
            y.left = x;
            x.ht = ht_hidden(x);
            y.ht = ht_hidden(y);
            return(y);
        }
        static Node RR_hidden(Node T)
        {
            T = rotate_left_hidden(T);
            return(T);
        }
        static Node LL_hidden(Node T)
        {
            T = rotate_right_hidden(T);
            return(T);
        }
        static Node LR_hidden(Node T)
        {
            T.left = rotate_left_hidden(T.left);
            T = rotate_right_hidden(T);
            return(T);
        }
        static Node RL_hidden(Node T)
        {
            T.right = rotate_right_hidden(T.right);
            T = rotate_left_hidden(T);
            return(T);
        }
        static int BF_hidden(Node T)
        {
            int lh, rh;
            if (T == null)
            {
                return(0);
            }
            if (T.left == null)
            {
                lh = 0;
            }
            else
            {
                lh = 1 + T.left.ht;
            }
            if (T.right == null)
            {
                rh = 0;
            }
            else
            {
                rh = 1 + T.right.ht;
            }
            return(lh - rh);
        }
        static void inorder_hidden(Node T)
        {
            if (T != null)
            {
                inorder_hidden(T.left);
                // printf("%d(BF=%d) ", T->val, BF_hidden(T));
                System.out.print(T.val+"(BF="+BF_hidden(T)+") ");
                inorder_hidden(T.right);
            }
        }

        static void preorder_hidden(Node T)
        {
            if (T != null)
            {
                System.out.print(T.val+"(BF="+BF_hidden(T)+") ");
                preorder_hidden(T.left);
                preorder_hidden(T.right);
            }
        }



        static Node hiddenInsert(Node T,int x)
        {
            if (T == null)
            {
                T = newNode(x);
            }
            else if (x > T.val)
            {
                T.right = hiddenInsert(T.right, x);
                if (BF_hidden(T) == -2)
                {
                    if (x > T.right.val)
                    {
                        T = RR_hidden(T);
                    }
                    else
                    {
                        T = RL_hidden(T);
                    }
                }
            }
            else if (x < T.val)
            {
                T.left = hiddenInsert(T.left, x);
                if (BF_hidden(T) == 2){
                    if (x < T.left.val)
                    {
                        T = LL_hidden(T);
                    }
                    else
                    {
                        T = LR_hidden(T);
                    }
                }
            }
            T.ht = ht_hidden(T);
            return(T);
        }

	/* Class node is defined as :
    class Node
    	int val;	//Value
    	int ht;		//Height
    	Node left;	//Left child
    	Node right;	//Right child

	*/

        static Node insert(Node root,int val){
            if(root == null){
                Node newNode = new Node();
                newNode.val = val;
                newNode.ht = 0;
                return newNode;
            }
            if(val < root.val) root.left = insert(root.left, val);
            else if(val > root.val) root.right = insert(root.right, val);
            else{
                root.val = val;
            }
            root.ht = Math.max(height(root.left), height(root.right)) + 1;
            int balance = getBalance(root);
            if(balance > 1 && val < root.left.val) return rotageRight(root);
            else if(balance < -1 && val > root.right.val) return rotageLeft(root);
            else if(balance > 1 && val > root.left.val){
                root.left = rotageLeft(root.left);
                return rotageRight(root);
            }
            else if(balance < -1 && val < root.right.val){
                root.right = rotageRight(root.right);
                return rotageLeft(root);
            }
            return root;
        }

        static int height(Node node){
            if(node == null) return -1;
            return node.ht;
        }

        static int getBalance(Node node){
            if(node == null) return 0;
            return height(node.left) - height(node.right);
        }

        static Node rotageLeft(Node h){
            Node x = h.right;
            h.right = x.left;
            x.left = h;
            h.ht = Math.max(height(h.left), height(h.right)) + 1;
            x.ht = Math.max(height(x.left), height(x.right)) + 1;
            return x;
        }
        static Node rotageRight(Node h){
            Node x = h.left;
            h.left = x.right;
            x.right = h;
            h.ht = Math.max(height(h.left), height(h.right)) + 1;
            x.ht = Math.max(height(x.left), height(x.right)) + 1;
            return x;
        }


    }

    public class avl {

        public static void main(String[] args) {
            /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
            int n;
            Scanner in = new Scanner(System.in);
            n=in.nextInt();


            Node root=null;

            for(int i=0;i<n;i++)
            {
                int val;
                val=in.nextInt();
                root=root.hiddenInsert(root,val);
            }
            int nv;
            nv=in.nextInt();
            root=root.insert(root,nv);
            Node.inorder_hidden(root);
            System.out.println("");
            Node.preorder_hidden(root);
            System.out.println("");
        }
    }
}
