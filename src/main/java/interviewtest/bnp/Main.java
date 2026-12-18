package interviewtest.bnp;

public class Main {

    public static void main(String[] args) {
        new Main().go();

    }

    void go() {
        new Hound().bark();
        ((Dog) new Hound()).bark();
        //((Dog) new Hound()).sniff(); // Compilation error at this line.
    }



}
