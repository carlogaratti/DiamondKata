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
import com.carlogaratti.kata.diamond.GetCommand;
import com.carlogaratti.kata.diamond.Grid;
import com.carlogaratti.kata.diamond.MediatorOfObserversByOrder;
import com.carlogaratti.kata.diamond.Node;
import com.carlogaratti.kata.diamond.Observer;
import com.carlogaratti.kata.diamond.ObserverProxy;
import com.carlogaratti.kata.diamond.ObserverSubject;

public class StarterDiamond {
	public static void main(String[] args) {
	  	
	  	/* CORSTIUSCO LE CHAIN */
		System.out.println("CORSTIUSCO LE CHAIN");
		//CHAIN CARATTERI
		List<String> chars = new ArrayList<>();
		chars.add("A");chars.add("B");chars.add("C");chars.add("D");//chars.add("F");
		Chain contentChainChar = new Chain();
		for (String each : chars) {contentChainChar.add(each);}
		//CHAIN MOSSE PER DIAMANTE
		List<String> moves = new ArrayList<>();
		moves.add("P1RM1C");moves.add("P1RP1C");moves.add("M1RP1C");moves.add("M1RM1C");///chars.add("D");//chars.add("E");chars.add("F");
		Chain geometricDiamond = new Chain();
		for (String each : moves) {geometricDiamond.add(each);}
		//geometricDiamond.build();
		//CHAIN MOSSE PER SQUARE
		Chain geometricSquare = new Chain();
		geometricSquare.add("SRM1C");
		geometricSquare.add("P1RSC");
		geometricSquare.add("SRP1C");
		geometricSquare.add("M1RSC");// TODO Auto-generated method stub
		geometricSquare.build();
		Map<String, Chain> shapes = new HashMap<String, Chain>();
		shapes.put("diamond", geometricDiamond);
		shapes.put("square", geometricSquare);
		/* FINE CORSTIUSCO LE CHAIN */
		
		/* CREATO OSSERVATORI E LI COLLEGO AL MEDIATORE PIU OSSEVATORE PROXY PER POTER SELEZIONARE FINO A UN CERTO PUNTO DELLA CATENA*/
		System.out.println("CREATO OSSERVATORI E LI COLLEGO AL MEDIATORE");
		ObserverSubject observerForChar = new Observer("observerForChar");
		Observer observerForMoves = new Observer("observerForMoves");
		MediatorOfObserversByOrder mediatorC = new MediatorOfObserversByOrder();
		mediatorC.associate("observerForChar", "observerForMoves");
		observerForChar.mediator(mediatorC);
		observerForMoves.mediator(mediatorC);
		mediatorC.record(observerForChar);
		mediatorC.record(observerForMoves);
	  	ObserverSubject observerOfcontextAsObject = new Observer("observerOfcontextAsObject");
	  	ObserverProxy observerOfcontextAsObjectProxy = new ObserverProxy(observerOfcontextAsObject);
	  	observerOfcontextAsObjectProxy.addEventOfInterest("CHANGE_GET_ALL");
	  	/* FINE CREATO OSSERVATORI E LI COLLEGO AL MEDIATORE PIU OSSEVATORE PROXY PER POTER SELEZIONARE FINO A UN CERTO PUNTO DELLA CATENA*/
		
	  	
		// CONTEXT
	  	System.out.println("CREATO I CONTEXT");
	  	Bag contextAsObjectMoves = new Bag("context of chiain of moves");
	  	Bag contextAsObjectChar = new Bag("context of chiain");
	  	contextAsObjectChar.add(observerOfcontextAsObjectProxy); 
	  	
	  	// COMMAND BUILDER
	  	System.out.println("CREATO I BUILDER");
	  	CommandBuilder commandBuilderForChar = new CommandBuilder();
		commandBuilderForChar.context(contextAsObjectChar);
		commandBuilderForChar.add("nextCommand");
		commandBuilderForChar.add("previousCommand");
		commandBuilderForChar.add("doNotmoveCommand");
		commandBuilderForChar.add("getCommandNoNotify");
		commandBuilderForChar.add("getCommand").observedBy(observerForChar);
		commandBuilderForChar.addMultiCommand("nextCommand|getCommand");
		commandBuilderForChar.addMultiCommand("doNotmoveCommand|getCommand");
		commandBuilderForChar.addMultiCommand("previousCommand|getCommand");
		Map<String, Command> commandMapForChar = commandBuilderForChar.build();
		
		CommandBuilder commandBuilderForMoves = new CommandBuilder();
		commandBuilderForMoves.context(contextAsObjectMoves);
		commandBuilderForMoves.add("nextCommand");
		commandBuilderForMoves.add("previousCommand");
		commandBuilderForMoves.add("doNotmoveCommand");
		commandBuilderForMoves.add("getCommand").observedBy(observerForMoves);
		commandBuilderForMoves.addMultiCommand("nextCommand|getCommand");
		commandBuilderForMoves.addMultiCommand("doNotmoveCommand|getCommand");
		commandBuilderForMoves.addMultiCommand("previousCommand|getCommand");
		Map<String, Command> commandMap = commandBuilderForMoves.build();
	  	
		// CHAIN TRIP EXECUTOR
		System.out.println("CREATO I CHAIN TRIP EXECUTOR");
		ChainTripExecutionStrategy rtsChainTripRoundStrategyForChar = new ChainTripExecutionStrategy(commandMapForChar);
		observerOfcontextAsObjectProxy.setCallback(rtsChainTripRoundStrategyForChar);
		observerForChar.setCallback(rtsChainTripRoundStrategyForChar);
		rtsChainTripRoundStrategyForChar.addGet();
		
		ChainTripExecutionStrategy rtsChainTripRoundStrategy = new ChainTripExecutionStrategy(commandMap);
		
		// TRIP 
		System.out.println("CREATO I TRIP");
		Node nodes = contentChainChar.nodes();
		int linkForChar = contentChainChar.links();
		contextAsObjectChar.putKey("currentNode").asObject(nodes);
		ChainTripBuilder chainTripBuilderForChar = new ChainTripBuilder(linkForChar, rtsChainTripRoundStrategyForChar);
		chainTripBuilderForChar.addForward();
		chainTripBuilderForChar.addBackward();
		chainTripBuilderForChar.addForward();
		chainTripBuilderForChar.addBackward();
		
		
		Node initialNode = new Node();
		initialNode.value( "0," + Integer.toString(contentChainChar.links()) );
		contextAsObjectMoves.putKey("currentNode").asObject(initialNode);
		GetCommand getInitial = new GetCommand();
		getInitial.add(observerForMoves);
		getInitial.context(contextAsObjectMoves);
		getInitial.execute();
		
		Node firstNodeForSquare = geometricSquare.nodes();
		Node firstNodeForDiamond = geometricDiamond.nodes();
		
		
		//contextAsObjectMoves.putKey("currentNode").asObject(firstNodeForDiamond);
		
		int linkForMovesAndDiamond = geometricDiamond.links();
		int linkForMovesAndSquare = geometricSquare.links();
		int linksForMoves = linkForMovesAndDiamond = linkForMovesAndSquare;
		
		
		contextAsObjectMoves.putKey("currentNode").asObject(firstNodeForSquare);
		//contextAsObjectMoves.putKey("currentNode").asObject(firstNodeForDiamond);

		ChainTripBuilder chainForMoves = new ChainTripBuilder(linksForMoves, rtsChainTripRoundStrategy); ////geometricDiamond
		int contentChainCharLinks =  contentChainChar.links();
		for (int i = 1; i < contentChainCharLinks; i++) {
			chainForMoves.addOldGet();
		}
		chainForMoves.addForward();
		// TRIP RUN
		System.out.println(" RUN DEI TRIP");
		chainTripBuilderForChar.run();
		chainForMoves.run();
		
		// COME SONO POPOLATI I DUE OBSERVER DOPO I TRIP RUN
		System.out.println("COME SONO POPOLATI I DUE OBSERVER DOPO I TRIP RUN");
		observerForChar.state();
		observerForMoves.state();
		
		// MEDIATORE PRIMA DEL MERGE
		System.out.println("MEDIATORE PRIMA DEL MERGE");
		mediatorC.result();
		
		// MERGE DEL MEDIATORE
		System.out.println("MERGE DEL MEDIATORE");
		observerForChar.notify(mediatorC);
		
		// MEDIATORE DOPO IL MERGE
		System.out.println("MEDIATORE DOPO DEL MERGE");
		mediatorC.result();
		
		// PARTE GRAFICA
		System.out.println("RUN DELLA GRAFICA");
		Grid gridForC = new Grid();
		int gridSideC = contentChainChar.links()*2 + 1;
		gridForC.howManyRow(gridSideC);
		gridForC.howManyColumn(gridSideC);
		gridForC.moves(mediatorC.getResult());
		gridForC.elaborate();
	 	gridForC.show();	
	 	
	}



}
