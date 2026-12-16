public class BudgetCalculator {
    public double calculateTotalCost(Destination d, int travellers, int days, String transport) {
        double stay = d.getHotelPerPersonPerDay() * travellers * days;
        double food = d.getFoodPerPersonPerDay() * travellers * days;
        double sightseeing = d.getSightseeingPerPerson() * travellers;
        double travelPerPerson;
        switch (transport.toLowerCase()) {
            case "car": travelPerPerson = 2200; break;
            case "bus": travelPerPerson = 1200; break;
            case "train": travelPerPerson = 1500; break;
            default: travelPerPerson = 3000;
        }
        return stay + food + sightseeing + travelPerPerson * travellers;
    }
    public void showBreakdown(Destination d, int travellers, int days, String transport) {
        double stay=d.getHotelPerPersonPerDay()*travellers*days;
        double food=d.getFoodPerPersonPerDay()*travellers*days;
        double sights=d.getSightseeingPerPerson()*travellers;
        double travel=calculateTotalCost(d,travellers,days,transport)-stay-food-sights;
        System.out.printf("Hotel: Rs.%.2f%nFood: Rs.%.2f%nSightseeing: Rs.%.2f%nTravel: Rs.%.2f%n",stay,food,sights,travel);
    }
}
