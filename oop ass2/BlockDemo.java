/**
 * A simple test class to demonstrate and validate the Block class.
 * It checks if the constructor, plot layout, and booking/cancellation
 * methods are all working together.
 */
public class BlockDemo {

    public static void main(String[] args) {
        
        System.out.println("--- 1. Creating 'Block A' ---");
        // This line runs your entire complex constructor.
        // If this finishes, your constructor is successful!
        Block blockA = new Block("A");
        System.out.println("Block A created successfully.");
        System.out.println("----------------------------------------------\n");

        
        // --- 2. Print Initial State ---
        System.out.println("--- 2. Printing Initial Layout for Block A ---");
        // This will call the new toString() method you added.
        // Check if the layout [A] [A] [A]... looks correct.
        System.out.println(blockA);

        
        // --- 3. Test Booking Workflow ---
        String plotToTest = "3-007"; // A 1-Kanal plot on Street 3
        
        System.out.println("--- 3. Testing Booking Workflow on " + plotToTest + " ---");
        
        // First booking (should succeed)
        System.out.println("\nAttempting to BOOK " + plotToTest + "...");
        // This uses the 'bookPlot' method (or 'book' if you named it that)
        blockA.book(plotToTest); 

        // Attempt to re-book (should fail)
        System.out.println("\nAttempting to RE-BOOK " + plotToTest + " (should fail)...");
        // This should print the "Already Booked" error from your Plot class
        blockA.book(plotToTest); 
        System.out.println("----------------------------------------------\n");


        // --- 4. Print Layout After Booking ---
        System.out.println("--- 4. Printing Layout After Booking ---");
        // Look at Street 3: Plot 7. It should now be [X].
        System.out.println(blockA);


        // --- 5. Test Cancellation ---
        System.out.println("--- 5. Testing Cancellation on " + plotToTest + " ---");
        blockA.cancel(plotToTest); // Uses 'cancelPlot' (or 'cancel')
        System.out.println("----------------------------------------------\n");

        
        // --- 6. Print Final Layout ---
        System.out.println("--- 6. Printing Final Layout After Cancellation ---");
        // Look at Street 3: Plot 7. It should be [A] again.
        System.out.println(blockA);
        
        System.out.println("--- BlockDemo Complete ---");
	blockA.displaylayout();
    }
}