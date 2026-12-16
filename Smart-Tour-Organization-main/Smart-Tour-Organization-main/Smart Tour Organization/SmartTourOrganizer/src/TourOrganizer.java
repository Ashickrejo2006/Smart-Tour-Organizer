import java.util.*;

public class TourOrganizer {
    private final Scanner sc = new Scanner(System.in);
    private final List<Destination> destinations = new ArrayList<>();
    private final BudgetCalculator calculator = new BudgetCalculator();
    private final SightseeingManager sightseeing = new SightseeingManager();
    private final Graph graph = new Graph();
    private final BFS bfs = new BFS();
    private final FileManager fileManager = new FileManager();

    public TourOrganizer() {
        destinations.add(new Destination("Ooty","Tamil Nadu","Summer","Hill station",1100,500,700));
        destinations.add(new Destination("Kodaikanal","Tamil Nadu","Summer","Hill station",1000,450,650));
        destinations.add(new Destination("Munnar","Kerala","Winter/Summer","Nature",1200,500,800));
        destinations.add(new Destination("Manali","Himachal Pradesh","Winter","Adventure",1800,650,1200));
        destinations.add(new Destination("Coorg","Karnataka","Winter/Summer","Nature",1300,550,850));
        destinations.add(new Destination("Wayanad","Kerala","Winter/Summer","Nature",1000,450,650));
        destinations.add(new Destination("Jaipur","Rajasthan","Winter","Historical/Cultural",1400,600,900));
        destinations.add(new Destination("Mysore","Karnataka","Winter","Historical/Cultural",1000,500,600));
        String[][] routes={{"Chennai","Bengaluru"},{"Chennai","Madurai"},{"Bengaluru","Mysore"},{"Bengaluru","Ooty"},{"Mysore","Coorg"},{"Mysore","Wayanad"},{"Madurai","Kodaikanal"},{"Madurai","Munnar"},{"Ooty","Coorg"},{"Coorg","Wayanad"},{"Delhi","Manali"},{"Jaipur","Delhi"}};
        for(String[] r:routes) graph.addRoute(r[0],r[1]);
    }
    public void start() {
        System.out.println("====================================\n       SMART TOUR ORGANIZER\n====================================");
        boolean running=true;
        while(running) {
            System.out.println("\n1. Plan New Trip\n2. Explore Destinations\n3. Explore Tourist Attractions\n4. View Tour Packages\n5. Find Travel Routes\n6. Display Available Routes\n7. Smart Travel Consultant\n8. Exit");
            int choice=readInt("Enter your choice: ");
            switch(choice) {
                case 1: planTrip(); break;
                case 2: exploreDestinations(); break;
                case 3: showAttractions(); break;
                case 4: showPackages(); break;
                case 5: findRoute(); break;
                case 6: graph.displayRoutes(); break;
                case 7: smartConsultant(); break;
                case 8: running=false; System.out.println("Thank you for using Smart Tour Organizer!"); break;
                default: System.out.println("Invalid choice. Enter a number from 1 to 8.");
            }
        }
    }
    private void planTrip() {
        System.out.println("\n--- PLAN NEW TRIP ---");
        String organizer=readText("Organizer name: ");
        int travellers=readPositiveInt("Number of travellers: ");
        int days=readPositiveInt("Number of days: ");
        String start=readText("Starting location (example: Chennai): ");
        String season=readText("Season (Summer/Winter/Monsoon): ");
        String transport=readTransport();
        Destination d=chooseDestination(); if(d==null)return;
        double budget=readPositiveDouble("Total group budget in Rs.: ");
        double cost=calculator.calculateTotalCost(d,travellers,days,transport);
        System.out.println("\nEstimated cost details:"); calculator.showBreakdown(d,travellers,days,transport);
        Trip trip=new Trip(organizer,start,d.getName(),season,transport,travellers,days,cost,budget);
        System.out.println(trip.summary());
        fileManager.saveTrip(trip);
    }
    private void exploreDestinations() {
        System.out.println("\n--- AVAILABLE DESTINATIONS ---");
        for(int i=0;i<destinations.size();i++) System.out.println((i+1)+". "+destinations.get(i));
    }
    private void showAttractions() { Destination d=chooseDestination(); if(d!=null)sightseeing.displayAttractions(d.getName()); }
    private void showPackages() {
        Destination d=chooseDestination(); if(d==null)return;
        int people=readPositiveInt("Number of travellers: "); int days=readPositiveInt("Number of days: ");
        double budget=readPositiveDouble("Total group budget in Rs.: ");
        sightseeing.displayPackages(d.getName(),people,days,budget);
    }
    private void findRoute() {
        String start=readText("Starting location: "); String end=readText("Destination: ");
        List<String> route=bfs.findRoute(graph,start,end);
        if(route.isEmpty()) System.out.println("No sample route found. Try locations shown in option 6.");
        else System.out.println("Sample route: "+String.join(" -> ",route));
    }
    private void smartConsultant() {
        System.out.println("\n--- SMART TRAVEL CONSULTANT ---");
        int people=readPositiveInt("Number of travellers: "); int days=readPositiveInt("Number of days: ");
        double budget=readPositiveDouble("Total budget for the whole group (Rs.): ");
        String start=readText("Starting location: "); String season=readText("Season (Summer/Winter/Monsoon): ");
        String transport=readTransport();
        System.out.println("Choose your interest: 1 Hill station  2 Nature/waterfalls  3 Adventure  4 Historical/cultural  5 Relaxing  6 Any");
        int pref=readInt("Your choice: ");
        List<Destination> matches=new ArrayList<>(destinations);
        matches.sort((a,b)->Double.compare(score(b,pref,season,people,days,budget,transport),score(a,pref,season,people,days,budget,transport)));
        System.out.println("\nTOP DESTINATION SUGGESTIONS (sample estimates)");
        int shown=0;
        for(Destination d:matches) {
            double cost=calculator.calculateTotalCost(d,people,days,transport);
            boolean interest=matchesInterest(d,pref);
            if(!interest) continue;
            shown++;
            System.out.printf("\n%d. %s (%s)%nEstimated total group cost: Rs.%.2f%n",shown,d.getName(),d.getState(),cost);
            System.out.println("Interest match: "+(interest?"Yes":"No")+" | Season suitability: "+(d.isSuitableForSeason(season)?"Good match":"Check local weather"));
            System.out.println("Budget: "+(cost<=budget?"Within budget":"Exceeds budget by Rs."+String.format("%.2f",cost-budget)));
            List<String> route=bfs.findRoute(graph,start,d.getName());
            System.out.println("Sample route: "+(route.isEmpty()?"Not available in sample route map":String.join(" -> ",route)));
            if(shown==3)break;
        }
        if(shown==0) System.out.println("No match for that interest. Choose Any next time.");
        System.out.println("\nNote: Recommendations and costs are rule-based classroom estimates, not live travel prices or weather data.");
    }
    private double score(Destination d,int pref,String season,int people,int days,double budget,String transport) {
        double cost=calculator.calculateTotalCost(d,people,days,transport);
        return (matchesInterest(d,pref)?100:0)+(d.isSuitableForSeason(season)?20:0)+(cost<=budget?40:0)-(cost/budget);
    }
    private boolean matchesInterest(Destination d,int pref) {
        String t=d.getType().toLowerCase();
        switch(pref) {
            case 1:return t.contains("hill"); case 2:return t.contains("nature");
            case 3:return t.contains("adventure"); case 4:return t.contains("historical");
            case 5:return t.contains("hill")||t.contains("nature"); default:return true;
        }
    }
    private Destination chooseDestination() {
        exploreDestinations(); int n=readInt("Choose destination number: ");
        if(n<1||n>destinations.size()){System.out.println("Invalid destination number.");return null;}
        return destinations.get(n-1);
    }
    private String readTransport() {
        while(true){String s=readText("Transport (Car/Bus/Train/Flight): ");
            if(s.equalsIgnoreCase("car")||s.equalsIgnoreCase("bus")||s.equalsIgnoreCase("train")||s.equalsIgnoreCase("flight"))return s;
            System.out.println("Please enter Car, Bus, Train, or Flight.");}
    }
    private String readText(String prompt){System.out.print(prompt);String s=sc.nextLine().trim();while(s.isEmpty()){System.out.print("Please enter a value: ");s=sc.nextLine().trim();}return s;}
    private int readInt(String prompt){while(true){System.out.print(prompt);try{return Integer.parseInt(sc.nextLine().trim());}catch(NumberFormatException e){System.out.println("Enter a whole number.");}}}
    private int readPositiveInt(String prompt){while(true){int n=readInt(prompt);if(n>0)return n;System.out.println("Enter a number greater than zero.");}}
    private double readPositiveDouble(String prompt){while(true){System.out.print(prompt);try{double n=Double.parseDouble(sc.nextLine().trim());if(n>0)return n;}catch(NumberFormatException ignored){}System.out.println("Enter an amount greater than zero.");}}
}
