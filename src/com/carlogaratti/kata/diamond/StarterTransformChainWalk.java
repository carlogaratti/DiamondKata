package com.carlogaratti.kata.diamond;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class StarterTransformChainWalk {
	
	public static void main(String[] args) {
		Chain chain = new Chain();
		chain.add("1");
		chain.add("2");
		chain.build();
		Node first = chain.first();
		
		Command next = new  NextNodeCommand();
		Map<String, Object> context = new HashMap<String, Object>();
		context.put("currentNode", first);
		next.context(context);
		
		System.out.println(Arrays.toString(context.entrySet().toArray()));
		next.execute();
		System.out.println(Arrays.toString(context.entrySet().toArray()));
		next.execute();
		System.out.println(Arrays.toString(context.entrySet().toArray()));
		next.execute();
		next.execute();
		next.execute();
		next.execute();
		next.execute();
		//System.out.println(Arrays.toString(context.entrySet().toArray()));
		
		
		
		
	}

}
