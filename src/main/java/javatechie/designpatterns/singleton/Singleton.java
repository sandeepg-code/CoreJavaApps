package javatechie.designpatterns.singleton;

public enum Singleton {

    INSTANCE;

    public void perform() {
        System.out.println("doing some task ! " + this.hashCode());
    }
}
