package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.List;

public class NextNodeCommand  extends Command  implements Subject{
	
	protected List<ObserverSubject> _observers = new ArrayList<ObserverSubject>();
	private String _currentValue;
	private String _nextValue;
	
	public void execute() {
		super.execute();
		_currentValue = _currentNode.value();
		if (_currentValue.equals(_aContextAsObject.get("stopAt").asString())) _aContextAsObject.putKey("CHANGE_GET_ALL").asObject("GET_STOP_NOTIFY");
		Node nextNode = _currentNode.next();
		_nextValue = nextNode.value();
		_aContextAsObject.putKey("currentNode").asObject(nextNode);
		_aContextAsObject.removeKey("execution_result");
		notify(this);
		
	}

	public String value() {
		return "navigato da " + _currentValue + " a " + _nextValue;
	}

	private void notify(NextNodeCommand getCommand) {
		for (ObserverSubject each : _observers) {
			each.update(this);
		}
		
	}


	@Override
	public void add(ObserverSubject anObserver) {
		_observers.add(anObserver);
		
	}


	@Override
	protected void add(Command aCommand) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}
	
	

	

	
	
	

}
