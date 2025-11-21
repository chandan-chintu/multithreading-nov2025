package implementsrunnableinterface;

public class SimpleThread1 implements Runnable{

    public SimpleThread1(){
        Thread thread1 = new Thread(this,"SimpleThread1");
        thread1.start();
    }

    @Override
    public void run() {
        try {
            System.out.println("part1 - printing numbers from 1-10 in ascending order");
            for (int i = 1; i <= 10; i++) {
                System.out.println("i is : " + i);
                Thread.sleep(1);// this will make thread to sleep for 1ms = 0.001s
            }
        }catch (Exception e){
            System.out.println("exception occurred : "+e.getMessage()+"--"+e.getMessage());
        }
    }
}
