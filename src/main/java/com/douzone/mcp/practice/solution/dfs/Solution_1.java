package com.douzone.mcp.practice.solution.dfs;

import com.douzone.mcp.common.Problem;

public class Solution_1 implements Problem{

	@Override
	public void solve() {
		// TODO Auto-generated method stub
		int[][] arr= {
				{1,1,0},
				{1,1,0},
				{0,0,1}
		};
		solution(3,arr);
		
	}
	
	 public int solution(int n, int[][] computers) {
		 boolean[] visited = new boolean[n];
		 int answer = 0;
		 
		 for(int i=0;i<n;i++) {
			 if(!visited[i]) {
				 dfs(i,computers,visited,n);
				 answer++;
			 }
		 }
		 
		 
		 return answer;
		 
	 }
	 
	 void dfs(int current, int[][]computers, boolean[] visited, int n) {
		 visited[current] = true;
		 System.out.println(current+","+visited);
		 
		 for(int next =0; next < n; next++) {
			 if(computers[current][next] == 1 && !visited[current]) {
				 dfs(next,computers,visited,n);
			 }
		 }
	 }

}
