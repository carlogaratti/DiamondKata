package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.List;

public class GetCommand extends Command implements Subject    {
	
	protected String _value;
	protected List<ObserverSubject> _observers = new ArrayList<ObserverSubject>();

	@Override
	public void execute() {
		super.execute();
		String result = _currentNode.value();
		putOnContex(result);
		nofity(this);

	}
	

	private void nofity(GetCommand getCommand) {
		for (ObserverSubject each : _observers) {
			each.update(this);
		}
		
	}

	@Override
	protected void add(Command nextCommand) {
		// TODO Auto-generated method stub
		
	}


	public String value() {
		return  _aContextAsObject.get("result").asString();
	}
	
	public String id() {
		
		//String id  = (String) _context.get("id");
		String id = _aContextAsObject.get("id").asString();
		return id;
	}

	@Override
	public void add(ObserverSubject anObserver) {
		_observers.add(anObserver);
		
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}



}
