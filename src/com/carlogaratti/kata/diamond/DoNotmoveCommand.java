package com.carlogaratti.kata.diamond;

public class DoNotmoveCommand extends Command {
	
	@Override
	public  void execute() {
		Node node = (Node) _context.get("currentNode");
		_context.put("currentNode", node);
		_context.remove("execution_result");
		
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
