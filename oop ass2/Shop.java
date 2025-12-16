
public class Shop {

   
    private String id; // Renamed from 'id'
    private boolean isAvailable;

   
    public Shop(String id) { // FIX: Constructor name must match the class 'Shop'
        this.id = id;
        this.isAvailable = true; // Set default availability
    }

  

    
    public double getprice() {
        
        return PlotType.COMM_SHOP.getPrice(); 
    }

    
    public boolean book() {
        if (this.isAvailable) {
            this.isAvailable = false;
            return true; // Success
        } else {
           
            System.out.println("ERROR: Shop " + this.id + " is already booked.");
            return false; 
        }
    }

    
    public void cancel() {
        this.isAvailable = true;
    }

    
    @Override
    public String toString() {
        
        String availabilityStr = this.isAvailable ? "Available" : "Booked";
        
        return String.format("Shop %s (Price: %.0f PKR) [%s]",
                this.id,
                this.getprice(),
                availabilityStr
        );
    }

    

    public String getid() {
        return id;
    }

    
    public boolean isAvailable() {
        return isAvailable;
    }
}