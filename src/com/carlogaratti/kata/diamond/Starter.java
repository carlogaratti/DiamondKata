package com.carlogaratti.kata.diamond;

import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

public class Starter {
	
	public static void main(String[] args) {
			int passoPersecondi = 3;
			int passoPerDiamond = 0;
			//secondi(5);
			//addNodeWithoutChain();
			//diamondKata(passoPerDiamond);
			kataWithmoveWithSameNodeforAB();
			//kataWithmoveWithSameNodeforABC();
			//incrementBy(0, 3);
			//incrementByWithoutIncrement(0, 3);
			//decrementBy(1, 10);
			//getPlusAddVSincrement();
			
	}

	private static void kataWithmoveWithSameNodeforABC() {

		//SETUP CARATTERI
		Node initial = new Node();
		Chain fullChain = new Chain();
		fullChain.add(initial);
		Node nodeA = new Node();
		nodeA.value("A");
		Node nodeB = new Node();
		nodeB.value("B");
		Node nodeC = new Node();
		nodeC.value("C");
		Node nodeD = new Node();
		nodeD.value("D");
		fullChain.add(nodeA);
		fullChain.add(nodeB);
		fullChain.add(nodeC);
		fullChain.add(nodeD);
		

		Map<String, Object> context = new HashMap<>();
		context.put("currentNode", fullChain.first());
		
		Command waitCommand = new WaitCommand();
		Command nextCommand = new NextNodeCommand();
		Command previousCommand = new PreviousNodeCommand();
		Command doNotmoveCommand = new DoNotmoveCommand();
		GetCommand getComnmand = new GetCommand();
		
		nextCommand.context(context );
		getComnmand.context(context);
		previousCommand.context(context);
		doNotmoveCommand.context(context );
		
		
		// SETUP MOSSE PER DISEGNARE DIAMOND
		Node initialMove = new Node();
		Chain fullChainMove = new Chain();
		fullChainMove.add(initialMove);
		Node nodeAMove = new Node();
		nodeAMove.value("2");
		Node nodeBMove = new Node();
		nodeBMove.value("P1RM1C");
		Node nodeCMove = new Node();
		nodeCMove.value("P1RP1C");
		Node nodeDMove = new Node();
		nodeDMove.value("M1RP1C");
		Node nodeEMove = new Node();
		nodeEMove.value("M1RM1C");
		fullChainMove.add(nodeAMove);
		fullChainMove.add(nodeBMove);
		fullChainMove.add(nodeCMove);
		fullChainMove.add(nodeDMove);
		fullChainMove.add(nodeEMove);
		

		Map<String, Object> contextMove = new HashMap<>();
		contextMove.put("currentNode", fullChainMove.first());
		
		Command waitCommandMove = new WaitCommand();
		Command nextCommandMove = new NextNodeCommand();
		Command previousCommandMove = new PreviousNodeCommand();
		Command doNotmoveCommandMove = new DoNotmoveCommand();
		GetCommand getComnmandMove = new GetCommand();
		
		nextCommandMove.context(contextMove );
		getComnmandMove.context(contextMove);
		previousCommandMove.context(contextMove);
		doNotmoveCommandMove.context(contextMove );
		
		
		// ESECUZIONE
		//Character A move on 02
		nextCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		nextCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " + getComnmandMove.value());
		
		//Character B move on P1RM1C
		nextCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		nextCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		//Character C move on P1RM1C
		nextCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		doNotmoveCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		//Character B move on P1RP1C
		previousCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		nextCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		//Character A move on P1RP1C
		previousCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		doNotmoveCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		//Character B move on M1RP1C
		nextCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		nextCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		//Character C move on M1RP1C
		nextCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		doNotmoveCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		//Character B move on M1RM1C
		previousCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		nextCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		//Character A move on M1RM1C
		previousCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		doNotmoveCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		
		
		
		
	}

	private static void kataWithmoveWithSameNodeforAB() {
		
		//SETUP CARATTERI
		Node initial = new Node();
		Chain fullChain = new Chain();
		fullChain.add(initial);
		Node nodeA = new Node();
		nodeA.value("A");
		Node nodeB = new Node();
		nodeB.value("B");
		Node nodeC = new Node();
		nodeC.value("C");
		Node nodeD = new Node();
		nodeD.value("D");
		fullChain.add(nodeA);
		fullChain.add(nodeB);
		fullChain.add(nodeC);
		fullChain.add(nodeD);
		

		Map<String, Object> context = new HashMap<>();
		context.put("currentNode", fullChain.first());
		
		Command waitCommand = new WaitCommand();
		Command nextCommand = new NextNodeCommand();
		Command previousCommand = new PreviousNodeCommand();
		Command doNotmoveCommand = new DoNotmoveCommand();
		GetCommand getComnmand = new GetCommand();
		
		nextCommand.context(context );
		getComnmand.context(context);
		previousCommand.context(context);
		doNotmoveCommand.context(context );
		
		
		// SETUP MOSSE PER DISEGNARE DIAMOND
		Node initialMove = new Node();
		Chain fullChainMove = new Chain();
		fullChainMove.add(initialMove);
		Node nodeAMove = new Node();
		nodeAMove.value("01");
		Node nodeBMove = new Node();
		nodeBMove.value("P1RM1C");
		Node nodeCMove = new Node();
		nodeCMove.value("P1RP1C");
		Node nodeDMove = new Node();
		nodeDMove.value("M1RP1C");
		Node nodeEMove = new Node();
		nodeEMove.value("M1RM1C");
		fullChainMove.add(nodeAMove);
		fullChainMove.add(nodeBMove);
		fullChainMove.add(nodeCMove);
		fullChainMove.add(nodeDMove);
		fullChainMove.add(nodeEMove);
		

		Map<String, Object> contextMove = new HashMap<>();
		contextMove.put("currentNode", fullChainMove.first());
		
		Command waitCommandMove = new WaitCommand();
		Command nextCommandMove = new NextNodeCommand();
		Command previousCommandMove = new PreviousNodeCommand();
		Command doNotmoveCommandMove = new DoNotmoveCommand();
		GetCommand getComnmandMove = new GetCommand();
		
		nextCommandMove.context(contextMove );
		getComnmandMove.context(contextMove);
		previousCommandMove.context(contextMove);
		doNotmoveCommandMove.context(contextMove );
		
		
		// ESECUZIONE
		
		nextCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		nextCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " + getComnmandMove.value());
		
		
		nextCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		nextCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		previousCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		nextCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		nextCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		nextCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		previousCommand.execute();
		getComnmand.execute();
		System.out.print("Character " +getComnmand.value());
		nextCommandMove.execute();
		getComnmandMove.execute();
		System.out.println(" move on " +getComnmandMove.value());
		
		
		
	}

	private static void incrementByWithoutIncrement(int initialValue, int count) {
		Node initial = new Node();
		initial.value("INITIAL");
		Map<String, Object> context = new HashMap<>();
		context.put("currentNode", initial);
		context.put("newValue", Integer.toString(initialValue));
		AddNextNodeCommand addNodeCommand = new AddNextNodeCommand();
		GetCommand getComnmand = new GetCommand();
		SumCommand sumCommand = new SumCommand();
		addNodeCommand.context(context );
		getComnmand.context(context);
		sumCommand.context(context);
		addNodeCommand.keyValue("newValue");
		addNodeCommand.execute();
		getComnmand.execute();
		
		// increment by count
		
		for (int i = 0; i < count; i++) {
			context.put("firstAdding", getComnmand.value());
			context.put("secondAdding", "1");
			sumCommand.execute();
			addNodeCommand.keyValue("execution_result");
			addNodeCommand.execute();
			getComnmand.execute();
			System.out.println(getComnmand.value());
			
		}
		
		
		
	}

	private static void getPlusAddVSincrement() {
		Node initial = new Node();
		initial.value("INITIAL");
		Map<String, Object> context = new HashMap<>();
		context.put("currentNode", initial);
		context.put("newValue", "4");
		AddNextNodeCommand addNodeCommand = new AddNextNodeCommand();
		GetCommand getComnmand = new GetCommand();
		SumCommand sumCommand = new SumCommand();
		addNodeCommand.context(context );
		getComnmand.context(context);
		sumCommand.context(context);
		addNodeCommand.keyValue("newValue");
		addNodeCommand.execute();
		getComnmand.execute();
		
		System.out.println(getComnmand.value());
		context.put("firstAdding", getComnmand.value());
		context.put("secondAdding", "10");
		sumCommand.execute();
		addNodeCommand.keyValue("execution_result");
		addNodeCommand.execute();
		getComnmand.execute();
		System.out.println(getComnmand.value());
	}

	private static void addNodeWithoutChain() {
		
		Node initial = new Node();
		initial.value("INITIAL");
		Map<String, Object> context = new HashMap<>();
		context.put("currentNode", initial);
		context.put("newNodeValue", "value 4 new node");
		AddNextNodeCommand addNodeCommand = new AddNextNodeCommand();
		addNodeCommand.context(context );
		GetCommand getComnmand = new GetCommand();
		Command nextCommand = new NextNodeCommand();
		Command previousCommand = new PreviousNodeCommand();
		getComnmand.context(context );
		nextCommand.context(context );
		previousCommand.context(context );
		addNodeCommand.execute();
		getComnmand.execute();
		System.out.println(getComnmand.value());
		context.put("newNodeValue", "value 4444 new node");
		addNodeCommand.execute();
		getComnmand.execute();
		System.out.println(getComnmand.value());
		previousCommand.execute();
		getComnmand.execute();
		System.out.println(getComnmand.value());
		previousCommand.execute();
		getComnmand.execute();
		System.out.println(getComnmand.value());
		nextCommand.execute();
		getComnmand.execute();
		System.out.println(getComnmand.value());
		
	}

	private static void decrementBy(int initialValue, int count) {
		Node initial = new Node();
		initial.value("INITIAL");
		Chain fullChain = new Chain();
		fullChain.add(initial);
		Node nodeA = new Node();
		nodeA.value(Integer.toString(initialValue));
		fullChain.add(nodeA);
		
		Map<String, Object> context = new HashMap<>();
		context.put("currentNode", fullChain.first());
		Command waitCommand = new WaitCommand();
		Command nextCommand = new NextNodeCommand();
		Command previousCommand = new PreviousNodeCommand();
		DecrementValueCommand incrementCommand = new DecrementValueCommand();
		GetCommand getComnmand = new GetCommand();
		nextCommand.context(context );
		getComnmand.context(context);
		previousCommand.context(context);
		incrementCommand.context(context);
		
		nextCommand.execute();
		getComnmand.execute();
	
		
		// increment by 1
		
		for (int i = 0; i < count; i++) {
			incrementCommand.execute();
			String nextValue = incrementCommand.value();
			Node nodeincrement = new Node();
			nodeincrement.value(nextValue);
			fullChain.add(nodeincrement);
			nextCommand.execute();
			getComnmand.execute();
			System.out.println("initial: " +getComnmand.value());
			
			fullChain.show();
			
		}
		
		
	}

	private static void incrementBy(int initialValue, int count) {
		Node initial = new Node();
		initial.value("INITIAL");
		Chain fullChain = new Chain();
		fullChain.add(initial);
		Node nodeA = new Node();
		nodeA.value(Integer.toString(initialValue));
		fullChain.add(nodeA);
		
		Map<String, Object> context = new HashMap<>();
		context.put("currentNode", fullChain.first());
		Command waitCommand = new WaitCommand();
		Command nextCommand = new NextNodeCommand();
		Command previousCommand = new PreviousNodeCommand();
		IncrementValueCommand incrementCommand = new IncrementValueCommand();
		GetCommand getComnmand = new GetCommand();
		nextCommand.context(context );
		getComnmand.context(context);
		previousCommand.context(context);
		incrementCommand.context(context);
		
		nextCommand.execute();
		getComnmand.execute();
	
		
		// increment by count
		
		for (int i = 0; i < count; i++) {
			incrementCommand.execute();
			String nextValue = incrementCommand.value();
			Node nodeincrement = new Node();
			nodeincrement.value(nextValue);
			fullChain.add(nodeincrement);
			nextCommand.execute();
			getComnmand.execute();
			System.out.println("getComnmand.execute(): " +getComnmand.value());
			
			//fullChain.show();
			
		}
		
		
	}

	public static void diamondKata(int passi) {
		Map<Integer, String> dictionary = new HashMap<>();
		dictionary.put(0,"A");
		dictionary.put(1,"B");
		dictionary.put(2,"C");
		dictionary.put(3,"D");
		String achar = dictionary.get(passi);
		System.out.println("INZIO passiDaFare: " + passi + " per carattere " + achar);
		Node initial = new Node();
		Chain fullChain = new Chain();
		fullChain.add(initial);
		Node nodeA = new Node();
		nodeA.value("A");
		Node nodeB = new Node();
		nodeB.value("B");
		Node nodeC = new Node();
		nodeC.value("C");
		Node nodeD = new Node();
		nodeD.value("D");
		fullChain.add(nodeA);
		fullChain.add(nodeB);
		fullChain.add(nodeC);
		fullChain.add(nodeD);
		

		Map<String, Object> context = new HashMap<>();
		context.put("currentNode", fullChain.first());
		
		Command waitCommand = new WaitCommand();
		Command nextCommand = new NextNodeCommand();
		Command previousCommand = new PreviousNodeCommand();
		GetCommand getComnmand = new GetCommand();
		
		nextCommand.context(context );
		getComnmand.context(context);
		previousCommand.context(context);
		
		
		for (int i = 0; i <= passi; i++) {
			nextCommand.execute();
			getComnmand.execute();
			System.out.println("next: " +getComnmand.value());
			waitCommand.execute();
		}
		for (int i = 0; i < passi; i++) {
			previousCommand.execute();
			getComnmand.execute();
			System.out.println("prev: " +getComnmand.value());
			waitCommand.execute();
		}
		for (int i = 0; i < passi; i++) {
			nextCommand.execute();
			getComnmand.execute();
			System.out.println("next: " +getComnmand.value());
			waitCommand.execute();
		}
		for (int i = 0; i < passi; i++) {
			previousCommand.execute();
			getComnmand.execute();
			System.out.println("prev: " +getComnmand.value());
			waitCommand.execute();
		}
		System.out.println("FINE passiDaFare: " + passi);
	}

	

	

	public static void secondi(int j) {
		
		
		Node initial = new Node();
		initial.value("INITIAL");
		Map<String, Object> context = new HashMap<>();
		context.put("currentNode", initial);
		
		for (int i = 1; i <= j; i++) {
			context.put("newNodeValue", Integer.toString(i));
			AddNextNodeCommand addNodeCommand = new AddNextNodeCommand();
			addNodeCommand.context(context );
			addNodeCommand.execute();
		}
		
		
		Command waitCommand = new WaitCommand();
		Command nextCommand = new NextNodeCommand();
		Command previousCommand = new PreviousNodeCommand();
		GetCommand getComnmand = new GetCommand();
		
		nextCommand.context(context );
		getComnmand.context(context);
		previousCommand.context(context);
		waitCommand.context(context);
		
		
		Command avanti = new CompositeCommand();
		avanti.add(nextCommand);
		avanti.add(getComnmand);
		avanti.add(waitCommand);
		
		Command indietro = new CompositeCommand();
		indietro.add(previousCommand);
		indietro.add(getComnmand);
		
		
		
		Invoker invoker = new Invoker();
		AccumulateGetAsNodeVisitor accumulate =  new AccumulateGetAsNodeVisitor();
		invoker.visitor(accumulate);
		Chain chain = new Chain();
		accumulate.on(chain);
		
		// SENZA INVOKER
		
		
		
		for (int i = 1; i <= j; i++) {
			System.out.println("<<< prev <<<");
			previousCommand.execute();
		}
		
		for (int i = 1; i <= j; i++) {
				nextCommand.execute();
				getComnmand.execute();
				System.out.println(getComnmand.value());
				waitCommand.execute();
			}
		
			
	}
	

}
