package com.douzone.mcp.practice.solution;

import java.util.*;

import com.douzone.mcp.common.Problem;

public class CommonTester implements Problem {

	@Override
	public void solve() {
		// TODO Auto-generated method stub
		int[][] arr = { {3,6}, {4,3}, {3,2}, {1,3}, {1,2}, {2,4}, {5,2} };
		int n =6;
		solution(n,arr);
	}
	
	public int solution(int n, int[][] edges) {
		 List<List<Integer>> graph = new ArrayList<>();
		 
		 for(int i=0; i<=n; i++) {
			 graph.add(new ArrayList<>());
		 }
		 
		 for(int[] edge: edges) {
			 graph.get(edge[0]).add(edge[1]);
			 graph.get(edge[1]).add(edge[0]);
		 }
		 
		 int[] dist = new int[n + 1];
		 
	     Queue<Integer> q = new LinkedList<>();
	     q.add(1);
	     dist[1] = 1;  
		 
	     while(!q.isEmpty()) {
	    	 int cur = q.poll();
	    	 
	    	 for(int next: graph.get(cur)) {
	    		 if(dist[next] ==0) {
	    			 dist[next]+=dist[cur]+1;
	    			 q.add(next);
	    		 }
	    		 System.out.println(Arrays.toString(dist));
	    	 }
	     }
	     
	    int maxDist = 0;
        for (int i = 1; i <= n; i++) {
            maxDist = Math.max(maxDist, dist[i]);
        }
		 
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == maxDist) {
                count++;
            }
        }

        return count;
    
	};

}
