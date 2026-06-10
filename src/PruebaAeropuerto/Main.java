package PruebaAeropuerto;

import java.util.ArrayList;
import java.util.List;

public class Main {
    
    
    public static void main(String[] args) {
    	
    	
    	Flight f1 = new Flight("22" , "Paris", "Cancun", 5 , 350);
    	Flight f2 = new Flight("3" , "Barcelona", "Madrid", 24 , 56);
    	Flight f3 = new Flight("64" , "Barcelona", "China", 67 , 2640);
    	Flight f4 = new Flight("7" , "Bilbao", "Cancun", 16 , 420);
    	
    	
    	
    	
    	List<Flight> lista = new ArrayList<>();
    	lista.add(f1);
    	lista.add(f2);
    	lista.add(f3);
    	lista.add(f4);
    	
    	FlightManager manager = new FlightManager(lista);
    	
    	
    	
    	System.out.println(manager.findByDestination("Cancun"));   
    	System.out.println(manager.findByDestination("Madrid"));   
    	System.out.println(manager.bookSeat("6"));
    	System.out.println(manager.bookSeat("3"));
    	System.out.println(manager.averagePrice("Cancun"));
    	System.out.println(manager.averagePrice("Madrid"));
    	
    	
    }
    
}
