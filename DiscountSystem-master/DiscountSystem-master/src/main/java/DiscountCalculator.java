public class DiscountCalculator {

    /**
     * Calculates discount based on requirements.
     * @param customerType "NEW", "REGULAR", "PREMIUM"
     * @param totalOrdersInLastYear 0 or greater
     * @param isSubscribedToNewsletter true or false
     * @return discount percentage (0 to 15)
     */
    public int calculateDiscount(String customerType, int totalOrdersInLastYear, boolean isSubscribedToNewsletter) {


        if ("NEW".equalsIgnoreCase(customerType) && totalOrdersInLastYear >= 10) {
            throw new IllegalArgumentException("Infeasible: NEW customer cannot have 10+ orders.");
        }

        int discount = 5;


        if (isSubscribedToNewsletter) {
            discount += 2;
        }


        switch (customerType.toUpperCase()) {
            case "NEW":

                break;
            case "REGULAR":
                discount += 3;
                break;
            case "PREMIUM":
                discount += 5;
                break;
        }


        if (totalOrdersInLastYear >= 10) {
            discount += 5;
        }


        if (discount > 15) {
            discount = 15;
        }

        return discount;
    }
}