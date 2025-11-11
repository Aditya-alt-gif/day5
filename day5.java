'''1. Calculate nCr (GeeksforGeeks)
Link: https://www.geeksforgeeks.org/problems/ncr1019/1
Objective: Calculate the value of nCr (n choose r) using modular arithmetic (mod 109 + 7).
Hint:
- Use the recursive relation: nCr = n-1Cr-1 + n-1Cr
- Implement with DP or memoization to avoid recomputation.
- Consider handling edge cases when r > n.'''

class Solution {
    private static final int MOD = 1000000007;
    private int[][] dp;

    public int nCr(int n, int r) {
        if (r > n) return 0;
        dp = new int[n+1][r+1];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= r; j++) {
                dp[i][j] = -1;
            }
        }
        return helper(n, r);
    }

    private int helper(int n, int r) {
        if (r == 0 || r == n) return 1;
        if (dp[n][r] != -1) return dp[n][r];

        int left = helper(n - 1, r - 1);
        int right = helper(n - 1, r);
        dp[n][r] = (int)(((long)left + right) % MOD);
        return dp[n][r];
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int n = 5, r = 2;
        System.out.println(sol.nCr(n, r)); // Output: 10
    }
}


///////////////////////////////////////////////////


'''2. Tribonacci Number (LeetCode 1137)
Link: https://leetcode.com/problems/n-th-tribonacci-number/
Objective: Find the N-th Tribonacci number where T(n) = T(n-1) + T(n-2) + T(n-3) with
base cases T(0)=0, T(1)=1, T(2)=1.
Hint:
- Solve recursively first, then optimize using memorization.
- Observe the similarity to Fibonacci and note how DP reduces time complexity.'''

class Solution {
    private int[] memo;

    public int tribonacci(int n) {
        memo = new int[n + 1];
        return helper(n);
    }

    private int helper(int n) {
        if (n == 0) return 0;
        if (n == 1 || n == 2) return 1;
        if (memo[n] != 0) return memo[n];

        memo[n] = helper(n - 1) + helper(n - 2) + helper(n - 3);
        return memo[n];
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int n = 4;
        System.out.println(sol.tribonacci(n)); // Output: 4
    }
}

///////////////////////////////////////////////////

'''3. Min Cost Climbing Stairs (LeetCode 746)
Link: https://leetcode.com/problems/min-cost-climbing-stairs/
Objective: Given an array where each element represents cost on a step, return the
minimum cost to reach the top of the floor.
Hint:
- Define dp[i] as the minimum cost to reach step i.
- Recurrence: dp[i] = cost[i] + min(dp[i-1], dp[i-2])
- Try solving via both recursion + memorization.'''

class Solution {
    private int[] memo;

    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        memo = new int[n + 1];
        return Math.min(helper(cost, n - 1), helper(cost, n - 2));
    }

    private int helper(int[] cost, int i) {
        if (i < 0) return 0;
        if (i == 0 || i == 1) return cost[i];
        if (memo[i] != 0) return memo[i];

        memo[i] = cost[i] + Math.min(helper(cost, i - 1), helper(cost, i - 2));
        return memo[i];
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] cost = {10, 15, 20};
        System.out.println(sol.minCostClimbingStairs(cost)); // Output: 15
    }
}

///////////////////////////////////////////////////


'''4. Boredom (Codeforces 455A)
Link: https://codeforces.com/problemset/problem/455/A
Objective: Given an array of integers, choose numbers such that no two chosen numbers
differ by 1, and maximize the sum of chosen numbers.
Hint:
- Sort or compress input into frequency map.
- Use recurrence similar to 'House Robber': dp[i] = max(dp[i-1], dp[i-2] + i * freq[i])
- Think about transitions in terms of 'choose or skip'.'''


import java.util.*;
public class Boredom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] freq = new int[100001];   
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            freq[x]++;
        }
        int[] dp = new int[100001];
        dp[1] = freq[1];
        for (int i = 2; i < 100001; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + i * freq[i]);
        }
        System.out.println(dp[100000]);
    }
}
///////////////////////////////////////////////////