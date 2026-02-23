package com.carlogaratti.kata.diamond.spike;

import java.util.Stack;

import com.carlogaratti.kata.diamond.spike.Originator.MementoAsInnerClass;

public class CareTaker {

	private Originator _originator;
	private Stack<MementoAsInnerClass> _stack = new Stack<>();

	public void forAn(Originator anOriginator) {
		_originator = anOriginator;
		
	}

	public void save() {
		MementoAsInnerClass  memento = _originator.createSnapshot();
		_stack.push(memento);
		
	}

	public void restore() {
		MementoAsInnerClass memento = _stack.pop();
		_originator.restoreWith(memento);
		
	}

}
