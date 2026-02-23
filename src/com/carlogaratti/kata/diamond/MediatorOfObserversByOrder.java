package com.carlogaratti.kata.diamond;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MediatorOfObserversByOrder {

	Map<String, String> birilliAndMovesAssociation = new HashMap<String, String>();
	Map<String, ObserverSubject> _observers = new HashMap<String, ObserverSubject>();
	private List<Map<String, String>> _result = new LinkedList<Map<String,String>>();
	private String _observerId ="not yet runned notify";
	private ObserverSubject _currentObserver;
	Map<String, List<Integer>> _observersResultMap = new HashMap<String, List<Integer>>();
	private ObserverSubject _observerToBeMerged;
	private ObserverSubject _observerToBeMergedWith;
	
	public MediatorOfObserversByOrder() {
		
	}

	public void associate(ObserverSubject anObserver, ObserverSubject anotherObserver) {
		String anObserverId = anObserver.id();
		String anOtherObserverId = anotherObserver.id();
		associate(anObserverId, anOtherObserverId);
		associate(anOtherObserverId, anObserverId);
		record(anObserver);
		record(anotherObserver);
		anObserver.mediator(this);
		anotherObserver.mediator(this);
	}
	
	public void notify(ObserverSubject anObserver) {
		_result.clear();
		_observerId = anObserver.id();
		String associatedObserverId = birilliAndMovesAssociation.get(_observerId);
		ObserverSubject observer = _observers.get(associatedObserverId);
		Set<Integer> keys = anObserver.keys();
		for (Integer each : keys) {
			String associatedValue = observer.value(each);
			Map<String, String> elem = new HashMap<String, String>();
			elem.put(anObserver.value(each), associatedValue);
			_result.add(elem);
		}
		
	}
	
	public MediatorOfObserversByOrder merge(ObserverSubject anObserverToBeMerged) {
		_observerToBeMerged = anObserverToBeMerged;
		return this;
		
	}
	
	public void with(ObserverSubject observerToBeMergedWith) {
		_result.clear();
		_observerToBeMergedWith = observerToBeMergedWith;
		String observerToBeMergedId = _observerToBeMerged.id();
		String observerToBeMergedWithId = observerToBeMergedWith.id();
		List<Integer> observerToBeMergedIndexes = _observersResultMap.get(observerToBeMergedId);
		List<Integer> observerToBeMergedWithIndexes = _observersResultMap.get(observerToBeMergedWithId);
		System.out.println(observerToBeMergedIndexes);
		System.out.println(observerToBeMergedWithIndexes);
		for (Integer each : observerToBeMergedIndexes) {
			String valueKey = _observerToBeMerged.value(each);
			String valueTobeMerged = observerToBeMergedWith.value(each);
			Map<String, String> elem = new HashMap<String, String>();
			elem.put(valueKey, valueTobeMerged);
			_result.add(elem);
		}
		
	}
	
	

	public void result() {
		System.out.println("result of Mediator for " + _observersResultMap.size() + ": "+ _observersResultMap);
		System.out.println("result of Mediator for " + _observerToBeMerged.id() +  " merged with " +  _observerToBeMergedWith.id() + " : "+ Arrays.toString(_result.toArray()));
		
	}

	public List<Map<String, String>> getResult() {
		return _result;
	}

	private void associate(String anObserver, String anotherObserver) {
		birilliAndMovesAssociation.put(anObserver, anotherObserver);
		birilliAndMovesAssociation.put(anotherObserver, anObserver);
		
	}

	private void record(ObserverSubject anObserver) {
		String observerId = anObserver.id();
		_observers.put(observerId, anObserver);
		
	}

	public MediatorOfObserversByOrder Iam(Observer observer) {
		 _currentObserver = observer;
		 return this;
	}
	
	public void changed(Integer anIndex) {
		
		String currentObserverId = _currentObserver.id();
		List<Integer>  currentValue = _observersResultMap.getOrDefault(currentObserverId, new ArrayList<>());
		currentValue.add(anIndex);
		_observersResultMap.put(currentObserverId, currentValue);
	}

	

	
	

}
