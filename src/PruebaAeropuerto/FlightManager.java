
package PruebaAeropuerto;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FlightManager {
    private List<Flight> flights;

    public FlightManager(List<Flight> flights) {
        this.flights = flights;
    }
        
	

 // TODO: implementar los métodos siguientes
    
    
    
    List<Flight> findByDestination(String destination){
    	return flights.stream()
    		.filter(f -> f.getDestination().equals(destination))
    		.collect(Collectors.toList());
    }
    
    
    
    
    Flight cheapestFlight(String origin, String destination) {
    	return flights.stream()
    			.filter(d -> d.getDestination().equals(destination) && d.getOrigin().equals(origin))
    			.min(Comparator.comparingDouble(p -> p.getPrice()))
    			.orElse(null);
    }
    
    
    
    
    boolean bookSeat(String flightNumber) {
    	Flight fligth = flights.stream()
    			.filter(n -> n.getFlightNumber().equals(flightNumber))
    			.findFirst()
    			.orElse(null);
    	
    	if(fligth != null && (fligth.getAvailableSeats() > 0)) {
    		
    		fligth.setAvailableSeats(fligth.getAvailableSeats() -1);
    		return true;

    		
    	}else return false;
    }
    
    
    
    
    double averagePrice(String destination) {
    	return flights.stream()
    			.filter(d -> d.getDestination().equals(destination))
    			.mapToDouble(m -> m.getPrice())
    			.average()
    			.orElse(0.0);
    		
    }
    
    
    
    
    
}
