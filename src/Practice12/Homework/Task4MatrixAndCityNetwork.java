package Homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

abstract class Transport {
    private final String name;
    private final double speedKmH;

    public Transport(String name, double speedKmH) {
        if (name == null || name.isBlank() || speedKmH <= 0) {
            throw new IllegalArgumentException("Некоректні параметри транспорту.");
        }
        this.name = name;
        this.speedKmH = speedKmH;
    }

    public String getName() { return name; }
    public double getSpeedKmH() { return speedKmH; }
    public double calculateTimeHours(int distanceKm) { return distanceKm / speedKmH; }
    public abstract double calculateCostUah(int distanceKm);
}

class Bus extends Transport {
    public Bus() { super("Bus", 80.0); }
    @Override public double calculateCostUah(int distanceKm) { return distanceKm * 2.5; }
}

class Train extends Transport {
    public Train() { super("Train", 100.0); }
    @Override public double calculateCostUah(int distanceKm) { return distanceKm * 1.8 + 150.0; }
}

class DeliveryTruck extends Transport {
    public DeliveryTruck() { super("DeliveryTruck", 70.0); }
    @Override public double calculateCostUah(int distanceKm) { return distanceKm * 4.0 + 300.0; }
}

class TripOrder {
    private final String orderId;
    private final String fromCity;
    private final String toCity;
    private final Transport transport;

    public TripOrder(String orderId, String fromCity, String toCity, Transport transport) {
        this.orderId = Objects.requireNonNull(orderId);
        this.fromCity = Objects.requireNonNull(fromCity);
        this.toCity = Objects.requireNonNull(toCity);
        this.transport = Objects.requireNonNull(transport);
    }

    public String getOrderId() { return orderId; }
    public String getFromCity() { return fromCity; }
    public String getToCity() { return toCity; }
    public Transport getTransport() { return transport; }

    @Override public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof TripOrder)) return false;
        return orderId.equals(((TripOrder) obj).orderId);
    }

    @Override public int hashCode() { return Objects.hash(orderId); }
}

class RouteDispatcher {
    private final ArrayList<String> cities;
    private final int[][] distances;
    private final HashSet<String> closedCities;
    private final ArrayList<TripOrder> orders = new ArrayList<>();

    public RouteDispatcher(ArrayList<String> cities, int[][] distances, HashSet<String> closedCities) {
        this.cities = new ArrayList<>(cities);
        this.distances = new int[distances.length][];
        for (int i = 0; i < distances.length; i++) this.distances[i] = distances[i].clone();
        this.closedCities = new HashSet<>(closedCities);
    }

    public void addOrder(TripOrder order) {
        if (order != null) orders.add(order);
    }

    public int getDistance(String from, String to) {
        int i = cities.indexOf(from);
        int j = cities.indexOf(to);
        if (i < 0 || j < 0 || i >= distances.length || j >= distances[i].length) return 0;
        return distances[i][j];
    }

    public HashSet<String> getDirectNeighbors(String city) {
        HashSet<String> result = new HashSet<>();
        int index = cities.indexOf(city);
        if (index < 0 || index >= distances.length) return result;
        for (int j = 0; j < distances[index].length && j < cities.size(); j++) {
            if (distances[index][j] > 0) result.add(cities.get(j));
        }
        return result;
    }

    public HashSet<String> getCommonNeighbors(String cityA, String cityB) {
        HashSet<String> result = getDirectNeighbors(cityA);
        result.retainAll(getDirectNeighbors(cityB));
        return result;
    }

    public HashSet<String> getExclusiveNeighbors(String cityA, String cityB) {
        HashSet<String> result = getDirectNeighbors(cityA);
        result.removeAll(getDirectNeighbors(cityB));
        return result;
    }

    public int filterInvalidOrders() {
        int removed = 0;
        HashSet<String> seenIds = new HashSet<>();
        Iterator<TripOrder> it = orders.iterator();

        while (it.hasNext()) {
            TripOrder order = it.next();
            if (!seenIds.add(order.getOrderId())) {
                System.out.printf("  ❌ [ДУБЛІКАТ]       %s (%s -> %s) — видалено!%n",
                        order.getOrderId(), order.getFromCity(), order.getToCity());
                it.remove();
                removed++;
            } else if (closedCities.contains(order.getFromCity()) ||
                       closedCities.contains(order.getToCity())) {
                System.out.printf("  ❌ [МІСТО ЗАКРИТЕ]  %s (%s -> %s) — видалено!%n",
                        order.getOrderId(), order.getFromCity(), order.getToCity());
                it.remove();
                removed++;
            } else if (getDistance(order.getFromCity(), order.getToCity()) <= 0) {
                System.out.printf("  ❌ [НЕМАЄ ДОРОГИ]   %s (%s -> %s) — видалено!%n",
                        order.getOrderId(), order.getFromCity(), order.getToCity());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public void printApprovedOrders() {
        int totalDistance = 0;
        double totalCost = 0;
        System.out.printf("%n--- 3. Схвалені рейси (залишилось %d) ---%n", orders.size());
        for (TripOrder order : orders) {
            int distance = getDistance(order.getFromCity(), order.getToCity());
            Transport transport = order.getTransport();
            double time = transport.calculateTimeHours(distance);
            double cost = transport.calculateCostUah(distance);
            totalDistance += distance;
            totalCost += cost;
            System.out.printf("  ✅ %s | %-5s -> %-7s | %3d км | %-13s | Час: %.2f год | Вартість: %.2f грн%n",
                    order.getOrderId(), order.getFromCity(), order.getToCity(),
                    distance, transport.getName(), time, cost);
        }
        System.out.println("\n--- Підсумок ---");
        System.out.printf("Видалено заявок: %d | Схвалено: %d%n", removedOrders, orders.size());
        System.out.printf("Загальна відстань: %d км | Загальна вартість перевезень: %.2f грн%n",
                totalDistance, totalCost);
    }

    private int removedOrders;
    public int processOrders() {
        removedOrders = filterInvalidOrders();
        printApprovedOrders();
        return removedOrders;
    }
}

public class Task4MatrixAndCityNetwork {
    public static void main(String[] args) {
        System.out.println("================ 🚚 ЛОГІСТИЧНИЙ ДИСПЕТЧЕР: МАТРИЦЯ ТА МЕРЕЖА 🚚 ================");
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Київ");
        cities.add("Львів");
        cities.add("Одеса");
        cities.add("Дніпро");

        int[][] distances = {
            {0, 540, 480, 450},
            {540, 0, 790, 0},
            {480, 790, 0, 460},
            {450, 0, 460, 0}
        };

        HashSet<String> closed = new HashSet<>();
        closed.add("Одеса");
        RouteDispatcher dispatcher = new RouteDispatcher(cities, distances, closed);

        System.out.println("--- 1. Аналіз мережі доріг (2D-масив -> HashSet) ---");
        HashSet<String> kyiv = dispatcher.getDirectNeighbors("Київ");
        HashSet<String> lviv = dispatcher.getDirectNeighbors("Львів");
        System.out.printf("  Прямі сусіди міста Київ [%d]:   %s%n", kyiv.size(), kyiv);
        System.out.printf("  Прямі сусіди міста Львів [%d]:  %s%n", lviv.size(), lviv.size() == 2 ? lviv : lviv);
        System.out.printf("  Спільні сусіди Київ ∩ Львів:   %s%n",
                dispatcher.getCommonNeighbors("Київ", "Львів"));
        System.out.printf("  Тільки з Києва (Київ \\ Львів): %s%n",
                dispatcher.getExclusiveNeighbors("Київ", "Львів"));

        dispatcher.addOrder(new TripOrder("ORD-1", "Київ", "Львів", new Train()));
        dispatcher.addOrder(new TripOrder("ORD-1", "Київ", "Львів", new Bus()));
        dispatcher.addOrder(new TripOrder("ORD-2", "Київ", "Одеса", new Bus()));
        dispatcher.addOrder(new TripOrder("ORD-3", "Львів", "Дніпро", new DeliveryTruck()));
        dispatcher.addOrder(new TripOrder("ORD-4", "Київ", "Дніпро", new DeliveryTruck()));

        System.out.println("\n--- 2. Фільтрація заявок через Iterator.remove() (Закриті міста: " + closed + ") ---");
        dispatcher.processOrders();
        System.out.println("=================================================================================");
    }
}
