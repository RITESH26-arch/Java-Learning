public class TaskMain {
    public static void main(String[] args){
        // Thread task = new Thread(new DownloadTask());
        // task.start();
        // for(int i=0;i<6;i++){
        //    System.out.println("MainThread : " + i);
        // }

        Thread worker = new Thread(new DownloadTask());
        System.out.println(worker.getState());
        System.out.println();

        worker.start();
        System.out.println();

        System.out.println(worker.getState());
        System.out.println();

        for(int i=0;i<6;i++){
           System.out.println("MainThread : " + i);
        }

        try{
            Thread.sleep(4000);
        } catch (InterruptedException e){
            System.out.println(e);
        }
        System.out.println();
        System.out.println(worker.getState());

        
    }
}
