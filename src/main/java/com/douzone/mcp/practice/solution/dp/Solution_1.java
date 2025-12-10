package com.douzone.mcp.practice.solution.dp;

import com.douzone.mcp.common.Problem;

public class Solution_1 implements Problem{
	
	 @Override
	    public void solve() {
	        int[][] triangle = {
	            {7},
	            {3, 8},
	            {8, 1, 0},
	            {2, 7, 4, 4},
	            {4, 5, 2, 6, 5}
	        };

	        System.out.println("Result = " + solution(triangle));
	    }
	
	public int solution(int[][] triangle) {
		int answer = 0;
		int n = triangle.length;
        int[][] dp = new int[n][n];

        dp[0][0] = triangle[0][0];

        for (int i = 1; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                if (j == 0) { // 왼쪽 끝
                    dp[i][j] = dp[i-1][j] + triangle[i][j];
                } else if (j == i) { // 오른쪽 끝
                    dp[i][j] = dp[i-1][j-1] + triangle[i][j];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j-1], dp[i-1][j]) + triangle[i][j];
                }
            }
        }

        for (int val : dp[n-1]) {
            answer = Math.max(answer, val);
        }
        return answer;
    }
}
