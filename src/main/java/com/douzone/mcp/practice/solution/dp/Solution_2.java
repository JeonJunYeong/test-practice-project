package com.douzone.mcp.practice.solution.dp;

import com.douzone.mcp.common.Problem;
//연속 펄스 부분 수열의 합
public class Solution_2  implements Problem {
    @Override
    public void solve() {
        int[] array = {2, 3, -6, 1, 3, -1, 2, 4};

        System.out.println("Result = " + solution(array));
    }

    public long solution(int[] sequence) {
        long answer = 0;
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;

        long dp1 = 0;
        long dp2 = 0;

        for (int i=0; i< sequence.length;i++){
            int num = sequence[i];

            long p1 = (i % 2 == 0 ? num: -num );//[1,-1,
            long p2 = (i % 2 == 0 ? -num: num );//[-1,1

            dp1 = Math.max(p1, dp1 + p1);
            dp2 = Math.max(p2, dp2 + p2);

            max1 = Math.max(max1, dp1);
            max2 = Math.max(max2, dp2);
        }

        return Math.max(max1, max2);
    }

}
