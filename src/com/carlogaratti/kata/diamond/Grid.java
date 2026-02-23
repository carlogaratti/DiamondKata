package com.carlogaratti.kata.diamond;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grid {

	private List<Map<String, String>> _contentMoves;
	private String[][] _matrix;
	private Map<String, String> _conversion = new HashMap<String, String>();
	private int _row;
	private int _col;
	
	

	public void moves(List<Map<String, String>> aContentMoves) {
		_contentMoves = aContentMoves;
		String firstElem =  _contentMoves.get(0).entrySet().iterator().next().getValue();
		_conversion.put(firstElem, firstElem);
		_conversion.put("P1RM1C", "1,-1");
		_conversion.put("P1RP1C", "1,1");
		_conversion.put("M1RP1C", "-1,1");
		_conversion.put("M1RM1C", "-1,-1");
		_conversion.put("SRP1C", "0,1");
		_conversion.put("SRM1C", "0,-1");
		_conversion.put("P1RSC", "1,0");
		_conversion.put("M1RSC", "-1,0");
		
	}



	public void show() {
		for (int i = 0; i < _matrix.length; i++) {
		    for (int j = 0; j < _matrix[i].length; j++) {
		    	if (_matrix[i][j] == null ) _matrix[i][j] = " ";
		        System.out.print(_matrix[i][j] + " ");
		    }
		    if (_row >= 1)   System.out.println();
		}
	}



	public void elaborate() {
		_matrix = new String[_row][_col];
		int i=0 ,j = 0;
		for (Map<String, String> each : _contentMoves) {
			String content = each.entrySet().iterator().next().getKey();
			String value = each.entrySet().iterator().next().getValue();
			String valueConverted = _conversion.get(value);
			String x = valueConverted.split(",")[0];
			String y = valueConverted.split(",")[1];
			i = i + Integer.parseInt(x);
			j = j + Integer.parseInt(y);
			_matrix[i][j] = content;
		}
		
	}



	public void howManyRow(int rowLength) {
		_row = rowLength;
		
	}



	public void howManyColumn(int colLenght) {
		_col = colLenght;
		
	}



	

}
