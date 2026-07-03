

package isaacwandyakaortis.qn3water;

public class Qn3Water {
    
    public static void main(String[] args) {
        System.out.println("=== ORTIS SMART METER SIMULATION ===");
        
        // 1. Initialize a new meter for a customer in Kalangala with zero credit
        System.out.println("\n[System] Initializing meter ORT-KLA-049 with UGX 0.0 balance...");
        Smeter customerMeter = new Smeter("ORT-KLA-049", 0.0);
        
        // Display initial status (Valve should be closed due to 0 balance)
        printMeterStatus(customerMeter);

        // 2. Try to consume water before loading credit
        System.out.println("\n[Action] Customer tries to open tap to fetch 5 litres of water...");
        boolean success = customerMeter.recordConsumption(5.0);
        System.out.println("-> Result: " + (success ? "Water dispensed." : "Flow blocked! Insufficient credit."));

        // 3. Load a mobile money token to open the valve
        System.out.println("\n[Action] Customer buys credit via Mobile Money. Loading UGX 300 token...");
        double newBalance = customerMeter.loadToken(300.0);
        System.out.println("-> Result: Token successfully loaded. New balance: UGX " + newBalance);
        
        // Display status (Valve should now be open automatically)
        printMeterStatus(customerMeter);

        // 4. Record a consumption event within the credit limit
        // 4 litres at UGX 50 per litre = UGX 200
        System.out.println("\n[Action] Customer fetches 4 litres of water (Cost: 4L * UGX 50 = UGX 200)...");
        success = customerMeter.recordConsumption(4.0);
        System.out.println("-> Result: " + (success ? "Water dispensed successfully." : "Flow blocked!"));
        System.out.println("-> Updated Balance: UGX " + customerMeter.getCreditBalance());

        // 5. Record a consumption event that runs past the remaining balance
        // Remaining balance is UGX 100. Requesting 3 litres requires UGX 150.
        System.out.println("\n[Action] Customer attempts to fetch 3 more litres (Requires UGX 150)...");
        success = customerMeter.recordConsumption(3.0);
        System.out.println("-> Result: " + (success ? "Water dispensed (Auto-cutoff triggered)." : "Flow blocked!"));
        
        // Final status verification (Balance should be 0 and valve should trip closed)
        printMeterStatus(customerMeter);
        
        System.out.println("\n=== SIMULATION COMPLETE ===");
    }

    /**
     * Helper method to print the encapsulated state of the smart meter.
     */
    private static void printMeterStatus(Smeter meter) {
        System.out.println("----------------------------------------");
        System.out.println(" Meter ID      : " + meter.getMeterId());
        System.out.println(" Credit Balance: UGX " + meter.getCreditBalance());
        System.out.println(" Valve State   : " + (meter.isValveOpen() ? "OPEN (Flow Allowed)" : "CLOSED (Cut-off Active)"));
        System.out.println("----------------------------------------");
    }
}
