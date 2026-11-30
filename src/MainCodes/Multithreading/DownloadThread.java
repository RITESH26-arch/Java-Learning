public class DownloadThread extends Thread {
    public void run(){
        for(int i=0;i<6;i++){
            System.out.println(Thread.currentThread().getName());
            System.out.println("Downloading : " + i);
        }
    }
}
