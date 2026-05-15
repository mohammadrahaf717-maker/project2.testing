import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountCalculatorTest {

    DiscountCalculator calculator = new DiscountCalculator();


    @Test
    void testNewCustomerLowOrdersSubscribed() {
        assertEquals(7, calculator.calculateDiscount("NEW", 5, true));
    }

    @Test
    void testNewCustomerLowOrdersNotSubscribed() {

        assertEquals(5, calculator.calculateDiscount("NEW", 4, false));
    }

    @Test
    void testRegularCustomerHighOrdersSubscribed() {

        assertEquals(15, calculator.calculateDiscount("REGULAR", 12, true));
    }

    @Test
    void testRegularCustomerLowOrdersNotSubscribed() {

        assertEquals(8, calculator.calculateDiscount("REGULAR", 9, false));
    }

    @Test
    void testPremiumCustomerHighOrdersNotSubscribed() {

        assertEquals(15, calculator.calculateDiscount("PREMIUM", 20, false));
    }

    @Test
    void testPremiumCustomerLowOrdersSubscribed() {

        assertEquals(12, calculator.calculateDiscount("PREMIUM", 1, true));
    }


    @Test
    void testInfeasibleNewCustomerHighOrders() {

        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateDiscount("NEW", 10, true);
        });
    }
}