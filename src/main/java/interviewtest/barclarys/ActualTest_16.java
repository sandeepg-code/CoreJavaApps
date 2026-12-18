package interviewtest.barclarys;

class Hacker extends Thread {
    public void run() {
        try {
            System.out.println("Thread " + Thread.currentThread().getId() + " is running");
        } catch(Exception e) {
            System.out.println("Exception is caught");
        }
    }
}

public class ActualTest_16 {
    public static void main(String[] args) {
        int n = 4;
        for (int i=0; i<n; i++) {
            Hacker object = new Hacker();
            object.run();
        }
    }
}
