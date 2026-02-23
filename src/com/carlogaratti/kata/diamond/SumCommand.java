package com.carlogaratti.kata.diamond;

import java.math.BigDecimal;

public class SumCommand extends Command {

	@Override
	public void execute() {
		String firstAdding = (String) _context.get("firstAdding");
		String secondAdding = (String) _context.get("secondAdding");
		BigDecimal execution_result = new BigDecimal(firstAdding).add(new BigDecimal(secondAdding));
		 _context.put("execution_result", execution_result.toPlainString());
		 _context.remove("newValue");

	}
	
	@Override
	protected void add(Command nextCommand) {
		// TODO Auto-generated method stub

	}


	@Override
	protected void add(ObserverSubject anObserver) {
		// TODO Auto-generated method stub
		
	}

}
