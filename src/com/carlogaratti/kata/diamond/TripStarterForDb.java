package com.carlogaratti.kata.diamond;

import java.util.HashMap;
import java.util.Map;

public class TripStarterForDb {
	
	public static void main(String[] args) {
		System.out.println("--DATABASE--");
		Observer observerForColumns = new Observer("observerForColumns");
		Observer observerForValues = new Observer("observerForValues");
		Observer observerForMoves = new Observer("observerForMoves");
		
		MediatorOfObserversByOrder mediator = new MediatorOfObserversByOrder();
		mediator.associate("observerForColumns", "observerForValues");
		observerForColumns.mediator(mediator);
		observerForValues.mediator(mediator);
		mediator.record(observerForColumns);
		mediator.record(observerForValues);
		
		
		//creo e lancio catena colonne
		Chain columnChain = new Chain();
		columnChain.add("nome");
		columnChain.add("cognome");
		columnChain.add("eta");
		navigateChainAndGetOnObserver(observerForColumns, 1, columnChain);
		//creo e lancio catena righe
		Chain valueChain = new Chain();
		valueChain.add("carlo");
		valueChain.add("garatti");
		valueChain.add("49");
		navigateChainAndGetOnObserver(observerForValues, 1, valueChain);
		//creo e lancio catena moves
		Chain movesChain = new Chain();
		movesChain.add("SRP1C");
		int colInitialPositionA = 0;
		Node initialA = new Node();
		initialA.value( "0," + Integer.toString(colInitialPositionA) );
		GetCommand getInitialForA = new GetCommand();
		getInitialForA.add(observerForMoves);
		Map<String, Object> mapForInitialA = new HashMap<String, Object>();
		mapForInitialA.put("currentNode", initialA);
		mapForInitialA.put("id", "1");
		getInitialForA.context(mapForInitialA);
		getInitialForA.execute();
		
		//************ stampa riga COLONNE *******************************
		//   setup mediator delle mosse per COLONNE
		MediatorOfObserversByOrder mediatorForMoves = new MediatorOfObserversByOrder();
		mediatorForMoves.associate("observerForColumns", "observerForMoves");
		observerForColumns.mediator(mediatorForMoves);
		observerForMoves.mediator(mediatorForMoves);
		mediatorForMoves.record(observerForColumns);
		mediatorForMoves.record(observerForMoves);
		navigateChainAndGetOnObserver(observerForMoves, 3, movesChain);
		//fine setup mediator delle mosse per COLONNE
		observerForColumns.notify(mediatorForMoves);
		Grid gridForColumn = new Grid();
		gridForColumn.moves(mediatorForMoves.getResult());
		gridForColumn.howManyRow(1);
		gridForColumn.howManyColumn(columnChain.lenght());
		gridForColumn.elaborate();
		gridForColumn.show();
		
		//************ stampa riga VALUES *******************************
		//   setup mediator delle mosse per VALUES
		mediatorForMoves.associate("observerForValues", "observerForMoves");
		observerForValues.mediator(mediatorForMoves);
		observerForMoves.mediator(mediatorForMoves);
		mediatorForMoves.record(observerForValues);
		mediatorForMoves.record(observerForMoves);
	    navigateChainAndGetOnObserver(observerForMoves, 3, movesChain);
		// fine setup mediator delle mosse
		observerForValues.notify(mediatorForMoves);
		//mediatorForMoves.result();
		Grid gridForValues = new Grid();
		gridForValues.moves(mediatorForMoves.getResult());
		gridForValues.howManyRow(1);
		gridForValues.howManyColumn(valueChain.lenght());
		gridForValues.elaborate();
		gridForValues.show();
		
		
	}
	
	private static void navigateChainAndGetOnObserver(Observer observer, int links, Chain chain ) {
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
		
		OnlyForwardTripWihStopStrategy rts = new OnlyForwardTripWihStopStrategy(commandMap);
		
		//RUN FOR REST
		context.put("currentNode",chain.first());
		rts.stops(links);
		ChainTripBuilder tripForRest = new ChainTripBuilder(chain, rts);
		tripForRest.run();
		System.out.println();
	}

}
