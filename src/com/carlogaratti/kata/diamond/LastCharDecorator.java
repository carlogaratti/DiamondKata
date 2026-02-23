package com.carlogaratti.kata.diamond;

public class LastCharDecorator extends Command {

	private LowerCommand _component;
	private String _withLastChar;
	
	public LastCharDecorator(LowerCommand aComponent) {
		_component = aComponent;
	}
	
	public void execute() {
		context(_component.context());
		_component.execute();
		String value = _component.value();
		String result = value + "_";
		putOnContex(result);
	}
	
	
	public String value() {
		 return  _aContextAsObject.get("result").asString();
	}


	@Override
	protected void add(ObserverSubject anObserver) {
		// TODO Auto-generated method stub

	}

	@Override
	protected void add(Command aCommand) {
		// TODO Auto-generated method stub

	}

	

}
