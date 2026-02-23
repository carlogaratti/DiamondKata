package com.carlogaratti.kata.diamond;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.carlogaratti.dna.core.Bag;

public class ObserverProxy extends ObserverSubject{

	private ObserverSubject _realSubject;
	private Map<String, ObserverSubject> _eventsOfInterest = new HashMap<String, ObserverSubject>();

	public ObserverProxy(ObserverSubject observerOfcontextAsObject) {
		_realSubject = observerOfcontextAsObject;
		_id = "proxy of " + observerOfcontextAsObject.id();
		
	}

	public ObserverProxy addEventOfInterest(String anEvent) {
		_eventsOfInterest .put(anEvent, _realSubject);
		return this;
		
	}

	public void state() {
		_realSubject.state();
		
	}
	
	public void update(Bag bag) {
		_times++;
		String aspect = bag.key();
		ObserverSubject current = _eventsOfInterest.getOrDefault(aspect, new DoNothingObserver("do not observe..."));
		current.update(bag);
		
	}

	@Override
	public void update(GetCommand getCommand) {
		_realSubject.update(getCommand);
		
	}
	
	@Override
	protected void update(NextNodeCommand nextNodeCommand) {
		_realSubject.update(nextNodeCommand);
		
	}
	
	public  void setCallback(ChainTripExecution aChainTripExecution){
		_realSubject.setCallback(aChainTripExecution);
	}

	@Override
	protected String value() {
		return _realSubject.value();
	}
	
	@Override
	protected Set<Integer> keys() {
		return _realSubject.keys();
	}

	

	
	
	

}
