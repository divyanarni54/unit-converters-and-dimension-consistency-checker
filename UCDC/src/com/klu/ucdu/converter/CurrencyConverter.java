package com.klu.ucdu.converter;

import java.util.HashMap;

public class CurrencyConverter implements Convertible {

    private HashMap<String, Double> map = new HashMap<>();

    public CurrencyConverter() {

        map.put("USD", 1.0);
        map.put("INR", 83.0);
        map.put("EUR", 0.92);
        map.put("JPY", 150.0);
    }

    @Override
    public double convert(double value, String from, String to) {

        if (!map.containsKey(from) || !map.containsKey(to))
            return -1;

        double usd = value / map.get(from);
        return usd * map.get(to);
    }
}