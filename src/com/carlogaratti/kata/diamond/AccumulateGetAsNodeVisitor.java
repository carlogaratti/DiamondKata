package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.List;

public class AccumulateGetAsNodeVisitor {

	Chain _chain;

	public void visit(GetCommand valueCommand) {
		String curentValue = valueCommand.value();
		Node current = new Node();
		current.value(curentValue);
		_chain.add(current);
	}


	public void on(Chain aChain) {
		_chain = aChain;
		
	}

}
