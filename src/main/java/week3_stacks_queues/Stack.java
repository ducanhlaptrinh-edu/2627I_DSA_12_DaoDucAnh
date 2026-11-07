package week3_stacks_queues;

public class Stack {
    String[] s = new String[1];
    int N = 0;
    public void resize(int capacity){
        String[] copy = new String[capacity];
        for(int i = 0; i < N; i++){
            copy[i] = s[i];
        }
        s = copy;
    }
    public void push(String item){
        if(N == s.length) resize(2*s.length);
        s[N++] = item;
    }
    public String pop(){
        String item = s[--N];
        if(N > 0 && N == s.length/4){
            resize(s.length/2);
        }
        s[N] = null;
        return item;
    }
    public int size(){
        return N;
    }
    public boolean isEmpty(){return N == 0;}
    public String peek(){
        if(isEmpty()) return null;
        return s[N-1];
    }
}
