package com.klu.ucdu.converter;



	import java.util.HashMap;

	public class LengthConverter implements Convertible {

	    private HashMap<String, Double> map = new HashMap<>();

	    public LengthConverter() {
	        map.put("m", 1.0);
	        map.put("cm", 0.01);
	        map.put("km", 1000.0);
	        map.put("mm", 0.001);
	    }

	    @Override
	    public double convert(double value, String from, String to) {

	        if (!map.containsKey(from) || !map.containsKey(to))
	            return -1;

	        double base = value * map.get(from); 
	        return base / map.get(to);           
	    }
	}

