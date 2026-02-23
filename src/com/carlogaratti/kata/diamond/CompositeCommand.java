package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.List;

public class CompositeCommand extends Command {
	
	List<Command> _commands = new ArrayList<Command>();
	
	List<String> _result = new ArrayList<String>();
	@Override
	public void execute() {
		for (Command each : _commands) {
			each.execute();
		}
	}

	@Override
	protected void add(Command aCommand) {
		_commands.add(aCommand);
		
	}


	public int size() {
		// TODO Auto-generated method stub
		return _commands.size();
	}

	public void replaceAllWith(Command _newGet) {
		int numberOfCommands = _commands.size();
		_commands.removeAll(_commands);
		for (int i = 0; i < numberOfCommands; i++) {
			_commands.add(_newGet);
		}
		
	}

	@Override
	protected void add(ObserverSubject anObserver) {
		// TODO Auto-generated method stub
		
	}
	

}
