import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class Phonebook {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> phonebook = new HashMap<>();

        while (true) {
            String input = scanner.nextLine();
            if (input.equals("search")) {
                break;
            }

            String[] parts = input.split("-");
            String name = parts[0];
            String number = parts[1];

            phonebook.put(name, number);
        }

        while (true) {
            String name = scanner.nextLine();
            if (name.equals("end")) {
                break;
            }

            if (phonebook.containsKey(name)) {
                System.out.println(name + " -> " + phonebook.get(name));
            }else {
                System.out.println("Contact " + name + " does not exist.");
            }
        }
    }
}
