import java.util.*;

class Shipment {
    private String trackingId;
    private String productName;
    private int quantity;
    private ArrayList<String> transitCities;

    public Shipment(String trackingId, String productName, int quantity) {
        this.trackingId = trackingId;
        this.productName = productName;
        this.quantity = quantity;
        this.transitCities = new ArrayList<>();
    }

    public String getTrackingId() {
        return trackingId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public ArrayList<String> getTransitCities() {
        return transitCities;
    }

    public void addTransitCity(String city) {
        transitCities.add(city);
    }
}

public class LogisticsSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashSet<String> trackingSet = new HashSet<>();
        HashMap<String, Map<String, Integer>> warehouses = new HashMap<>();

        System.out.print("Enter Tracking ID: ");
        String trackingId = sc.nextLine();

        if (trackingSet.contains(trackingId)) {
            System.out.println("Duplicate Tracking ID. Shipment rejected.");
            return;
        }

        trackingSet.add(trackingId);

        System.out.print("Enter Product Name: ");
        String productName = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        Shipment shipment = new Shipment(trackingId, productName, quantity);

        System.out.print("Enter number of transit cities: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter city " + (i + 1) + ": ");
            String city = sc.nextLine();
            shipment.addTransitCity(city);
        }

        System.out.print("Enter Warehouse ID: ");
        String warehouseId = sc.nextLine();

        warehouses.putIfAbsent(warehouseId, new HashMap<>());
        Map<String, Integer> inventory = warehouses.get(warehouseId);

        inventory.put(
                shipment.getProductName(),
                inventory.getOrDefault(shipment.getProductName(), 0) + shipment.getQuantity()
        );

        System.out.println("\nShipment Journey:");
        for (String city : shipment.getTransitCities()) {
            System.out.println(city);
        }

        System.out.println("\nUpdated Inventory for " + warehouseId + ":");
        System.out.println(inventory);

        sc.close();
    }
}