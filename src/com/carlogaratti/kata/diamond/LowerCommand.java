package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.List;

public class LowerCommand extends Command implements Subject{

	private String _value;
	private String _loweredValue;
	protected List<ObserverSubject> _observers = new ArrayList<ObserverSubject>();

	public void execute() {
		super.execute();
		_value = _currentNode.value();
		String result = _value.toLowerCase();
		putOnContex(result);
		nofity(this);
	}
	
	private void nofity(LowerCommand lowerCommand) {
		for (ObserverSubject each : _observers) {
			each.update(this);
		}
		
	}
	
	public String value() {
		 return  _aContextAsObject.get("result").asString();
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
