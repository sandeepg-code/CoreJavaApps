package abacus.cumulative;

public class Cumulative_18Feb2022 {
    public static void main(String[] args) {

        //cumulative2568();
        //cumulative10000();
        //cumulative97536();
        //cumulative14502();
        cumulative85060();
    }

    public static void cumulative2568() {
        int cumulativeNumb = 2568;
        int result = cumulativeNumb;
        for (int i=5011; i<5041; i++) {
            result = result + i;
            System.out.println(result);
        }
    }

    public static void cumulative10000() {
        int cumulativeNumb = 10000;
        int result = cumulativeNumb;
        for (int i=1150; i<1201; i++) {
            result = result + i;
            System.out.println(result);
        }
    }

    public static void cumulative97536() {
        int cumulativeNumb = 97536;
        int result = cumulativeNumb;
        for (int i=1130; i<1181; i++) {
            result = result + i;
            System.out.println(result);
        }
    }

    public static void cumulative14502() {
        int cumulativeNumb = 14502;
        int result = cumulativeNumb;
        for (int i=1201; i<1250; i++) {
            result = result + i;
            System.out.println(result);
        }
    }

    public static void cumulative85060() {
        int cumulativeNumb = 85060;
        int result = cumulativeNumb;
        int tempResult = result;
        for (int i=1130; i<1165; i++) {
            tempResult = result;
            result = result + i;
            System.out.println(tempResult + " + " + i + " = " + result);
        }
    }
}
