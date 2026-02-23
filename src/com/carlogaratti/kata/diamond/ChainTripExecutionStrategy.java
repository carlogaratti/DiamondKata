package com.carlogaratti.kata.diamond;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class ChainTripExecutionStrategy extends ChainTripExecution {
	
	private String GET = "GET";
	private String GET_NO_NOTIFY = "GET_NO_NOTIFY";
	private String NEXT = "NEXT";
	private String PREV = "PREV";
	private String LOW = "LOWER";
	private String LAST_CHAR = "LAST_CHAR";
	
	
	private Map<String, Command>  _signalCommandMap = new HashMap<String, Command>();
	private Map<String, String> _aspects = new HashMap<String, String>();
	private Map<String, String> _valuesAspect = new HashMap<String, String>();
	
	

	public ChainTripExecutionStrategy(Map<String, Command> aCommandMap) {
		super(aCommandMap);
		_signalCommandMap.put(GET, _get);
		_signalCommandMap.put(GET_NO_NOTIFY, _getCommandNoNotify);
		_signalCommandMap.put(NEXT, _next);
		_signalCommandMap.put(PREV, _prev);
		_signalCommandMap.put(LOW, _lower);
		_signalCommandMap.put(LAST_CHAR, _lastChar);
		_aspects.put("CHANGE_GET_ALL", GET);
		_valuesAspect.put("GET_STOP_NOTIFY", GET_NO_NOTIFY);
	}

	
	@Override
	public void runWith(List<String> aTripMap) {
		for (String each : aTripMap) {
			_signalCommandMap.get(each).execute();
		}
		
	}

	

	@Override
	protected void acceptEvent(String aspect, String valueAspect) {
		String aspectUnderEvaluation = _aspects.get(aspect);
		String aspectValueUnderEvaluation = _valuesAspect.get(valueAspect);
		Command newGet = _signalCommandMap.get(aspectValueUnderEvaluation);
		_signalCommandMap.put(aspectUnderEvaluation, newGet);
	}

	

}
