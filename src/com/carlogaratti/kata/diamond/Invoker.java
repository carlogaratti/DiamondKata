package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.List;

public class Invoker {

	private List<Command> _commands;
	private AccumulateGetAsNodeVisitor _visitor; 
			
	public Invoker() {
		_commands = new ArrayList<Command>();
	}

	public void add(Command aCommand) {
		_commands .add(aCommand);
		
	}

	public void run() {
		for (Command each : _commands) {
			each.execute();
			each.accept(_visitor);
		}
		
	}

	public void visitor(AccumulateGetAsNodeVisitor aVisitor) {
		_visitor = aVisitor;
		
	}

	public void reset() {
		_commands.removeAll(_commands);
		
	}

}
