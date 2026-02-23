package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.List;

public class LastCharFormatter extends Command implements Subject{

	private String _value;
	private String _withLastChar;
	protected List<ObserverSubject> _observers = new ArrayList<ObserverSubject>();
	
	public void execute() {
		super.execute();
		_value = _currentNode.value();
		String result = _value + "_";
		putOnContex(result);
		nofity(this);
	}
	
	
	private void nofity(LastCharFormatter lastCharFormatter) {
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

	}


	@Override
	public void update() {
		
	}

	public LastCharDecorator asDecoratorOf(LowerCommand aCommand) {
		return new LastCharDecorator(aCommand);
		
	}


}
