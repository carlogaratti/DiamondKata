package com.carlogaratti.kata.diamond;

public class Node {

	private String _value;
	private Node _nextNode;
	private Node _previousNode;
	private Node _sameNode;

	public void value(String value) {
		_value = value;
		
	}

	public void next(Node nextNode) {
		_nextNode = nextNode;
	}
	
	public Node next() {
		return _nextNode ;
	}
	public boolean hasNext() {
		return _nextNode != null;
	}
	
	public void previous(Node previousNode) {
		_previousNode = previousNode;
	}
	
	public Node previous() {
		return _previousNode;
	}
	
	

	public String value() {
		return _value;
	}


	public void printforward(StringBuffer sb) {
		sb.append( "->" + value());
		 next().printforward(sb);
	}
	
	public void printBackward(StringBuffer sb) {
		sb.append( "->" + value()  );
		previous().printBackward(sb);
	}

	@Override
	public String toString() {
		return _value;
	}

	public void same(Node aNode) {
		_sameNode = aNode;
		
	}
	
	public Node same() {
		return _sameNode;
		
	}

	public boolean hasPrev() {
		return _previousNode !=null;
	}
	

}
