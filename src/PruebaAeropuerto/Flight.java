
package PruebaAeropuerto;



public class Flight {
    private String flightNumber;
    private String origin;
    private String destination;
    private int availableSeats;
    private double price;

    public Flight(String flightNumber, String origin, String destination,
                  int availableSeats, double price) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        setAvailableSeats(availableSeats);
        this.price = price;
    }

    // Getters (solo lectura, no hay setters)
    public String getFlightNumber() { return flightNumber; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public int getAvailableSeats() { return availableSeats; }
    public double getPrice() { return price; }
    
    
    
    
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    
    
    //
    @Override
    public String toString() {
        return "\n" + flightNumber + " | " + origin + " -> " + destination + 
               " | Seats: " + availableSeats + " | Price: " + price;
    }
    
    

    
}