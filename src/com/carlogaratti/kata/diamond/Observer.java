package com.carlogaratti.kata.diamond;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.carlogaratti.dna.core.Bag;

public class Observer extends ObserverSubject{
	
	
	private Object _valueAspect;
	private String _aspect;


	public Observer(String id) {
		 _id = id;
	} 
	
	
	public void aspects(Integer sequence, String value) {
		_aspects.put(sequence, value);
		
	}
	

	private void contents(Integer sequnce, String aspect, Object aValueAspect) {
		Map<String, Object> value = new HashMap<String, Object>();
		value.put(aspect, aValueAspect.toString());
		_content.put(sequnce, value);
		
	}

	@Override
	public void update(Bag bag) {
		_times++;
		incrementBy(1);
		_aspect = bag.key();
		_valueAspect = bag.get(_aspect).asObject();
		aspects(sequnce(), _aspect );
		contents(sequnce(), _aspect, _valueAspect );
		result(sequnce(), _valueAspect );
		
		callback();
	}

	private void result(Integer sequence, Object value) {
		String valueAsString = value.toString();
		_results.put(sequence, valueAsString);
		_mediator.Iam(this).changed(sequence);
		
	}

	@Override
	protected void update(NextNodeCommand nextNodeCommand) {
		incrementBy(1);
		String value = nextNodeCommand.value();
		result(sequnce(), value );
		
	}

	@Override
	protected void update(PreviousNodeCommand previousNodeCommand) {
		incrementBy(1);
		String value = previousNodeCommand.value();
		result(sequnce(), value );
		
	}
	
	@Override
	protected void update(LowerCommand lowerCommand) {
		incrementBy(1);
		String value = lowerCommand.value();
		result(sequnce(), value );
		
	}
	
	@Override
	protected void update(LastCharFormatter lastCharFormatter) {
		incrementBy(1);
		String value = lastCharFormatter.value();
		result(sequnce(), value );
		
	}

	@Override
	public void update(GetCommand getCommand) {
		_times = _times++;
		incrementBy(1);
		String aspect = getCommand.id();
		String valueAspect = getCommand.value();
		//_mediator.notify(this);
		aspects(sequnce(), aspect );
		contents(sequnce(), aspect, valueAspect );
		result(sequnce(), valueAspect );
		
		
	}


	protected void callback() {
		_chainTripExecution.acceptEvent(_aspect,_valueAspect.toString());
		
	}
	
	public  void setCallback(ChainTripExecution aChainTripExecution){
		_chainTripExecution = aChainTripExecution;
	}




	@Override
	protected String value() {
		return (String) _valueAspect;
	}




	@Override
	protected Set<Integer> keys() {
		return _results.keySet();
	}


	








	








	








	
















	

	
	
	

}
