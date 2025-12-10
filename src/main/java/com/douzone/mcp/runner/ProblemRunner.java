package com.douzone.mcp.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.douzone.mcp.common.Problem;
import com.douzone.mcp.practice.solution.dp.Solution_1;

@Component
public class ProblemRunner implements CommandLineRunner{

	@Override
	public void run(String... args) throws Exception {
	   Problem problem = new Solution_1();
       problem.solve();
		
	}
	
}
