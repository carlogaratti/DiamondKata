package com.carlogaratti.kata.diamond;

public interface Subject {
	//void add(Observer anObserver);
	void update();
	void add(ObserverSubject observerOfcontext);
}
