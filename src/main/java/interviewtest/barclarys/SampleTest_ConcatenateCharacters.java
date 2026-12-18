package interviewtest.barclarys;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Concatenate Characters
 *
 * You are given N characters in a line.
 *
 * Task: Join all the characters and print them in a single line.
 *
 * Example: Assumptions
 * N = 5
 * Character Stream = a b c d e
 *
 * Approach: After concatenating the stream, the stream becomes abcde.
 *
 * Function Description:
 * Complete the solve function provided in the editor. This function takes the following 2 parameters and return the concatenated string:
 *  > N: Represents the size of the array
 *  > ch: Represents the vector of characters
 *
 */
public class SampleTest_ConcatenateCharacters {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter wr = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine().trim());
        //System.out.println("N: " + N);
        String[] arr_ch = br.readLine().split(" ");
        char[] ch = new char[N];
        for (int i_ch = 0; i_ch < arr_ch.length; i_ch++) {
            ch[i_ch] = arr_ch[i_ch].charAt(0);
        }
        String out_ = solve(N, ch);
        System.out.println(out_);

    }

    static String solve(int N, char[] ch) {
        String result = "";
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<ch.length; i++)
            sb.append(ch[i]); //System.out.print(ch[i]);
        result = sb.toString(); //System.out.println(sb.toString());
        return result;
    }
}
