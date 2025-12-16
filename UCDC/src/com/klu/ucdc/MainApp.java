package com.klu.ucdc;

import java.util.Scanner;


import com.klu.ucdu.converter.*;
import com.klu.ucdc.interpeter.DimensionInterpreter;
import com.klu.ucdc.io.HistoryWriter;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DimensionInterpreter checker = new DimensionInterpreter();

        System.out.println("Welcome to Unit & Currency Converter");

        while (true) {

            System.out.println("\nChoose Converter Type:");
            System.out.println("1. Length");
            System.out.println("2. Mass");
            System.out.println("3. Volume");
            System.out.println("4. Currency");
            System.out.println("5. Dimension Check");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 6) {
                System.out.println("Thank you! Goodbye 👋");
                break;
            }

            if (choice == 5) {
                System.out.print("Enter expression (ex: m*cm): ");
                String expr = sc.next();
                String res = checker.interpret(expr);
                System.out.println("Result: " + res);
                HistoryWriter.save("Check: " + expr + " → " + res);
                continue;
            }

            System.out.print("Enter value: ");
            double value = sc.nextDouble();

            
            showSuggestions(choice);

            double result = -1;
            String from = "";
            String to = "";

            switch (choice) {

                
                case 1:
                    System.out.println("\nLength Conversions:");
                    System.out.println("1.m→cm  2.m→km  3.m→mm  4.cm→m");
                    System.out.println("5.km→m  6.mm→m  7.cm→mm 8.mm→cm");
                    System.out.println("9.km→cm 10.cm→km 11.km→mm 12.mm→km");
                    System.out.print("Option: ");

                    int l = sc.nextInt();

                    switch (l) {
                        case 1: from="m"; to="cm"; break;
                        case 2: from="m"; to="km"; break;
                        case 3: from="m"; to="mm"; break;
                        case 4: from="cm"; to="m"; break;
                        case 5: from="km"; to="m"; break;
                        case 6: from="mm"; to="m"; break;
                        case 7: from="cm"; to="mm"; break;
                        case 8: from="mm"; to="cm"; break;
                        case 9: from="km"; to="cm"; break;
                        case 10: from="cm"; to="km"; break;
                        case 11: from="km"; to="mm"; break;
                        case 12: from="mm"; to="km"; break;
                        default:
                            System.out.println("Invalid option");
                            continue;
                    }

                    result = new LengthConverter().convert(value, from, to);
                    break;

               
                case 2:
                    System.out.println("\nMass Conversions:");
                    System.out.println("1.kg→g 2.kg→mg 3.kg→ton 4.g→kg");
                    System.out.println("5.mg→kg 6.ton→kg 7.g→mg 8.mg→g");
                    System.out.println("9.ton→g 10.g→ton 11.ton→mg 12.mg→ton");
                    System.out.print("Option: ");

                    int m = sc.nextInt();

                    switch (m) {
                        case 1: from="kg"; to="g"; break;
                        case 2: from="kg"; to="mg"; break;
                        case 3: from="kg"; to="ton"; break;
                        case 4: from="g"; to="kg"; break;
                        case 5: from="mg"; to="kg"; break;
                        case 6: from="ton"; to="kg"; break;
                        case 7: from="g"; to="mg"; break;
                        case 8: from="mg"; to="g"; break;
                        case 9: from="ton"; to="g"; break;
                        case 10: from="g"; to="ton"; break;
                        case 11: from="ton"; to="mg"; break;
                        case 12: from="mg"; to="ton"; break;
                        default:
                            System.out.println("Invalid option");
                            continue;
                    }

                    result = new MassConverter().convert(value, from, to);
                    break;

                
                case 3:
                    System.out.println("\nVolume Conversions:");
                    System.out.println("\nVolume Conversions:");
                	System.out.println("1. L → mL   2. mL → L   3. L → kL");
                	System.out.println("4. kL → L   5. mL → kL  6. kL → mL");
                	System.out.println("7. L → dL   8. dL → L");
                	System.out.println("9. dL → mL  10. mL → dL");
                	System.out.println("11. kL → dL 12. dL → kL");
                	System.out.print("Option: ");
                    int v = sc.nextInt();

                    switch (v) {
                    case 1: from="L"; to="mL"; break;
                    case 2: from="L"; to="kL"; break;
                    case 3: from="mL"; to="L"; break;
                    case 4: from="kL"; to="L"; break;
                    case 5: from="mL"; to="kL"; break;
                    case 6: from="kL"; to="mL"; break;
                    case 7: from = "L"; to = "dL"; break;
                    case 8: from = "dL"; to = "L";  break;
                    case 9: from = "dL"; to = "mL"; break;
                    case 10:from = "mL"; to = "dL"; break;
                    case 11:from = "kL"; to = "dL"; break;
                    case 12:from = "dL"; to = "kL"; break;
                        default:
                            System.out.println("Invalid option");
                            continue;
                    }

                    result = new VolumeConverter().convert(value, from, to);
                    break;

                
                case 4:
                    System.out.println("\nCurrency Conversions:");
                    System.out.println("1.USD→INR 2.INR→USD 3.USD→EUR 4.EUR→USD");
                    System.out.println("5.USD→JPY 6.JPY→USD 7.EUR→INR 8.INR→EUR");
                    System.out.println("9.EUR→JPY 10.JPY→EUR 11.INR→JPY 12.JPY→INR");
                    System.out.print("Option: ");

                    int c = sc.nextInt();

                    switch (c) {
                        case 1: from="USD"; to="INR"; break;
                        case 2: from="INR"; to="USD"; break;
                        case 3: from="USD"; to="EUR"; break;
                        case 4: from="EUR"; to="USD"; break;
                        case 5: from="USD"; to="JPY"; break;
                        case 6: from="JPY"; to="USD"; break;
                        case 7: from="EUR"; to="INR"; break;
                        case 8: from="INR"; to="EUR"; break;
                        case 9: from="EUR"; to="JPY"; break;
                        case 10: from="JPY"; to="EUR"; break;
                        case 11: from="INR"; to="JPY"; break;
                        case 12: from="JPY"; to="INR"; break;
                        default:
                            System.out.println("Invalid option");
                            continue;
                    }

                    result = new CurrencyConverter().convert(value, from, to);
                    break;

                default:
                    System.out.println("Invalid choice");
                    continue;
            }

            
            if (result != -1) {
                System.out.println("Result: " + result + " " + to);
                HistoryWriter.save(value + " " + from + " → " + result + " " + to);
            } else {
                System.out.println("Conversion failed");
            }
        }

        sc.close();
    }

   
    private static void showSuggestions(int choice) {

        System.out.println("\nSuggestions:");

        switch (choice) {

            case 1: 
                System.out.println("- Use mm or cm for small measurements.");
                System.out.println("- Use m for daily measurements.");
                System.out.println("- Use km for long distances like roads or travel.");
                break;

            case 2: 
                System.out.println(" Use mg or g for medicines and chemicals");
                System.out.println(" Use kg for body weight and groceries.");
                System.out.println(" Use ton for industrial or heavy materials.");
                break;

            case 3: 
                System.out.println(" Use mL for medicine and lab liquids.");
                System.out.println(" Use L for household liquids.");
                System.out.println(" Use kL for water tanks and industrial storage.");
                System.out.println(" Use dL for food, nutrition labels, and clinical measurements.");
                break;

            case 4:
                System.out.println("USD is the strongest and most stable.");
                System.out.println("EUR is best for Europe-related transactions.");
                System.out.println("JPY is often used for safe-haven investments.");
                System.out.println("INR is best for local Indian transactions.");
                break;
        }
    }
}
