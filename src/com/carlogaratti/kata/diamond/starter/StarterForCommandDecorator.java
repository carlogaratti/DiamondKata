package com.carlogaratti.kata.diamond.starter;

import com.carlogaratti.dna.core.Bag;
import com.carlogaratti.kata.diamond.Command;
import com.carlogaratti.kata.diamond.GetCommand;
import com.carlogaratti.kata.diamond.LastCharDecorator;
import com.carlogaratti.kata.diamond.LastCharFormatter;
import com.carlogaratti.kata.diamond.LowerCommand;
import com.carlogaratti.kata.diamond.Node;

public class StarterForCommandDecorator {
	public static void main(String[] args) {
		
		Node node = new Node();
		node.value("A");
		Bag context = new Bag("aContext");
		context.putKey("currentNode").asObject(node);
		
		Command get = new GetCommand();
		LowerCommand lower = new LowerCommand();
		LastCharFormatter lastChar = new LastCharFormatter();
		LastCharDecorator lastCharAsDecorator = lastChar.asDecoratorOf(lower);
		
		get.context(context);
		lower.context(context);
		lastChar.context(context);
		
		get.execute();
		String value = context.get("result").asString();
		System.out.println(value);
		
		lower.execute();
		String lowered = context.get("result").asString();
		System.out.println(lowered);
		
		lastChar.execute();
		String last = context.get("result").asString();
		System.out.println(last);
		
		lastCharAsDecorator.execute();
		String lastCharAsDecoratorValue = context.get("result").asString();
		System.out.println(lastCharAsDecoratorValue);
		
		get.execute();
		System.out.println(context.get("result").asString());
	}
}
