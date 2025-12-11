package com.douzone.mcp.practice.solution.heap;

import java.util.*;

import com.douzone.mcp.common.Problem;

public class HeapSolution_01 implements Problem{

	 static class Node {
	        int value, id;
	        Node(int value, int id) {
	            this.value = value;
	            this.id = id;
	        }
	    }
	
	@Override
	public void solve() {
		// TODO Auto-generated method stub
		String[] arr= {"I 16", "I -5643", "D -1", "D 1", "D 1", "I 123", "D -1"};
		
		this.solution(arr);
	
	}
	
	public int[] solution(String[] operations) {
		int[] answer = {0,0};
		PriorityQueue<Node> minHeap = new PriorityQueue<>((a, b) -> a.value - b.value);
        PriorityQueue<Node> maxHeap = new PriorityQueue<>((a, b) -> b.value - a.value);
		
        boolean[] visited = new boolean[operations.length];  // id 기준 방문 여부
        int id = 0;  // 각 삽입마다 고유 id 부여
        
        for(String op: operations) {
        	String[] arrs = op.split(" ");
        	String cmd = arrs[0];
        	int num = Integer.parseInt(arrs[1]);
        	
        	
        	if(cmd.equals("I")) {
        		Node node = new Node(num,id);
        		 minHeap.add(node);
                 maxHeap.add(node);
                 visited[id] = true;
                 id++;
        	}
        	
        }
        
        
		return answer;
	}
	
	
	

}
