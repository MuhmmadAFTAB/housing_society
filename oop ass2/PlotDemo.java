/**
 * A simple test class to demonstrate and validate the
 * Plot and CornerPlot classes.
 *
 * Lab 5 (October 1, 2025)
 * Section A
 */
public class PlotDemo {

    public static void main(String[] args) {
        
        System.out.println("--- PlotDemo: Testing Plot and CornerPlot ---");

        // --- 1. Define common properties for a 1-Kanal Plot ---
        PlotType kanalType = PlotType.RES_1_KANAL; // 14,000,000
        PlotShape trapShape = PlotShape.TRAPEZOID;
        // Dimensions for TRAPEZOID: [front, back, depth]
        double[] kanalDims = {50.0, 60.0, 30.0}; // Area = ((50+60)/2) * 30 = 1650 su
        
        System.out.println("Base Price for 1-Kanal: " + kanalType.getPrice());
        System.out.println("----------------------------------------------");


        // --- 2. Create and print a regular plot ---
        Plot regularPlot = new Plot("3-007", kanalType, trapShape, kanalDims);
        
        System.out.println("REGULAR PLOT:");
        System.out.println(regularPlot);
        // We call getPrice() to be explicit
        System.out.println("Explicit price check: " + regularPlot.getprice());
        

        // --- 3. Create and print a corner plot ---
        Plot cornerPlot = new CornerPlot("3-008", kanalType, trapShape, kanalDims);
        
        System.out.println("\nCORNER PLOT (Expect +8% Price):");
        System.out.println(cornerPlot);
        // We call getPrice() to be explicit
        System.out.println("Explicit price check: " + cornerPlot.getprice());
        
        System.out.println("----------------------------------------------");


        // --- 4. Test Booking Workflow ---
        System.out.println("\n--- Testing Booking Workflow on Plot 3-007 ---");
        
        // First booking (should succeed)
        System.out.println("Attempting first booking...");
        regularPlot.book();
        System.out.println(regularPlot); // Should show [Booked]

        // Second booking (should fail)
        System.out.println("\nAttempting second booking (should fail)...");
        regularPlot.book(); // This should print an error message
        System.out.println(regularPlot); // Should still be [Booked]

        // Cancel booking
        System.out.println("\nAttempting to cancel booking...");
        regularPlot.cancel();
        System.out.println(regularPlot); // Should show [Available]
        
        System.out.println("--- PlotDemo Complete ---");
    }
}