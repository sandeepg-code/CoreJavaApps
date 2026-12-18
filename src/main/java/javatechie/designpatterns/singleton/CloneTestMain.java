package javatechie.designpatterns.singleton;

public class CloneTestMain {

    public static void main(String[] args) {
        Singleton instance1 = Singleton.INSTANCE;
        //instance1.clone(); // cannot use clone as it is protected
    }
}
