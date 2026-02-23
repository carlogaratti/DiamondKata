package com.carlogaratti.kata.diamond;

import java.util.Map;

public class OnlyForwardTripWihStopStrategyUntil extends OnlyForwardTripWihStopStrategy {

	private String _until;
	private Command _newGet;

	public OnlyForwardTripWihStopStrategyUntil(Map<String, Command> aCommandMap) {
		super(aCommandMap);
		_newGet = aCommandMap.get("getCommandNoNotify");
	}

	public void until(String until) {
		_until = until;
		
	}
	
	protected void Next() {
		Node currentNode = (Node) _context.get("currentNode");
		String currentValue = currentNode.value();
		if (currentValue.equals(_until)) _gets.replaceAllWith(_newGet);
		super.Next();
	}

	
	
}
