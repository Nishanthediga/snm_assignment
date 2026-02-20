import java.util.*;

public class Main {

    static int N;
    static int[][] cost;
    static int[] dp;

    static int solve(int mask) {
        if (mask == (1 << N) - 1) return 0;  // all workers assigned

        if (dp[mask] != -1) return dp[mask];

        int task = Integer.bitCount(mask);  // next task index
        int ans = Integer.MAX_VALUE;

        for (int w = 0; w < N; w++) {
            if ((mask & (1 << w)) == 0) {  // worker not used
                int newMask = mask | (1 << w);
                ans = Math.min(ans, cost[w][task] + solve(newMask));
            }
        }

        return dp[mask] = ans;
    }

    public static void main(String[] args) {

        cost = new int[][] {
            {9, 2, 7},
            {6, 4, 3},
            {5, 8, 1}
        };

        N = cost.length;
        dp = new int[1 << N];
        Arrays.fill(dp, -1);

        int minCost = solve(0);
        System.out.println("Minimum assignment cost: " + minCost);
    }
}