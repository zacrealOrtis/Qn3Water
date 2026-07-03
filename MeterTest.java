
package isaacwandyakaortis.qn3water;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MeterTest {
    
public class SmartMeterTest {

    @Test
    public void testLoadTokenReopensClosedValve() {
        // Arrange: Start a fresh meter with a zero balance, defaulting the valve to shut
        Smeter meter = new Smeter("ORT-MTR-101", 0.0);
        assertFalse(meter.isValveOpen());

        // Act: Simulate loading a prepaid credit token balance
        meter.loadToken(5000.0);

        // Assert: Confirm the system clears the restriction and opens the water path
        assertTrue(meter.isValveOpen());
        assertEquals(5000.0, meter.getCreditBalance(), 0.01);
    }

    @Test
    public void testConsumptionBeyondCreditClosesValve() {
        // Arrange: Initialize a meter with exactly enough money for 2 litres (100 UGX)
        Smeter meter = new Smeter("ORT-MTR-102", 100.0);
        assertTrue(meter.isValveOpen());

        // Act: Request consumption of 3 litres, matching to 150 UGX cost
        boolean transactionStatus = meter.recordConsumption(3.0);

        // Assert: Check that water was successfully supplied until the money ran out
        assertTrue(transactionStatus);
        assertEquals(0.0, meter.getCreditBalance(), 0.01);
        // The valve must execute an automatic hardware lockdown immediately
        assertFalse(meter.isValveOpen());
    }
}
}
