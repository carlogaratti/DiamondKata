package com.carlogaratti.kata.diamond;

import java.util.HashMap;
import java.util.Map;

import com.carlogaratti.dna.core.Bag;

public class CommandBuilder {

	private Map<String, Object> _context;
	private Bag _contextAsObject;
	private Map<String, Command> _commands = new HashMap<String, Command>();
	private Map<String, Command> _result= new HashMap<String, Command>();
	private String _currentCommandKey;
	
	
	public CommandBuilder() {
		_commands.put("nextCommand", new NextNodeCommand());
		_commands.put("previousCommand", new PreviousNodeCommand());
		_commands.put("doNotmoveCommand", new DoNotmoveCommand());
		_commands.put("getCommand", new GetCommand());
		_commands.put("getCommandNoNotify", new GetCommandNoNotify());
		_commands.put("lowerCommand", new LowerCommand());
		_commands.put("lastCharCommand", new LastCharFormatter());
	}

	public void context(Map<String, Object> aContext) {
		_context = aContext;
		
	}
	
	public void context(Bag contextAsObject) {
		_contextAsObject = contextAsObject;
		
	}

	public CommandBuilder add(String aCommand) {
		Command command = _commands.get(aCommand);
		command.context(_contextAsObject);
		_result.put(aCommand, command);
		_currentCommandKey = aCommand;
		return this;
		
	}

	public void observedBy(ObserverSubject anObserver) {
		Command command =  _result.get(_currentCommandKey);
		command.add(anObserver);
		
	}

	public Map<String, Command> build() {
		return _result;
		
	}

	public CommandBuilder addMultiCommand(String aCommand) {
		CompositeCommand compositeCommand = new CompositeCommand();
		String[] commands = aCommand.split("\\|");
		for (String each : commands) {
			Command current = _result.get(each);
			compositeCommand.add(current);
		}
		_result.put(aCommand, compositeCommand);
		return this;
	}

	
	
	

}
