package interviewtest.archinsurance;

public class ReverseString {

    private void reverse(String str) {
        if (str == null || str.length() <= 1) {
            System.out.print(str);
        } else {
            System.out.print(str.charAt(str.length()-1));
            reverse(str.substring(0,str.length()-1));
        }
    }

    public static void main(String[] args) {
        ReverseString reverseString = new ReverseString();
        String str = "TEST@123 Test";
        System.out.println("Original String: " + str);
        reverseString.reverse(str);
    }
}
