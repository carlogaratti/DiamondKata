package com.carlogaratti.kata.diamond;

public class WaitCommand extends Command {

	@Override
	public void execute() {
		try {
			Thread.sleep(200);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	protected void add(Command nextCommand) {
		// TODO Auto-generated method stub

	}

	

	@Override
	protected void add(ObserverSubject anObserver) {
		// TODO Auto-generated method stub
		
	}

}
