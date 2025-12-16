
public class Demo {

    public static void main(String[] args) {
        
        System.out.println("--- 1. Initializing City: Lahore ---");
        // Create the top-level city object
        CityHousing lahore = new CityHousing("Lahore");

        // --- 2. Create and add Housing Societies ---
        
        // Create Society 1: LDA Avenue 1
        HousingSociety ldaAvenue = new HousingSociety("LDA Avenue 1");
        
        // Create blocks for LDA Avenue 1
        // (The Block constructor automatically builds all 5 streets and amenities)
        Block blockA = new Block("A");
        Block blockB = new Block("B");
        
        // Add blocks to the society
        ldaAvenue.addblock(blockA);
        ldaAvenue.addblock(blockB);

        // Create Society 2: Bahria Town
        HousingSociety bahria = new HousingSociety("Bahria Town");
        bahria.addblock(new Block("A")); // Bahria can also have a "Block A"

        // Add the societies to the city
        lahore.addsociety(ldaAvenue);
        lahore.addsociety(bahria);

        System.out.println("City, societies, and blocks created successfully.");
        System.out.println("============================================\n");
        

        // --- 3. Print Initial State of the Entire City ---
        System.out.println("--- 3. Initial State of Lahore ---");
        // This will call CityHousing.toString(), which calls
        // HousingSociety.toString(), which calls Block.toString().
        System.out.println(lahore);


        // --- 4. Test Booking Relay ---
        System.out.println("--- 4. Simulating Bookings ---");
        
        // Book a plot in LDA Avenue, Block A
        String plot1 = "3-007"; // 1-Kanal Plot
        System.out.println("Attempting to book: 'LDA Avenue 1', 'Block A', '" + plot1 + "'");
        lahore.book("LDA Avenue 1", "Block A", plot1);

        // Book a corner plot in LDA Avenue, Block B
        String plot2 = "2-004"; // 10-Marla Corner Plot
        System.out.println("Attempting to book: 'LDA Avenue 1', 'Block B', '" + plot2 + "'");
        lahore.book("LDA Avenue 1", "Block B", plot2);

        // Try to book a plot that doesn't exist
        System.out.println("Attempting to book: 'Bahria Town', 'Block A', '9-999'");
        lahore.book("Bahria Town", "Block A", "9-999");
        System.out.println("\n");


        // --- 5. Print State After Bookings ---
        System.out.println("--- 5. State After Bookings ---");
        // Check the layouts for Block A (Street 3) and Block B (Street 2)
        System.out.println(lahore);


        // --- 6. Test Discovery (Search) Method ---
        System.out.println("--- 6. Running Discovery Helper ---");
        System.out.println("Searching for first available 1-Kanal Corner Plot...");
        
        // This will call your 4-loop search method
        String result = lahore.getfirstavailablecornerkanalplot();
        System.out.println("RESULT: " + result);
        System.out.println("\n");


        // --- 7. Test Cancellation Relay ---
        System.out.println("--- 7. Simulating Cancellation ---");
        System.out.println("Attempting to cancel: 'LDA Avenue 1', 'Block A', '" + plot1 + "'");
        lahore.cancel("LDA Avenue 1", "Block A", plot1);
        System.out.println("\n");


        // --- 8. Print Final State ---
        System.out.println("--- 8. Final State of Lahore ---");
        // Plot 3-007 in Block A should be [A] again.
        // Plot 2-004 in Block B should still be [X].
        System.out.println(lahore);

        
        System.out.println("--- Simulation Complete ---");
    }
}