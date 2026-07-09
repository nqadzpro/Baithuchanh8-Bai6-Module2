import java.util.ArrayList;
import java.util.List;
public class FreightSystem {
    public static void main(String[] args) {
        List<Transport> orders = new ArrayList<>();
        orders.add(new TruckTransport(100, 50, 15));
        orders.add(new AirTransport(50, 1000, 200));
        double totalRevenue = 0;
        for (Transport order : orders) {
            totalRevenue += order.calculateCost();
        }
        System.out.println("Tổng cước phí thu được: $" + totalRevenue);
    }
}