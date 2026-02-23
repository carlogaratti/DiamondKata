package com.carlogaratti.kata.diamond.spike;

import com.carlogaratti.kata.diamond.spike.Originator.MementoAsInnerClass;

public class SpikeNestedClass {
	public static void main(String[] args) {
		Originator outer = new Originator();
		CareTaker careTaker = new CareTaker();
		careTaker.forAn(outer);
		
		outer.setValue("A");
		careTaker.save();
		outer.print();
		
		outer.setValue("B");
		careTaker.save();
		outer.print();
		
		outer.setValue("C");
		careTaker.save();
		outer.print();
		
		careTaker.restore();
		outer.print();
		
		careTaker.restore();
		outer.print();
		
		careTaker.restore();
		outer.print();
		
	}
}
