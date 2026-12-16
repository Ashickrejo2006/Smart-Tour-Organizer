public class BudgetCalculator {

    public double calculateTotalCost(
            Destination destination,
            int travellers,
            int days,
            String transport) {

        double transportCost = 0;

        if (transport.equalsIgnoreCase("Bus")) {

            transportCost = 900 * travellers;

        } else if (transport.equalsIgnoreCase("Train")) {

            transportCost = 1400 * travellers;

        } else if (transport.equalsIgnoreCase("Car")) {

            transportCost = 2500 * travellers;

        } else if (transport.equalsIgnoreCase("Bike")) {

            transportCost = 800 * travellers;
        }

        double hotelCost =
            destination.getHotelCost() * travellers * days;

        double foodCost =
            destination.getFoodCost() * travellers * days;

        double sightseeingCost =
            destination.getSightseeingCost() * travellers;

        return transportCost + hotelCost
                + foodCost + sightseeingCost;
    }
}