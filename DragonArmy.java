import java.util.*;

public class DragonArmy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        Map<String, Map<String, int[]>> dragons = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {
            String[] parts = scanner.nextLine().split(" ");

            String type = parts[0];
            String name = parts[1];
            String damageStr = parts[2];
            String healthStr = parts[3];
            String armorStr = parts[4];

            int damage = damageStr.equals("null") ? 45 : Integer.parseInt(damageStr);
            int health = healthStr.equals("null") ? 250 : Integer.parseInt(healthStr);
            int armor = armorStr.equals("null") ? 10 : Integer.parseInt(armorStr);

            dragons.putIfAbsent(type, new TreeMap<>());
            dragons.get(type).put(name, new int[]{damage, health, armor});
        }

        for (Map.Entry<String, Map<String, int[]>> entry : dragons.entrySet()) {
            String type = entry.getKey();
            Map<String, int[]> dragonData = entry.getValue();

            double avgDamage = dragonData.values().stream().mapToInt(stats -> stats[0]).average().orElse(0);
            double avgHealth = dragonData.values().stream().mapToInt(stats -> stats[1]).average().orElse(0);
            double avgArmor = dragonData.values().stream().mapToInt(stats -> stats[2]).average().orElse(0);

            System.out.printf("%s::(%.2f/%.2f/%.2f)%n", type, avgDamage, avgHealth, avgArmor);

            for (Map.Entry<String, int[]> dragon : dragonData.entrySet()) {
                int[] stats = dragon.getValue();
                System.out.printf("-%s -> damage: %d, health: %d, armor: %d%n",
                        dragon.getKey(), stats[0], stats[1], stats[2]);
            }
        }
    }
}