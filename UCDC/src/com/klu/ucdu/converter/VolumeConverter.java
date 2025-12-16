package com.klu.ucdu.converter;



	import java.util.HashMap;

	public class VolumeConverter implements Convertible {

	    private HashMap<String, Double> map = new HashMap<>();

	    public VolumeConverter() {
	        map.put("L", 1.0);
	        map.put("mL", 0.001);
	        map.put("kL", 1000.0);
	        map.put("dL",0.1);
	    }

	    @Override
	    public double convert(double value, String from, String to) {

	        if (!map.containsKey(from) || !map.containsKey(to))
	            return -1;

	        double base = value * map.get(from); 
	        return base / map.get(to);
	    }
	}


