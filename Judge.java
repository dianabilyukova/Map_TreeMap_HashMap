import java.util.*;

public class Judge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        Map<String, Map<String, Integer>> contests = new LinkedHashMap<>();

        Map<String, Integer> userTotalPoints = new HashMap<>();

        String input = scanner.nextLine();

        while (!input.equals("no more time")) {
            String[] parts = input.split(" -> ");
            String username = parts[0];
            String contest = parts[1];
            int points = Integer.parseInt(parts[2]);

            contests.putIfAbsent(contest, new HashMap<>());

            Map<String, Integer> usersInContest = contests.get(contest);
            int previousPoints = usersInContest.getOrDefault(username, 0);

            if (points > previousPoints) {
                usersInContest.put(username, points);

                int difference = points - previousPoints;
                userTotalPoints.put(username, userTotalPoints.getOrDefault(username, 0) + difference);
            }

            input = scanner.nextLine();
        }

        for (Map.Entry<String, Map<String, Integer>> entry : contests.entrySet()) {
            String contest = entry.getKey();
            Map<String, Integer> participants = entry.getValue();

            System.out.printf("%s: %d participants%n", contest, participants.size());

            List<Map.Entry<String, Integer>> sortedParticipants = new ArrayList<>(participants.entrySet());
            sortedParticipants.sort((a, b) -> {
                int cmp = b.getValue().compareTo(a.getValue());
                if (cmp == 0) return a.getKey().compareTo(b.getKey());
                return cmp;
            });

            int position = 1;
            for (Map.Entry<String, Integer> p : sortedParticipants) {
                System.out.printf("%d. %s <::> %d%n", position++, p.getKey(), p.getValue());
            }
        }

        System.out.println("Individual standings:");

        List<Map.Entry<String, Integer>> sortedUsers = new ArrayList<>(userTotalPoints.entrySet());
        sortedUsers.sort((a, b) -> {
            int cmp = b.getValue().compareTo(a.getValue());
            if (cmp == 0) return a.getKey().compareTo(b.getKey());
            return cmp;
        });

        int position = 1;
        for (Map.Entry<String, Integer> user : sortedUsers) {
            System.out.printf("%d. %s -> %d%n", position++, user.getKey(), user.getValue());
        }
    }
}