import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class AIChatbot {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> history = new ArrayList<>();
    static String userName;

    public static void showMenu() {
        System.out.println("\n--- CHATBOT MENU ---");
        System.out.println("1. Greetings");
        System.out.println("2. Java Information");
        System.out.println("3. Python Information");
        System.out.println("4. AI Information");
        System.out.println("5. College and Study");
        System.out.println("6. Current Date");
        System.out.println("7. Current Time");
        System.out.println("8. Conversation History");
        System.out.println("9. Clear History");
        System.out.println("10. Exit");
    }

    public static String getResponse(String input) {

        if (input.contains("hello") || input.equals("hi")) {
            return "Hello " + userName + "! How can I help you?";
        }
        else if (input.contains("how are you")) {
            return "I am doing great! Thanks for asking.";
        }
        else if (input.contains("thank")) {
            return "You're welcome!";
        }
        else if (input.contains("java")) {
            return "Java is an object-oriented programming language.";
        }
        else if (input.contains("python")) {
            return "Python is widely used in AI and Data Science.";
        }
        else if (input.contains("what is ai")) {
            return "AI stands for Artificial Intelligence.";
        }
        else if (input.contains("college")) {
            return "College helps us learn and develop new skills.";
        }
        else if (input.contains("study")) {
            return "Practice regularly to improve your knowledge.";
        }
        else if (input.contains("date")) {
            return "Today's date is " + LocalDate.now();
        }
        else if (input.contains("time")) {
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("hh:mm a");
            return "Current time is " + LocalTime.now().format(formatter);
        }
        else {
            return "Sorry, I don't understand. Type 'menu' for help.";
        }
    }

    public static void showHistory() {
        System.out.println("\n--- Conversation History ---");

        if (history.isEmpty()) {
            System.out.println("No history available.");
        } else {
            for (String item : history) {
                System.out.println(item);
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("          MY JAVA CHATBOT");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        userName = sc.nextLine().trim();

        if (userName.isEmpty()) {
            userName = "User";
        }

        System.out.println("Welcome " + userName + "!");
        System.out.println("Type 'menu' to see available commands.");

        while (true) {

            System.out.print("\n" + userName + ": ");
            String message = sc.nextLine().trim();
            String input = message.toLowerCase();

            if (input.isEmpty()) {
                System.out.println("Chatbot: Please enter something.");
                continue;
            }

            if (input.equals("menu") || input.equals("help")) {
                showMenu();
                continue;
            }

            if (input.equals("history")) {
                showHistory();
                continue;
            }

            if (input.equals("clear")) {
                history.clear();
                System.out.println("Chatbot: History cleared!");
                continue;
            }

            history.add("You: " + message);

            if (input.equals("bye")) {
                System.out.println("Chatbot: Goodbye " + userName + "!");
                break;
            }

            String reply = getResponse(input);

            System.out.println("Chatbot: " + reply);
            history.add("Chatbot: " + reply);
        }

        sc.close();
    }
}