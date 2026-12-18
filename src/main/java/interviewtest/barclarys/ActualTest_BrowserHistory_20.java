package interviewtest.barclarys;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Input:
 * 3
 * hackerearth contests back
 *
 * Output:
 * /home/hackerearth/contests
 */
public class ActualTest_BrowserHistory_20 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter wr = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine().trim());
        String[] arr_behavior = br.readLine().split(" ");
        String[] behaviour = new String[N];
        for (int i=0; i<arr_behavior.length; i++) {
            behaviour[i] = arr_behavior[i];
        }

        String result = solve(N, behaviour);
        System.out.println(result);
        wr.close();
        br.close();
    }

    static String solve(int N, String[] webpages) {
        String result = "";
        StringBuilder sb = new StringBuilder();
        sb.append("/home");

        for (int i=0; i<N-1; i++) {
            sb.append("/"+webpages[i]);
        }

        result = sb.toString();
        return result;
    }
}
