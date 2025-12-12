package com.douzone.mcp.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.douzone.mcp.common.Problem;
import com.douzone.mcp.practice.solution.CommonTester;
import com.douzone.mcp.practice.solution.dfs.Solution_1;
import com.douzone.mcp.practice.solution.heap.HeapSolution_01;


@Component
public class ProblemRunner implements CommandLineRunner{

	@Override
	public void run(String... args) throws Exception {
	   Problem problem = new CommonTester();
       problem.solve();
		
	}
	
}
