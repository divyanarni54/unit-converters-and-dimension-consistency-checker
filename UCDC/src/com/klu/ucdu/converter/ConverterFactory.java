package com.klu.ucdu.converter;



	public class ConverterFactory {

	    public static Convertible getConverter(String type) {

	        if (type.equalsIgnoreCase("length"))
	            return new LengthConverter();

	        if (type.equalsIgnoreCase("mass"))
	            return new MassConverter();

	        if (type.equalsIgnoreCase("volume"))
	            return new VolumeConverter();

	        if (type.equalsIgnoreCase("currency"))
	            return new CurrencyConverter();

	        return null;
	    }
	}

