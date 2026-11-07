package week3_stacks_queues;

import java.util.NoSuchElementException;

public class Queue {
    Stack mainS = new Stack();
    Stack extraS = new Stack();
    public void enqueue(String item){
        mainS.push(item);
    }
    public String dequeue(){
        transfer();
        return extraS.pop();
    }
    public void peek(){
        transfer();
        System.out.println(extraS.peek());
    }
    public int size(){
        return mainS.size() + extraS.size();
    }
    public void transfer(){
        if(extraS.isEmpty()) {
            while (!mainS.isEmpty()) {
                extraS.push(mainS.pop());
            }
            if (extraS.isEmpty()) {
                throw new NoSuchElementException();
            }
        }
    }
}
