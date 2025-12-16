package com.klu.ucdu.converter;


	import java.util.HashMap;

	public class MassConverter implements Convertible {

	    private HashMap<String, Double> map = new HashMap<>();

	    public MassConverter() {
	        map.put("kg", 1.0);
	        map.put("g", 0.001);
	        map.put("mg", 0.000001);
	        map.put("ton", 1000.0);
	    }

	    @Override
	    public double convert(double value, String from, String to) {

	        if (!map.containsKey(from) || !map.containsKey(to))
	            return -1;

	        double base = value * map.get(from); 
	        return base / map.get(to);          
	    }
	}

