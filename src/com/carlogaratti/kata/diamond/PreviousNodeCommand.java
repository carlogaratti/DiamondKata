package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PreviousNodeCommand extends Command  implements Subject{

	private String _currentValue;
	private String _prevValue;
	protected List<ObserverSubject> _observers = new ArrayList<ObserverSubject>();
	
	
	public void execute() {
		super.execute();
		_currentValue = _currentNode.value();
		Node prevNode = _currentNode.previous();
		_prevValue = prevNode.value();
		_aContextAsObject.putKey("currentNode").asObject(prevNode);
		_aContextAsObject.removeKey("execution_result");
		notify(this);
	}
	
	private void notify(PreviousNodeCommand getCommand) {
		for (ObserverSubject each : _observers) {
			each.update(this);
		}
		
	}

	public String value() {
		return "navigato da " + _currentValue + " a " + _prevValue;
	}
	@Override
	protected void add(Command nextCommand) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void add(ObserverSubject anObserver) {
		_observers.add(anObserver);
		
	}

	

}
