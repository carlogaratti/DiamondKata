package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class ChainTripBuilder {
	
	private ChainTripExecution _tripStrategy;
	private String TOBE_DONE = "TOBE_DONE";
	private String GET = "GET";
	private String NEXT = "NEXT";
	private String PREV = "PREV";
	private String WAIT = "WAIT";
	private String LOWER = "LOWER";
	private String LAST_CHAR = "LAST_CHAR";
	private int _links;
	private List<String> _nodeCommand = new ArrayList<String>();
	private Map<String, Integer> _commandsForNode = new HashMap<String, Integer>();
	private List<List<String>> _forGNCommandString = new ArrayList<>();
	private List<String> _commandsToBeExecuted = new ArrayList<>();
	private String _lastRequest = "EMPTY";
	private String _lastChar;
	
	
	

	

	public ChainTripBuilder(int links, ChainTripExecution aTripStrategy) {
		_links = links;
		_tripStrategy = aTripStrategy;
		_tripStrategy.on(links);
	}


	public void run() {
		init();
		fillNodeCommand();
		merge();
		flat();
		System.out.println("_commandsToBeExecuted: " + _commandsToBeExecuted);
		_tripStrategy.runWith(_commandsToBeExecuted);
	}
	
	private void init() {
		List<String> first = new ArrayList<String>();
		first.add(TOBE_DONE);
		_forGNCommandString.add(0, first);
		
	}
	
	private void fillNodeCommand() {
		for (Entry<String, Integer> entry : _commandsForNode.entrySet()) {
		    String key = entry.getKey();
		    Integer value = entry.getValue();
		    for (int i = 0; i < value; i++) {;
		    	_nodeCommand.add(key);
			}
		}
		
	}
	private void flat() {
		_commandsToBeExecuted = _forGNCommandString.stream()
		        .flatMap(List::stream)
		        .collect(Collectors.toList());
	}


	private void merge() {
		_forGNCommandString.replaceAll( each -> each.contains(TOBE_DONE) ? _nodeCommand : each);
		
	}

	
	private void legForward() {
		for (int i = 0; i < _links; i++) {
			List<String> next = new ArrayList<String>();
			next.add(NEXT);
			_forGNCommandString.add(next);
			List<String> toBeDone = new ArrayList<String>();
			toBeDone.add(TOBE_DONE);
			_forGNCommandString.add(toBeDone);
		}
		
	}
	
	private void legBackward() {
		for (int i = 0; i < _links; i++) {
			List<String> prev = new ArrayList<String>();
			prev.add(PREV);
			_forGNCommandString.add(prev);
			List<String> toBeDone = new ArrayList<String>();
			toBeDone.add(TOBE_DONE);
			_forGNCommandString.add(toBeDone);
		}
			
	}
	

	public void addForward() {
		if (_lastRequest.equals("FORWARD")) return;
		legForward();
		_lastRequest = "FORWARD";
	}

	public void addBackward() {
		if (_lastRequest.equals("BACKWARD")) return;
		if (!_lastRequest.equals("FORWARD")) return;
		legBackward();
		_lastRequest = "BACKWARD";
	}




	public void addGet() {
		int currentValue = _commandsForNode.getOrDefault(GET, 0);
		 _commandsForNode.put(GET, currentValue+1);
		
	}




	public void addWait() {
		int currentValue = _commandsForNode.getOrDefault(WAIT, 0);
		 _commandsForNode.put(WAIT, currentValue+1);
		
	}




	public void addLower() {
		int currentValue = _commandsForNode.getOrDefault(LOWER, 0);
		 _commandsForNode.put(LOWER, currentValue+1);
		
	}


	public void addLastChar(String lastChar) {
		_lastChar = lastChar;
		int currentValue = _commandsForNode.getOrDefault(LAST_CHAR, 0);
		 _commandsForNode.put(LAST_CHAR, currentValue+1);
		
	}


	public void addLowerAndLastChar() {
		int currentValue = _commandsForNode.getOrDefault(LOWER_PLUS_LAST_CHAR, 0);
		 _commandsForNode.put(LOWER_PLUS_LAST_CHAR, currentValue+1);
		
	}




	

}
