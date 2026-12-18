package javatechie.designpatterns.singleton;

public class ThreadSafetyTestMain {
    public static void main(String[] args) {
        Runnable runnableTask =  () -> {
            Singleton singleton = Singleton.INSTANCE;
            singleton.perform();
        };

        Thread t1 = new Thread(runnableTask, "t1");
        Thread t2 = new Thread(runnableTask, "t2");
        Thread t3 = new Thread(runnableTask, "t3");

        t1.start();
        t2.start();
        t3.start();
    }
}
