import java.util.Scanner;

public class ChatBot {

    public void startChat() {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("      JAVA AI CHATBOT");
        System.out.println("=================================");
        System.out.println("Type 'bye' to exit the chatbot.");

        while (true) {

            System.out.print("\nYou: ");
            String userMessage = sc.nextLine();

            String botReply = Responses.getResponse(userMessage);

            System.out.println("Bot: " + botReply);

            if (userMessage.equalsIgnoreCase("bye")) {
                break;
            }
        }

        sc.close();
    }
}