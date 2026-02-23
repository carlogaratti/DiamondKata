package com.carlogaratti.kata.diamond.starter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.carlogaratti.dna.core.Bag;
import com.carlogaratti.kata.diamond.Chain;
import com.carlogaratti.kata.diamond.ChainTripBuilder;
import com.carlogaratti.kata.diamond.ChainTripExecutionStrategy;
import com.carlogaratti.kata.diamond.Command;
import com.carlogaratti.kata.diamond.CommandBuilder;
import com.carlogaratti.kata.diamond.MediatorOfObserversByOrder;
import com.carlogaratti.kata.diamond.Node;
import com.carlogaratti.kata.diamond.Observer;
import com.carlogaratti.kata.diamond.ObserverProxy;
import com.carlogaratti.kata.diamond.ObserverSubject;

public class StarterFreeStyleNode {
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		/* CORSTIUSCO LE CHAIN */
		System.out.println("CORSTIUSCO LE CHAIN");
		//CHAIN CARATTERI
		List<String> chars = new ArrayList<>();
		chars.add("A");chars.add("B");chars.add("C");//chars.add("D");//chars.add("F");
		Chain contentChainChar = new Chain();
		for (String each : chars) {contentChainChar.add(each);}
		
		
		/* CREATO OSSERVATORI E LI COLLEGO AL MEDIATORE PIU OSSEVATORE PROXY PER POTER SELEZIONARE FINO A UN CERTO PUNTO DELLA CATENA*/
		System.out.println("CREATO OSSERVATORI E LI COLLEGO AL MEDIATORE");
		ObserverSubject observerForGet = new Observer("observerForGet");
		ObserverSubject observerForNext = new Observer("observerForNext");
		ObserverSubject observerForPrev = new Observer("observerForPrev");
		ObserverSubject observerForLower = new Observer("observerForLower");
		ObserverSubject observerForLastChar = new Observer("observerForLastChar");
	  	ObserverSubject observerOfcontextAsObject = new Observer("observerOfcontextAsObject");
	  	ObserverProxy observerOfcontextAsObjectProxy = new ObserverProxy(observerOfcontextAsObject);
	  	observerOfcontextAsObjectProxy.addEventOfInterest("CHANGE_GET_ALL");
		MediatorOfObserversByOrder mediatorByOrder = new MediatorOfObserversByOrder();
		observerForGet.mediator(mediatorByOrder);
	  	observerForLower.mediator(mediatorByOrder);
		observerForLastChar.mediator(mediatorByOrder);
	  	/* FINE CREATO OSSERVATORI E LI COLLEGO AL MEDIATORE PIU OSSEVATORE PROXY PER POTER SELEZIONARE FINO A UN CERTO PUNTO DELLA CATENA*/
		
	  	
		// CONTEXT
	  	System.out.println("CREATO I CONTEXT");
	  	Bag contextAsObjectChar = new Bag("context of chiain");
	  	contextAsObjectChar.add(observerOfcontextAsObjectProxy); 
	  	
	  	// COMMAND BUILDER
	  	System.out.println("CREATO I BUILDER");
	  	CommandBuilder commandBuilderForChar = new CommandBuilder();
		commandBuilderForChar.context(contextAsObjectChar);
		commandBuilderForChar.add("nextCommand");
		commandBuilderForChar.add("doNotmoveCommand");
		commandBuilderForChar.add("getCommandNoNotify");
		commandBuilderForChar.add("lowerCommand").observedBy(observerForLower);
		commandBuilderForChar.add("previousCommand").observedBy(observerForPrev);
		commandBuilderForChar.add("getCommand").observedBy(observerForGet);
		commandBuilderForChar.add("nextCommand").observedBy(observerForNext);
		commandBuilderForChar.add("lastCharCommand").observedBy(observerForLastChar);
		commandBuilderForChar.addMultiCommand("nextCommand|getCommand");
		commandBuilderForChar.addMultiCommand("doNotmoveCommand|getCommand");
		commandBuilderForChar.addMultiCommand("previousCommand|getCommand");
		Map<String, Command> commandMapForChar = commandBuilderForChar.build();
		
	  	
		// CHAIN TRIP EXECUTOR
		System.out.println("CREATO I CHAIN TRIP EXECUTOR");
		ChainTripExecutionStrategy rtsChainTripRoundStrategyForChar = new ChainTripExecutionStrategy(commandMapForChar);
		observerOfcontextAsObjectProxy.setCallback(rtsChainTripRoundStrategyForChar);
		observerForGet.setCallback(rtsChainTripRoundStrategyForChar);
		
		
		// TRIP 
		System.out.println("CREATO I TRIP");
		Node nodes = contentChainChar.nodes();
		int linkForChar = contentChainChar.links();
		contextAsObjectChar.putKey("currentNode").asObject(nodes);
		ChainTripBuilder chainTripBuilderForChar = new ChainTripBuilder(linkForChar, rtsChainTripRoundStrategyForChar);
		//chainTripBuilderForChar.addOldGet();
		//chainTripBuilderForChar.addGet();
		chainTripBuilderForChar.addGet();
		chainTripBuilderForChar.addGet();
		chainTripBuilderForChar.addLower();
		chainTripBuilderForChar.addLastChar("_");
		
		chainTripBuilderForChar.addForward();
		chainTripBuilderForChar.addBackward();
		
		
		System.out.println("RUN DEI TRIP");
		chainTripBuilderForChar.run();

		// COME SONO POPOLATI I DUE OBSERVER DOPO I TRIP RUN
		System.out.println("COME SONO POPOLATI I DUE OBSERVER DOPO I TRIP RUN");
		observerForGet.state();
		observerForNext.state();
		observerForPrev.state();
		observerForLower.state();
		observerForLastChar.state();
		
		// FACCIO MERGE DEGLI OBSERVER
		System.out.println("MERGE DEGLI OBSERVER");
		mediatorByOrder.merge(observerForGet).with(observerForLastChar);
		mediatorByOrder.result();
		mediatorByOrder.merge(observerForLastChar).with(observerForGet);
		mediatorByOrder.result();
		
		
	}
}
