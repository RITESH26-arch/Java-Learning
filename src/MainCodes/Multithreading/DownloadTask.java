class  DownloadTask implements Runnable {
    
    public void run(){
        System.out.println();
        for(int i=0;i<6;i++){
            System.out.println(Thread.currentThread().getName());
            System.out.println("Downloading Task :" + i);
            try{
                Thread.sleep(500);
            } catch (InterruptedException e){
                System.out.println(e);
            }
        }
    }
}
