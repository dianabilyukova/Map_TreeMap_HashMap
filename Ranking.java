import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Ranking {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Map<String, String> contests = new HashMap<>();

        String line = scanner.nextLine();
        while (!line.equals("end of contests")) {
            String[] parts = line.split(":");
            String contest = parts[0];
            String password = parts[1];
            contests.put(contest, password);
            line = scanner.nextLine();
        }

        Map<String, Map<String, Integer>> users = new TreeMap<>();

        line = scanner.nextLine();
        while (!line.equals("end of submissions")) {
            String[] parts = line.split("=>");
            String contest = parts[0];
            String password = parts[1];
            String username = parts[2];
            int points = Integer.parseInt(parts[3]);

            if (contests.containsKey(contest) && contests.get(contest).equals(password)) {
                users.putIfAbsent(username, new HashMap<>());
                Map<String, Integer> userContests = users.get(username);

                if (!userContests.containsKey(contest) || userContests.get(contest) < points) {
                    userContests.put(contest, points);
                }
            }
            line = scanner.nextLine();
        }

        String bestUser = "";
        int bestTotalPoints = 0;

        for (var entry : users.entrySet()) {
            int totalPoints = entry.getValue().values().stream().mapToInt(Integer :: intValue).sum();
            if (totalPoints > bestTotalPoints);
            bestTotalPoints = totalPoints;
        }
        System.out.printf("Best candidate is %s with total %d points.%n", bestUser, bestTotalPoints);
        System.out.println("Ranking:");

        for (var userEntry : users.entrySet()) {
            System.out.println(userEntry.getKey());
            userEntry.getValue()
                    .entrySet()
                    .stream()
                    .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                    .forEach(e -> System.out.printf("#  %s -> %d%n", e.getKey(), e.getValue()));
        }
    }
}
