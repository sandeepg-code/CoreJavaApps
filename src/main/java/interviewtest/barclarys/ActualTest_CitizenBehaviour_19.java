package interviewtest.barclarys;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class ActualTest_CitizenBehaviour_19 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter wr = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine().trim());
        String[] arr_behavior = br.readLine().split(" ");
        int[] behaviour = new int[N];
        for (int i=0; i<arr_behavior.length; i++) {
            behaviour[i] = Integer.parseInt(arr_behavior[i]);
        }

        int result = solve(N, behaviour);
        System.out.println(result);
        wr.close();
        br.close();
    }

    static int solve(int N, int[] behavior) {
        int avgBehavior = 0;
        int goodBehaviorCount = 0;

        for (int i=0; i<N; i++) {
            if (i==0) {
                avgBehavior = (behavior[i+1] + 0)/2;
            } else if (i < N-1) {
                avgBehavior = (behavior[i-1] + behavior[i+1])/2;
            } else {
                avgBehavior = (behavior[i-1] + 0)/2;
            }
            System.out.println("avgBehavior of " + i + " is " + avgBehavior);

            if (behavior[i] > avgBehavior)
                goodBehaviorCount++;
        }
        System.out.println("goodBehaviorCount: " + goodBehaviorCount);
        return goodBehaviorCount;
    }
}
