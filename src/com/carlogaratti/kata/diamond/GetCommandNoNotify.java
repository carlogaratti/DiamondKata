package com.carlogaratti.kata.diamond;

public class GetCommandNoNotify extends GetCommand {

	@Override
	public void execute() {
		Node node = (Node) _context.get("currentNode");
		_value = node.value();
		super.execute();

	}
}
