import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MOBAChallenger {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System. in);

        Map<String, Map<String, Integer>> players = new HashMap<>();

        String input = scanner.nextLine();

        while (!input.equals("Season end")) {

            if (input.contains("->")) {
                String[] parts = input.split(" -> ");
                String player = parts[0];
                String position = parts[1];
                int skill = Integer.parseInt(parts[2]);

                players.putIfAbsent(player, new HashMap<>());
                Map<String, Integer> positions = players.get(player);

                positions.put(position, Math.max(positions.getOrDefault(position, 0), skill));

            } else if (input.contains("vs")) {
                String[] parts = input.split(" vs ");
                String player1 = parts[0];
                String player2 = parts[1];

                if (players.containsKey(player1) && players.containsKey(player2)) {
                    boolean commonPosition = false;

                    for (String pos : players.get(player1).keySet()) {
                        if (players.get(player2).containsKey(pos)) {
                            commonPosition = true;
                            break;
                        }
                    }
                    if (commonPosition) {
                        int totalSkill1 = getTotalSkill(players.get(player1));
                        int totalSkill2 = getTotalSkill(players.get(player2));

                        if (totalSkill1 > totalSkill2) {
                            players.remove(player2);
                        } else {
                            players.remove(player1);
                        }
                    }
                }

            }
            input = scanner.nextLine();
        }
        players.entrySet().stream().sorted((a, b) -> {
            int cmp = Integer.compare(getTotalSkill(b.getValue()), getTotalSkill(a.getValue()));
            if (cmp == 0) return  a.getKey().compareTo(b.getKey());
            return cmp;
        }).forEach(entry -> {
            String player = entry.getKey();
            int totalSkill = getTotalSkill(entry.getValue());
            System.out.printf("%s: %d skill%n", player, totalSkill);

            entry.getValue().entrySet()
                    .stream()
                    .sorted((p1, p2) -> {
                        int cmp = p2.getValue().compareTo(p1.getValue());
                        if (cmp == 0) return p1.getKey().compareTo(p2.getKey());
                        return cmp;
                    })
                    .forEach(pos -> System.out.printf("- %s <::> %d%n", pos.getKey(), pos.getValue()));
        });
    }
    private static int getTotalSkill(Map<String, Integer> position) {
        return position.values().stream().mapToInt(Integer::intValue).sum();
    }
}
