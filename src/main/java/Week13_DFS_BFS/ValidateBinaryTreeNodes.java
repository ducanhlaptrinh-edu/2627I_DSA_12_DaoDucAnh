package Week13_DFS_BFS;

import java.util.LinkedList;
import java.util.Queue;

class ValidateBinaryTreeNodes {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        // code here
        int[] parentCount = new int[n];
        for(int i = 0; i < n; i++){
            int left = leftChild[i];
            int right = rightChild[i];
            if(left != -1){
                parentCount[left]++;
                if(parentCount[left] > 1) return false;
            }
            if(right != -1){
                parentCount[right]++;
                if(parentCount[right] > 1) return false;
            }
        }
        int root = -1;
        for(int i = 0; i < n; i++){
            if(parentCount[i] == 0){
                if(root != -1){
                    return false;
                }
                root = i;
            }
        }
        if(root == -1) return false;
        // bfs
        int count = 0;
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.add(root);
        visited[root] = true;
        while(!q.isEmpty()){
            int cur = q.poll();
            count++;
            int left = leftChild[cur];
            int right = rightChild[cur];
            if(left != -1){
                if(visited[left]) return false;
                visited[left] = true;
                q.add(left);
            }
            if(right != -1){
                if(visited[right]) return false;
                visited[right] = true;
                q.add(right);
            }
        }
        return count == n;
    }
}