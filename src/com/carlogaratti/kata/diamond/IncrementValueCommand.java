package com.carlogaratti.kata.diamond;

import java.math.BigDecimal;

public class IncrementValueCommand extends Command {

	@Override
	public void execute() {
		Node node = (Node) _aContextAsObject.get("currentNode").asObject();
		BigDecimal currentValue = new BigDecimal(node.value());
		BigDecimal incrementedValue = currentValue.add(new BigDecimal("1"));
		_context.put("incrementedValue", incrementedValue);
		

	}

	@Override
	protected void add(Command nextCommand) {
		// TODO Auto-generated method stub

	}


	public String value() {
		return  _context.get("incrementedValue").toString();
		
	}

	@Override
	protected void add(ObserverSubject anObserver) {
		// TODO Auto-generated method stub
		
	}

}
