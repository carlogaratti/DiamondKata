package com.carlogaratti.kata.diamond.spike;

public class Originator  {
	private String _value = "aValue";
	

	public void print() {
		System.out.println(this.getClass().getSimpleName() + ".print() a value: " + _value);
		
	}
	
	public void setValue(String aValue) {
		_value = aValue;
		
	}
	
	public MementoAsInnerClass createSnapshot() {
		//MementoAsInnerClass mementoAsInner = new MementoAsInnerClass();
		//mementoAsInner.freeze();
		//return mementoAsInner;
		
		Memento memento = new Memento();
		memento.freeze();
		return memento;
		
	}
	
	public void restoreWith(MementoAsInnerClass memento) {
		String valueToRestore = memento.value();
		this.setValue(valueToRestore);
		
	}
	
	class MementoAsInnerClass {
		
		private String _snapshottedValue;

		private void newValue() {
           setValue("da InnerClass ho settato nuovo valore chiamando funzione privata di OuterClass");
        }
	
	    private String value() {
			return _snapshottedValue;
		}

		private void freeze() {
			_snapshottedValue = _value;
			
		}

		private void print() {
	       System.out.println(this.getClass().getSimpleName() + ".print() a value: " + _value );
	    }
	}



	
	
	
}
