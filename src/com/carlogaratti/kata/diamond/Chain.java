package com.carlogaratti.kata.diamond;



import java.util.ArrayList;
import java.util.List;

public class Chain {
	List<Node> nodes = new ArrayList();
	private int _sideForGrid;
	
	public Chain() {
		
	}
	
	public void add(Node aNode) {
		int lastElementPosition = nodes.size()-1;
		Node previous = nodes.get(lastElementPosition);
		previous.next(aNode);
		aNode.previous(previous);
		aNode.same(aNode);
		nodes .add(aNode);
		
	}
	
	public void add(String aValue) {
		Node newNode = new Node();
		newNode.value(aValue);
		newNode.same(newNode);
		if(nodes.size() == 0) {
			nodes .add(newNode);
			return;
		}
		int lastElementPosition = nodes.size()-1;
		Node previous = nodes.get(lastElementPosition);
		previous.next(newNode);
		newNode.previous(previous);
		nodes .add(newNode);


	}

	public void show() {
		System.out.println("Start Show");
		for (Node each : nodes) {
			System.out.println(" ( (node value) = " + each.value() + ") - > " +  "( (node.hasNext()) = " + each.hasNext() + ")  " +   "( (node.next()) = " + each.next() + ")  ");
		}
		System.out.println("End Show");
		
	}

	public Node nodes() {
		return nodes.get(0);
		
	}
	
	public Node first() {
		if (nodes.size() == 0 ) return new Node();
		return nodes.get(0);
	}

	
	public int lenght() {
		return nodes.size() ;
	}

	public int links() {
		int result = lenght()-1;
		return result;
	}

	public void reset() {
		nodes.removeAll(nodes);
		Node initial = new Node();
		initial.value("start");
		nodes.add(initial);
	}

	public int distance() {
		return lenght() - 2;
	}

	public void sideForGrid(int aSideForGrid) {
		_sideForGrid = aSideForGrid;
		
	}
	public int sideForGrid() {
		return _sideForGrid;
		
	}

	public void build() {
		Node last = nodes.get(nodes.size()-1);
		Node endNode = new Node();
		endNode.value("END NODE");
		endNode.previous(last);
		last.next(endNode);
	}

	public boolean hasNodes() {
		// TODO Auto-generated method stub
		return false;
	}

	

}
