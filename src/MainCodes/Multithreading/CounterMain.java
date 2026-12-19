public class CounterMain {
    public static void main(String [] args){
        Counter c = new Counter();
        Thread t1 = new Thread(new CounterTask(c));
        Thread t2 = new Thread(new CounterTask(c));
        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        } catch (InterruptedException e){
            System.out.println(e);
        }
        System.out.println(c.getCount());
    }
}
