package com.carlogaratti.kata.diamond;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StarterChainUntil  {
	public static void main(String[] args) {
		//FARLO DINAMICO SCORRENDO LA CATENA!!!!
				List<String> chars = new ArrayList<>();
				chars.add("A");chars.add("B");chars.add("C");chars.add("D");chars.add("E");chars.add("F");chars.add("G");
				Chain contentChain = new Chain();
				for (String each : chars) {contentChain.add(each);}
				contentChain.build();
				//END FARLO DINAMICO SCORRENDO LA CATENA!!!!
				Node first = contentChain.first();
				
				Map<String, Object> context = new HashMap<>();
				Observer observer = new Observer("getObserver");
				CommandBuilder commandBuilder = new CommandBuilder();
				commandBuilder.context(context);
				commandBuilder.add("nextCommand");
				commandBuilder.add("previousCommand");
				commandBuilder.add("doNotmoveCommand");
				commandBuilder.add("getCommand").observedBy(observer);
				commandBuilder.add("getCommandNoNotify");
				commandBuilder.addMultiCommand("nextCommand|getCommand");
				commandBuilder.addMultiCommand("doNotmoveCommand|getCommand");
				commandBuilder.addMultiCommand("doNotmoveCommand|getCommandNoNotify");
				commandBuilder.addMultiCommand("previousCommand|getCommand");
				Map<String, Command> commandMap = commandBuilder.build();
				
				//SETUP
				context.put("currentNode",first);
				OnlyForwardTripWihStopStrategyUntil rts = new OnlyForwardTripWihStopStrategyUntil(commandMap);
				rts.until("C");
				//RUN
			//	rts.addStop();
				ChainTripBuilder trip = new ChainTripBuilder(contentChain, rts);
				trip.run();
				
				observer.state();
	}
}
