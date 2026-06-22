
    class DownloadThread extends Thread {
        public void run() {
            for(int i=0;i<7;i++){
                System.out.println(i);
            }
            System.out.println("Downloading file...");
        }
    }

    class MusicThread extends Thread {
        public void run() {
            for(int i=0;i<10;i++){
                if(i%2==0){
                    System.out.println("playing bollywood songs");
                }
                else{
                    System.out.println("playing hollywood songs");
                }
            }
            System.out.println("Playing music...");
        }
    }




