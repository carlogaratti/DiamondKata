package com.carlogaratti.kata.diamond;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.StringJoiner;

import com.carlogaratti.dna.core.Bag;

public abstract class ObserverSubject {
	
	protected String _id;
	private Integer _sequence = 0;
	protected int _times = 0;
	protected Map<Integer, String> _aspects = new HashMap<Integer, String>();
	protected Map<Integer, String> _results = new HashMap<Integer, String>();
	protected Map<Integer, Map<String, Object>> _content = new HashMap<Integer, Map<String,Object>>();
	protected ChainTripExecution _chainTripExecution;
	protected MediatorOfObserversByOrder _mediator = new DoNothingMediator();
	


	public abstract void update(Bag bag);

	public abstract void update(GetCommand getCommand);
	
	public void state () {
		//System.out.println("_aspects of : " + _id + " " + Arrays.toString(_aspects.entrySet().toArray()));
		//System.out.println("_content of : " + _id + " " + Arrays.toString(_content.entrySet().toArray()));
		System.out.println("_results of : " + _id + " " + Arrays.toString(_results.entrySet().toArray()));
		
				
	}
	
	public void times() {
		System.out.println("chimate ad update of " + id() + ": " + _times);
		
	}
	
	protected void incrementBy(int i) {
		_sequence = Integer.valueOf(i) + _sequence;
	}
	
	public String id() {
		
		return _id;
	}
	
	protected Integer sequnce() {
		return _sequence;
	}
	
	
	
	public String value(Integer key) {
		return _results.getOrDefault(key, "noValue");
	}

	public  void setCallback(ChainTripExecution aChainTripExecution){
		_chainTripExecution = aChainTripExecution;
	}



	public void mediator(MediatorOfObserversByOrder aMediator) {
		_mediator = aMediator;
		
	}
	
	public void interactWithcolleaguesBy(MediatorOfObserversByOrder aMediator) {
		aMediator.notify(this);
		
	}

	protected abstract String value();

	protected abstract Set<Integer> keys();

	protected abstract void update(NextNodeCommand nextNodeCommand);

	protected abstract void update(PreviousNodeCommand previousNodeCommand);

	protected abstract void update(LowerCommand lowerCommand);

	protected abstract void update(LastCharFormatter lastCharFormatter);

	

	

}
