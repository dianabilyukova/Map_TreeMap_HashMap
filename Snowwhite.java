import java.util.*;

public class Snowwhite {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Map<String, Integer> dwarfs = new LinkedHashMap<>();

        Map<String, Integer> hatColorCount = new HashMap<>();

        String input = scanner.nextLine();
        while (!input.equals("Once upon a time")) {
            String[] parts = input.split(" <:> ");
            String name = parts[0];
            String hatColor = parts[1];
            int physics = Integer.parseInt(parts[2]);

            String key = name + " " + hatColor;

            if (!dwarfs.containsKey(key) || dwarfs.get(key) < physics) {
                dwarfs.put(key, physics);
            }

            hatColorCount.put(hatColor, 0);

            input = scanner.nextLine();
        }

        for (String key : dwarfs.keySet()) {
            String hatColor = key.split(" ")[1];
            hatColorCount.put(hatColor, hatColorCount.getOrDefault(hatColor, 0) + 1);
        }

        dwarfs.entrySet()
                .stream()
                .sorted((a, b) -> {

                    int cmp = b.getValue().compareTo(a.getValue());
                    if (cmp == 0) {

                        String hatColorA = a.getKey().split(" ")[1];
                        String hatColorB = b.getKey().split(" ")[1];
                        return Integer.compare(
                                hatColorCount.get(hatColorB),
                                hatColorCount.get(hatColorA)
                        );
                    }
                    return cmp;
                })
                .forEach(entry -> {
                    String[] keyParts = entry.getKey().split(" ");
                    String name = keyParts[0];
                    String hatColor = keyParts[1];
                    int physics = entry.getValue();
                    System.out.printf("(%s) %s <-> %d%n", hatColor, name, physics);
                });
    }
}