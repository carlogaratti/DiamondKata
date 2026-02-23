package com.carlogaratti.kata.diamond;

import java.util.List;
import java.util.Map;

public abstract class ChainTripExecution {
	
	protected Chain _chain;
	protected Command _next;
	protected GetCommand _get;
	protected GetCommand _getCommandNoNotify; 
	protected Command _prev;
	protected Command _doNotMove;
	protected int _links;
	protected Command _lastChar;
	
	private Command _nextAndGet;
	protected Command _stayAndGet;
	private Command _prevAndGet;
	protected Command _lower;
	protected Map<String, Object> _context;
	Node _currentNode;
	protected CompositeCommand _gets;

	
	
	public ChainTripExecution(Map<String, Command> aCommandMap) {
		_next = aCommandMap.get("nextCommand");
		_prev = aCommandMap.get("previousCommand");
		_get = (GetCommand) aCommandMap.get("getCommand");
		_lower = aCommandMap.get("lowerCommand");
		_lastChar =  aCommandMap.get("lastCharCommand");
		_getCommandNoNotify = (GetCommand) aCommandMap.get("getCommandNoNotify");
		_doNotMove = aCommandMap.get("doNotmoveCommand");
		_nextAndGet = aCommandMap.get("nextCommand|getCommand");
		_stayAndGet = aCommandMap.get("doNotmoveCommand|getCommand");
		_prevAndGet = aCommandMap.get("previousCommand|getCommand");
		_gets = new CompositeCommand();
		_gets.add(_get);
		
	}
	


	public void on(int links) {
		_links = links;
		
	}
	
	public abstract void runWith(List<String> _forAddGet) ;

	protected abstract void acceptEvent(String aspect, String valueAspect);

	

	
	



	

}
