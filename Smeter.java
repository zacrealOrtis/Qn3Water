
package isaacwandyakaortis.qn3water;

public class Smeter {
    
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    // Constructor to setup the device with its identifier and opening balance
    public Smeter(String meterId, double openingCreditBalance) {
        this.meterId = meterId;
        this.creditBalance = openingCreditBalance;
        // The valve automatically initializes to open if there is pre-existing credit
        this.valveOpen = openingCreditBalance > 0;
    }

    // Process a mobile money payment to add credit and clear any lockout status
    public double loadToken(double amount) {
        if (amount > 0) {
            this.creditBalance += amount;
            this.valveOpen = true; 
        }
        return this.creditBalance;
    }

    // Handles active water flow events at the statutory billing rate of UGX 50 per litre
    public boolean recordConsumption(double litres) {
        // Blocks usage immediately if the valve is already closed or credit is gone
        if (!valveOpen || creditBalance <= 0) {
            return false;
        }

        double totalCost = litres * 50.0;
        this.creditBalance -= totalCost;

        // Auto-cutoff valve trigger when credit reserves exhaust completely
        if (this.creditBalance <= 0) {
            this.creditBalance = 0.0;
            this.valveOpen = false;
        }
        
        return true; 
    }

    // Standard getters for safe state checking
    public String getMeterId() {
        return meterId;
    }

    public double getCreditBalance() {
        return creditBalance;
    }

    public boolean isValveOpen() {
        return valveOpen;
    }
}
    
