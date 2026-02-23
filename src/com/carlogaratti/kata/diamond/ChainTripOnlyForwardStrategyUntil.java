package com.carlogaratti.kata.diamond;

import java.util.Map;

public class ChainTripOnlyForwardStrategyUntil extends ChainTripOnlyForwardStrategy {

	private String _until;
	private Command _newGet;

	public ChainTripOnlyForwardStrategyUntil(Map<String, Command> aCommandMap) {
		super(aCommandMap);
		_newGet = aCommandMap.get("getCommandNoNotify");
	}

	public void until(String until) {
		_until = until;
		
	}
	
	
	public void _Next() {
		String currentValue = ((Node) _context.get("currentNode")).value();;
		if (currentValue.equals(_until)) _gets.replaceAllWith(_newGet);
		super._Next();
	}

}
