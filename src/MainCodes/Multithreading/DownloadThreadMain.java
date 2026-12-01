public class DownloadThreadMain {
    public static void main(String[] args){
        DownloadThread d = new DownloadThread();
        d.start(); // --> this starts a new thread so it takes a bit time to start so the " Main Working " thread gets a bit head start 
        d.run(); // --> this is faster as no new thread is created as it is just the normal method 
        for(int i=0;i<6;i++){
            System.out.println("Main working : " +  i);
        }
        
    }    
}
