package Homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

abstract class ZoneItem {
    private final String id;
    private final String name;
    private final double weightKg;

    public ZoneItem(String id, String name, double weightKg) {
        if (id == null || id.isBlank() || name == null || name.isBlank() || weightKg <= 0) {
            throw new IllegalArgumentException("Некоректні дані предмета або вага має бути > 0.");
        }
        this.id = id;
        this.name = name;
        this.weightKg = weightKg;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getWeightKg() { return weightKg; }
    public abstract String getItemType();
    public abstract boolean isUsable();

    @Override public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ZoneItem)) return false;
        return id.equals(((ZoneItem) obj).id);
    }

    @Override public int hashCode() { return Objects.hash(id); }
}

class Artifact extends ZoneItem {
    private final double radiation;
    private final int protection;

    public Artifact(String id, String name, double weightKg, double radiation, int protection) {
        super(id, name, weightKg);
        this.radiation = radiation;
        this.protection = protection;
    }

    public double getRadiation() { return radiation; }
    public int getProtection() { return protection; }
    @Override public String getItemType() { return "Артефакт"; }
    @Override public boolean isUsable() { return true; }
}

class Medkit extends ZoneItem {
    private int usesLeft;

    public Medkit(String id, String name, double weightKg, int usesLeft) {
        super(id, name, weightKg);
        if (usesLeft < 0) throw new IllegalArgumentException("Кількість зарядів не може бути від'ємною.");
        this.usesLeft = usesLeft;
    }

    public boolean use() {
        if (usesLeft <= 0) return false;
        usesLeft--;
        return true;
    }

    public int getUsesLeft() { return usesLeft; }
    @Override public String getItemType() { return "Аптечка"; }
    @Override public boolean isUsable() { return usesLeft > 0; }
}

class Detector extends ZoneItem {
    private final int batteryPercent;

    public Detector(String id, String name, double weightKg, int batteryPercent) {
        super(id, name, weightKg);
        if (batteryPercent < 0 || batteryPercent > 100) {
            throw new IllegalArgumentException("Заряд детектора має бути від 0 до 100.");
        }
        this.batteryPercent = batteryPercent;
    }

    public int getBatteryPercent() { return batteryPercent; }
    @Override public String getItemType() { return "Детектор"; }
    @Override public boolean isUsable() { return batteryPercent > 0; }
}

class Stalker {
    private final String callSign;
    private final HashSet<Artifact> artifactBelt = new HashSet<>();
    private final ArrayList<ZoneItem> backpack = new ArrayList<>();
    private final HashSet<String> visitedLocations = new HashSet<>();
    private static final int MAX_ARTIFACTS = 4;

    public Stalker(String callSign, HashSet<String> visitedLocations) {
        this.callSign = callSign;
        this.visitedLocations.addAll(visitedLocations);
    }

    public String getCallSign() { return callSign; }

    public boolean equipArtifact(Artifact artifact) {
        if (artifact == null || artifactBelt.size() >= MAX_ARTIFACTS) return false;
        return artifactBelt.add(artifact);
    }

    public void addToBackpack(ZoneItem item) {
        if (item != null) backpack.add(item);
    }

    public int cleanBackpack() {
        int removed = 0;
        Iterator<ZoneItem> it = backpack.iterator();
        while (it.hasNext()) {
            ZoneItem item = it.next();
            if (!item.isUsable()) {
                if (item instanceof Medkit) {
                    Medkit medkit = (Medkit) item;
                    System.out.printf("  🗑️ Викинуто [Аптечка]:  %s (непридатна: %d зарядів)%n",
                            item.getName(), medkit.getUsesLeft());
                } else if (item instanceof Detector) {
                    Detector detector = (Detector) item;
                    System.out.printf("  🗑️ Викинуто [Детектор]: %s (непридатний: батарея %d%%)%n",
                            item.getName(), detector.getBatteryPercent());
                }
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalWeightKg() {
        double total = 0;
        for (Artifact artifact : artifactBelt) total += artifact.getWeightKg();
        for (ZoneItem item : backpack) total += item.getWeightKg();
        return total;
    }

    public double getNetRadiation() {
        double total = 0;
        for (Artifact artifact : artifactBelt) total += artifact.getRadiation();
        return total;
    }

    public int getTotalProtection() {
        int total = 0;
        for (Artifact artifact : artifactBelt) total += artifact.getProtection();
        return total;
    }

    public HashSet<String> getVisitedLocationsCopy() {
        return new HashSet<>(visitedLocations);
    }

    public HashSet<String> getCommonLocations(HashSet<String> ally) {
        HashSet<String> result = new HashSet<>(visitedLocations);
        result.retainAll(ally);
        return result;
    }

    public HashSet<String> getNewLocationsFromAlly(HashSet<String> ally) {
        HashSet<String> result = new HashSet<>(ally);
        result.removeAll(visitedLocations);
        return result;
    }

    public HashSet<Artifact> getArtifactBeltCopy() { return new HashSet<>(artifactBelt); }
    public ArrayList<ZoneItem> getBackpackCopy() { return new ArrayList<>(backpack); }
}

public class Task5StalkerInventorySim {
    public static void main(String[] args) {
        System.out.println("================ ☢️ S.T.A.L.K.E.R. 2: СПОРЯДЖЕННЯ СТАЛКЕРА ☢️ ================");
        HashSet<String> skifLocations = new HashSet<>();
        skifLocations.add("Залісся");
        skifLocations.add("Кордон");
        skifLocations.add("Звалище");
        skifLocations.add("Янтар");

        Stalker skif = new Stalker("Скіф", skifLocations);
        System.out.println("Сталкер: " + skif.getCallSign() + " | Максимум слотів на поясі: 4");

        System.out.println("\n--- 1. Пояс артефактів (HashSet) ---");
        Artifact meduza = new Artifact("ART-1", "Медуза", 0.4, -2.0, 15);
        Artifact soul = new Artifact("ART-2", "Душа", 0.5, 3.5, 25);
        Artifact duplicateMeduza = new Artifact("ART-1", "Медуза", 0.4, -2.0, 15);
        Artifact compass = new Artifact("ART-3", "Компас", 0.6, 2.5, 40);

        printArtifactResult(skif, meduza);
        printArtifactResult(skif, soul);
        if (!skif.equipArtifact(duplicateMeduza)) {
            System.out.println("  ⚠️ Відхилено (дублікат!): Медуза (ART-1) вже є на поясі!");
        }
        printArtifactResult(skif, compass);

        System.out.println("\n--- 2. Ревізія рюкзака через Iterator.remove() ---");
        Medkit ordinary = new Medkit("MED-1", "Звичайна аптечка", 0.3, 1);
        Medkit army = new Medkit("MED-2", "Армійська аптечка", 0.4, 2);
        Detector echo = new Detector("DET-1", "Детектор Відгук", 0.5, 0);
        Detector veles = new Detector("DET-2", "Детектор Велес", 0.7, 85);
        ordinary.use();
        skif.addToBackpack(ordinary);
        skif.addToBackpack(army);
        skif.addToBackpack(echo);
        skif.addToBackpack(veles);

        int removed = skif.cleanBackpack();
        System.out.printf("  Підсумок ревізії: видалено %d предмети, у рюкзаку залишилось %d.%n",
                removed, skif.getBackpackCopy().size());

        System.out.println("\n--- 3. Загальний стан сталкера ---");
        System.out.printf("  • Пояс: %d артефакти | Сумарний захист: %d%% | Радіація: %+.2f мЗв/хв%n",
                skif.getArtifactBeltCopy().size(), skif.getTotalProtection(), skif.getNetRadiation());
        ArrayList<ZoneItem> backpack = skif.getBackpackCopy();
        System.out.print("  • Рюкзак: ");
        for (int i = 0; i < backpack.size(); i++) {
            ZoneItem item = backpack.get(i);
            if (item instanceof Medkit) {
                System.out.print(item.getName() + " (" + ((Medkit) item).getUsesLeft() + " заряди)");
            } else if (item instanceof Detector) {
                System.out.print(item.getName() + " (" + ((Detector) item).getBatteryPercent() + "%)");
            }
            if (i < backpack.size() - 1) System.out.print(", ");
        }
        System.out.println();
        System.out.printf("  • Загальна вага спорядження: %.2f кг%n", skif.getTotalWeightKg());

        HashSet<String> allyLocations = new HashSet<>();
        allyLocations.add("Залісся");
        allyLocations.add("Янтар");
        allyLocations.add("Росток");
        allyLocations.add("Прип'ять");

        System.out.println("\n--- 4. Синхронізація КПК (HashSet) ---");
        System.out.printf("  Локації Скіфа [%d]:          %s%n",
                skif.getVisitedLocationsCopy().size(), skif.getVisitedLocationsCopy());
        System.out.printf("  Локації союзника [%d]:       %s%n", allyLocations.size(), allyLocations);
        System.out.printf("  Спільні локації (A ∩ B):    %s%n", skif.getCommonLocations(allyLocations));
        System.out.printf("  Нові цілі розвідки (B \\ A): %s%n", skif.getNewLocationsFromAlly(allyLocations));
        System.out.println("==============================================================================");
    }

    private static void printArtifactResult(Stalker stalker, Artifact artifact) {
        if (stalker.equipArtifact(artifact)) {
            System.out.printf("  ✅ Надіто: %-6s [%.1f кг | Радіація: %+.1f мЗв/хв | Захист: +%d%%]%n",
                    artifact.getName(), artifact.getWeightKg(),
                    artifact.getRadiation(), artifact.getProtection());
        } else {
            System.out.printf("  ⚠️ Відхилено: %s (дублікат або пояс заповнений)%n", artifact.getName());
        }
    }
}
