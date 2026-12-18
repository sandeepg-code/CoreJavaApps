package rnd.strings;

import java.util.Arrays;
import java.util.Optional;

public class StringArgsCheck {

    public static void main(String[] args) {
        //checkLastArgumentIsString(args);
        checkLastArgumentIsStringUsingOptional(args);
    }

    /**
     * @param args
     * Check whether last argument is "R" or not.
     * If last argument is queueId then add last argument as "N"
     */
    private static void checkLastArgumentIsString(String[] args) {
        System.out.println("In checkLastArgumentIsString()... ");
        String retryFlag = "N";
        int argLength = -1;
        if (null != args && args.length > 0) {
            System.out.println("valid arguments with length: " + args.length);
            argLength = args.length;
            if ("R".equalsIgnoreCase(args[argLength-1]) || "N".equalsIgnoreCase(args[argLength-1])) {
                retryFlag = args[argLength-1];
            } else {
                retryFlag = "N";
            }
            System.out.println("Args: " + Arrays.toString(args));
        }
        else {
            System.out.println("Invalid Arguments");
        }
        System.out.println("Retry Flag: " + retryFlag);
        System.out.println("Done processing program arguments.");
    }

    private static void checkLastArgumentIsStringUsingOptional(String[] args) {
        System.out.println("In checkLastArgumentIsStringUsingOptional()... ");
        if (args != null && args.length > 0) {
            Optional<String> arg = Optional.ofNullable(args[0]);
            String queueIds = arg.get();
            System.out.println(queueIds);
        } else {
            System.out.println("Invalid Arguments");
        }
        System.out.println("Done processing program arguments.");
    }
}
