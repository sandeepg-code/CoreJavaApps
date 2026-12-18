package rnd.threads.basics;

public class ThreadA extends Thread {

    @Override
    public void run() {
        for (int i=0; i<=5; i++) {
            System.out.println("From Thread A with i = " + -1*i);
        }
        System.out.println("==>Exiting from Thread A . . . ");
    }
}
