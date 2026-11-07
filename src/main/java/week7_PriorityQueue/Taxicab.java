package week7_PriorityQueue;

public class Taxicab implements Comparable<Taxicab> {
    private int sum;
    private int a;
    private int b;
    public Taxicab(int a, int b) {
        this.a = a;
        this.b = b;
        this.sum = a*a*a + b*b*b;
    }
    public int getSum(){
        return this.sum;
    }
    public int getB(){
        return this.b;
    }
    public int getA(){
        return this.a;
    }
    @Override
    public String toString() {
        return a + "^3 + " + b + "^3";
    }
    @Override
    public int compareTo(Taxicab others){
        if(this.sum < others.sum){return -1;}
        else if(this.sum > others.sum){return 1;}
        return 0;
    }
}
