package com.carlogaratti.kata.diamond;

import java.util.Set;

import com.carlogaratti.dna.core.Bag;

public class DoNothingObserver extends ObserverSubject {

	public DoNothingObserver(String string) {
		super();
	}

	@Override
	public void update(Bag bag) {

	}

	@Override
	public void update(GetCommand getCommand) {
		// TODO Auto-generated method stub

	}

	@Override
	protected String value() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Set<Integer> keys() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected void update(NextNodeCommand nextNodeCommand) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void update(PreviousNodeCommand previousNodeCommand) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void update(LowerCommand lowerCommand) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void update(LastCharFormatter lastCharFormatter) {
		// TODO Auto-generated method stub
		
	}

	
	

}
