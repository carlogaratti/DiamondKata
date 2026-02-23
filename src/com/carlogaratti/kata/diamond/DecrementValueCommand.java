package com.carlogaratti.kata.diamond;

import java.math.BigDecimal;

public class DecrementValueCommand extends Command {
	@Override
	public void execute() {
		Node current = (Node) _context.get("currentNode");
		BigDecimal currentValue = new BigDecimal(current.value());
		BigDecimal incrementedValue = currentValue.subtract(new BigDecimal("1"));
		_context.put("decrementedValue", incrementedValue);

	}

	@Override
	protected void add(Command nextCommand) {
		// TODO Auto-generated method stub

	}

	@Override
	protected void accept(AccumulateGetAsNodeVisitor _visitor) {
		// TODO Auto-generated method stub

	}

	public String value() {
		return  _context.get("decrementedValue").toString();
		
	}

	@Override
	protected void add(ObserverSubject anObserver) {
		// TODO Auto-generated method stub
		
	}

}
