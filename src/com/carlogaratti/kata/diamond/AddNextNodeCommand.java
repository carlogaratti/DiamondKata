package com.carlogaratti.kata.diamond;

public class AddNextNodeCommand extends Command {

	private String _keyForValue;

	@Override
	public void execute() {
		super.execute();
		Node currentNode = (Node) _context.get("currentNode");
		String newValue = (String) _context.get(_keyForValue);
		Node node = new Node();
		node.value(newValue);
		currentNode.next(node);
		node.previous(currentNode);
		//_context.put("processed", currentNode);
		_context.put("currentNode", node);
		_context.remove("execution_result");
		_context.remove("newNodeValue");
	}

	

	@Override
	protected void add(Command nextCommand) {
		// TODO Auto-generated method stub

	}

	@Override
	protected void accept(AccumulateGetAsNodeVisitor _visitor) {
		// TODO Auto-generated method stub

	}

	public void keyValue(String key) {
		_keyForValue = key;
		
	}



	@Override
	protected void add(ObserverSubject anObserver) {
		// TODO Auto-generated method stub
		
	}

}
