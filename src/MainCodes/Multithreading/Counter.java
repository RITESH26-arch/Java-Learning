public class Counter {
    private int count;

    public synchronized void increment(){ // synchronized is the lock on a method
        count++;
    }

    synchronized int getCount(){
        return count;
    }

}
