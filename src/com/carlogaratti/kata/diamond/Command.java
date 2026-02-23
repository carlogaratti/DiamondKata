package com.carlogaratti.kata.diamond;


import com.carlogaratti.dna.core.Bag;

public abstract class Command {
	protected Bag _aContextAsObject;
	protected Node _currentNode;
	
	protected abstract void add(ObserverSubject anObserver);
	protected abstract void add(Command aCommand);
	
	public   void execute() {
		setUp();
	}
	
	private void setUp() {
		_currentNode = (Node) _aContextAsObject.get("currentNode").asObject();
		
	}
	
	protected void putOnContex(String aResult) {
		_aContextAsObject.putKey("result").asString(aResult);
		
	}
	
	
	
	public void context(Bag aContextAsObject) {
		_aContextAsObject = aContextAsObject;
		
	}
	public Bag context() {
		return _aContextAsObject;
	}
	
	



}
