package rnd.objectstates;

public class DummyDelayProcess {

    public void doDelayProcess() {

        try {
            for (int i = 0; i < 5; i++) {
                System.out.println(i + ". Thread: " + Thread.currentThread().getName() + " sleeping for sometime ");
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
