package interviewtest.barclarys.solutions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Stack;

/**
Input:
 ["BrowserHistory","visit","visit","visit","back","back","forward","visit","forward","back","back"]

 [["leetcode.com"],["google.com"],["facebook.com"],["youtube.com"],[1],[1],[1],["linkedin.com"],[2],[2],[7]]

Output:
 [null,null,null,null,"facebook.com","google.com","facebook.com",null,"linkedin.com","google.com","leetcode.com"]

Expected:
 [null,null,null,null,"facebook.com","google.com","facebook.com",null,"linkedin.com","google.com","leetcode.com"]

**/

public class BrowerHistory {

    Stack<String> stack;
    Stack<String> forwardStack;

    public BrowerHistory(String homepage) {
        stack = new Stack<>();
        forwardStack = new Stack<>();
        stack.push(homepage);
    }

    public void visit(String url) {
        stack.push(url);
        forwardStack.clear();
    }

    public String back(int steps) {
        while (steps > 0 && stack.size() > 1) {
            forwardStack.push(stack.pop());
            steps--;
        }
        return stack.peek();
    }

    public String forward(int steps) {
        while (steps > 0 && forwardStack.size() > 0) {
            stack.push(forwardStack.pop());
            steps--;
        }
        return stack.peek();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter wr = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine().trim());
        String[] arr_pages = br.readLine().split(" ");
        String[] behaviour = new String[N];

        System.out.println("steps: " + N );
        System.out.println("pages: " + Arrays.toString(arr_pages));

        for (int i=0; i<arr_pages.length; i++) {
            behaviour[i] = arr_pages[i];
        }

        String homepage = arr_pages[0];
        BrowerHistory browerHistory = new BrowerHistory(homepage);
        browerHistory.visit(arr_pages[1]);
        String back = browerHistory.back(2);
        String forward = browerHistory.forward(1);

        System.out.println("Back: " + back);
        System.out.println("Forward: " + forward);

        wr.close();
        br.close();
    }

}
