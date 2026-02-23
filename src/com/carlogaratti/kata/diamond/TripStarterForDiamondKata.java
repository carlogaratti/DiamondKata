package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.carlogaratti.dna.core.Bag;

public class TripStarterForDiamondKata {
	


	public static void main(String[] args) {
		
	newStrategy();
		//Refactored("B", "diamond");
		//Refactored("B", "square");
	}


	private static void newStrategy() {
		
		
		ObserverSubject observerForChar = new Observer("observerForChar");
	  	ObserverSubject observerOfcontextAsObject = new Observer("observerOfcontextAsObject");
	  	ObserverProxy observerOfcontextAsObjectProxy = new ObserverProxy(observerOfcontextAsObject);
	  	observerOfcontextAsObjectProxy.addEventOfInterest("CHANGE_GET_ALL");
	  	//observerOfcontextAsObjectProxy.addEventOfInterest("logs");
	  	
	  	
		//FARLO DINAMICO SCORRENDO LA CATENA!!!!
		List<String> chars = new ArrayList<>();
		chars.add("A");chars.add("B");chars.add("C");//chars.add("D");chars.add("E");chars.add("F");
		Chain contentChain = new Chain();
		for (String each : chars) {contentChain.add(each);}
		//contentChain.build();
		//contentChain.show();
		//END FARLO DINAMICO SCORRENDO LA CATENA!!!!
		NewStrategyforCharacter(observerForChar, observerOfcontextAsObjectProxy,  contentChain);
		observerOfcontextAsObjectProxy.state();
		observerForChar.state();
		observerForChar.result();
	//	//observerOfcontextAsObjectProxy.times();
	//	observerOfcontextAsObject.times();
	
		
	}


	private static void NewStrategyforCharacter(ObserverSubject observerForChar, ObserverSubject observerOfcontext, Chain contentChain) {
		Map<String, Object> context = new HashMap<>();
		Bag contextAsObject = new Bag("context of chiain");
		contextAsObject.add(observerOfcontext);
		CommandBuilder commandBuilder = new CommandBuilder();
		commandBuilder.context(context);
		commandBuilder.context(contextAsObject);
		commandBuilder.add("nextCommand");
		commandBuilder.add("previousCommand");
		commandBuilder.add("doNotmoveCommand");
		commandBuilder.add("getCommandNoNotify");
		commandBuilder.add("getCommand").observedBy(observerForChar);
		commandBuilder.addMultiCommand("nextCommand|getCommand");
		commandBuilder.addMultiCommand("doNotmoveCommand|getCommand");
		commandBuilder.addMultiCommand("previousCommand|getCommand");
		Map<String, Command> commandMap = commandBuilder.build();
		//SETUP
		
		//context.put("currentNode", contentChain.nodes());
		
		//ChainTripOnlyForwardStrategyUntil rtsChainTripOnlyForwardStrategyUntil = new ChainTripOnlyForwardStrategyUntil(commandMap);
		//rtsChainTripOnlyForwardStrategyUntil.until("B");
		//RUN
		//Trip triprtsChainTripOnlyForwardStrategyUntil = new Trip(contentChain, rtsChainTripOnlyForwardStrategyUntil);
		//triprtsChainTripOnlyForwardStrategyUntil.run();
		
		ChainTripExecutionStrategy rtsChainTripRoundStrategy = new ChainTripExecutionStrategy(commandMap);
		observerOfcontext.setCallback(rtsChainTripRoundStrategy);
		observerForChar.setCallback(rtsChainTripRoundStrategy);
		rtsChainTripRoundStrategy.addGet();
		
		List<Command> commandList = new ArrayList<Command>();
		Node nodes = contentChain.nodes();
		context.put("currentNode", contentChain.nodes());
		contextAsObject.putKey("currentNode").asObject(nodes);
		//contextAsObject.putKey("stopAt").asString("C");
		contextAsObject.putKey("logs").asList(commandList);
		
		//RUN
		ChainTripBuilder chainTripBuilder = new ChainTripBuilder(contentChain, rtsChainTripRoundStrategy);
		chainTripBuilder.addForward();
		chainTripBuilder.addBackward();
		chainTripBuilder.addForward();
		chainTripBuilder.addBackward();
		chainTripBuilder.run();
		
	}


	private static void Refactored(String until, String shape) {
		final int UN_GIRO_OROLOGIO =2;
		
	    //MOSSE PER FUGURE GEOMETRICHE
	    
	    Chain geometricDiamond = new Chain();
		geometricDiamond.add("P1RM1C");
		geometricDiamond.add("P1RP1C");
		geometricDiamond.add("M1RP1C");
		geometricDiamond.add("M1RM1C");
		geometricDiamond.build();
		
		Chain geometricSquare = new Chain();
		geometricSquare.add("SRM1C");
		geometricSquare.add("P1RSC");
		geometricSquare.add("SRP1C");
		geometricSquare.add("M1RSC");// TODO Auto-generated method stub
		geometricSquare.build();
		
		Map<String, Chain> shapes = new HashMap<String, Chain>();
		shapes.put("square", geometricSquare);
		shapes.put("diamond", geometricDiamond);
		
		Observer observerForChar = new Observer("observerForChar");
		Observer observerForMoves = new Observer("observerForMoves");
		MediatorOfObserversByOrder mediatorC = new MediatorOfObserversByOrder();
		mediatorC.associate("observerForChar", "observerForMoves");
		observerForChar.mediator(mediatorC);
		observerForMoves.mediator(mediatorC);
		mediatorC.record(observerForChar);
		mediatorC.record(observerForMoves);
		
		//FARLO DINAMICO SCORRENDO LA CATENA!!!!
		List<String> chars = new ArrayList<>();
		chars.add("A");chars.add("B");chars.add("C");//chars.add("D");//chars.add("F");chars.add("G");
		Chain contentChain = new Chain();
		for (String each : chars) {contentChain.add(each);}
		//contentChain.build();
		//contentChain.show();
		//END FARLO DINAMICO SCORRENDO LA CATENA!!!!
		
		int colInitialPositionC = contentChain.links();
		Node initialC = new Node();
		initialC.value( "0," + Integer.toString(colInitialPositionC) );
		forMoves(initialC, observerForMoves, contentChain.links(), shapes.get(shape));
		forCharacter(observerForChar, UN_GIRO_OROLOGIO, contentChain);
		
		observerForChar.notify(mediatorC);
		observerForChar.state();
		observerForMoves.state();
		mediatorC.result();
		Grid gridForC = new Grid();
		int gridSideC = contentChain.links()*2 + 1;
		gridForC.howManyRow(gridSideC);
		gridForC.howManyColumn(gridSideC);
		gridForC.moves(mediatorC.getResult());
		gridForC.elaborate();
	 	gridForC.show();	
	 	
	}


	private static void forCharacter(Observer observer, int CONST_ROUND, Chain chain) {
		Map<String, Object> context = new HashMap<>();
		
		CommandBuilder commandBuilder = new CommandBuilder();
		commandBuilder.context(context);
		commandBuilder.add("nextCommand");
		commandBuilder.add("previousCommand");
		commandBuilder.add("doNotmoveCommand");
		commandBuilder.add("getCommand").observedBy(observer);
		commandBuilder.addMultiCommand("nextCommand|getCommand");
		commandBuilder.addMultiCommand("doNotmoveCommand|getCommand");
		commandBuilder.addMultiCommand("previousCommand|getCommand");
		Map<String, Command> commandMap = commandBuilder.build();
		//SETUP
		
		context.put("currentNode", chain.nodes());
		ChainTripExecution rts = new RoundTripStrategy(commandMap);
		
		//RUN
		
//		rts.times(CONST_ROUND);
		ChainTripBuilder trip = new ChainTripBuilder(chain, rts);
		trip.run();
	}
	

	private static void forMoves(Node initialNode, Observer observer, int links, Chain chain ) {
		GetCommand getInitial = new GetCommand();
		getInitial.add(observer);
		Map<String, Object> mapForInitialB = new HashMap<String, Object>();
		mapForInitialB.put("currentNode", initialNode);
		mapForInitialB.put("id", "1");
		getInitial.context(mapForInitialB);
		getInitial.execute();
		
		
		Map<String, Object> context = new HashMap<>();
		CommandBuilder commandBuilder = new CommandBuilder();
		commandBuilder.context(context);
		commandBuilder.add("nextCommand");
		commandBuilder.add("previousCommand");
		commandBuilder.add("doNotmoveCommand");
		commandBuilder.add("getCommand").observedBy(observer);
		commandBuilder.addMultiCommand("nextCommand|getCommand");
		commandBuilder.addMultiCommand("doNotmoveCommand|getCommand");
		commandBuilder.addMultiCommand("previousCommand|getCommand");
		Map<String, Command> commandMap = commandBuilder.build();
		//SETUP
		Node first = chain.first();
		System.out.println(first.value());
		context.put("currentNode",first);
		OnlyForwardTripWihStopStrategy rts = new OnlyForwardTripWihStopStrategy(commandMap);
		
		//RUN FOR REST
		int howManyFurtherStops = links -1;
		for (int i = 0; i < howManyFurtherStops; i++) {
			rts.addGet();
		}
		ChainTripBuilder tripForRest = new ChainTripBuilder(chain, rts);
		tripForRest.run();
		System.out.println();
	}
}
