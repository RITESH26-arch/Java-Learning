public class CounterTask implements Runnable {
    private Counter counter;

    public  CounterTask(Counter counter){
            this.counter = counter;
        }

    public void run(){
        for(int i=0; i<10000; i++){
            counter.increment();
        }
    }
}

