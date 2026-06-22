public class threadMethods extends Thread {

    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("the value of i is" +i );
            try{
                Thread.sleep(1000);
            }
            catch(Exception e){

            }
        }
    }

    static void main(String[] args) {
        threadMethods m1=new threadMethods();
        m1.start();
    }

}
