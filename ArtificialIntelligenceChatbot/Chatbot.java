package ArtificialIntelligenceChatbot;

import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Chatbot {


    static Map<String, String> faq = new HashMap<>();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        initializeFAQ();

        System.out.println("================================");
        System.out.println("       AI CHATBOT");
        System.out.println("================================");

        System.out.println("Bot: Hello! I am your AI chatbot.");
        System.out.println("Bot: Ask me any question.");
        System.out.println("Bot: Type 'exit' to stop.");

        while (true) {

            System.out.print("\nYou: ");

            String message = input.nextLine();

            if (message.equalsIgnoreCase("exit")) {

                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }

            String reply = getResponse(message);

            System.out.println("Bot: " + reply);
        }

        input.close();
    }


    public static void initializeFAQ() {

        faq.put("what is java",
                "Java is a popular object-oriented programming language.");

        faq.put("what is artificial intelligence",
                "Artificial Intelligence is the ability of machines to perform tasks that normally require human intelligence.");

        faq.put("what is ai",
                "AI stands for Artificial Intelligence.");

        faq.put("what is chatbot",
                "A chatbot is a computer program that communicates with users.");

        faq.put("what is nlp",
                "NLP stands for Natural Language Processing. It helps computers understand human language.");

        faq.put("what is oop",
                "OOP stands for Object-Oriented Programming.");

        faq.put("what is programming",
                "Programming is the process of writing instructions for computers.");

        faq.put("what can you do",
                "I can answer questions about Java, AI, NLP and programming.");

        faq.put("who created you",
                "I was created as a Java programming project.");

        faq.put("what is your name",
                "My name is AI Chatbot.");

    }


    public static String preprocessText(String message) {

        message = message.toLowerCase();

        message = message.replaceAll("[^a-z0-9\\s]", "");

        message = message.trim().replaceAll("\\s+", " ");

        return message;
    }


    public static String getResponse(String message) {

        String cleanMessage = preprocessText(message);


        if (faq.containsKey(cleanMessage)) {

            return faq.get(cleanMessage);
        }

        String[] words = cleanMessage.split("\\s+");

        if (containsWord(words, "hello") ||
                containsWord(words, "hi") ||
                containsWord(words, "hey")) {

            return "Hello! How can I help you?";
        }

        else if (cleanMessage.contains("how are you")) {

            return "I am fine. Thank you for asking!";
        }

        else if (containsWord(words, "help")) {

            return "Sure! Ask me about Java, AI, NLP or programming.";
        }

        else if (containsWord(words, "thank") ||
                containsWord(words, "thanks")) {

            return "You are welcome!";
        }

        else {

            return "Sorry, I don't know the answer. Please ask another question.";
        }
    }


    public static boolean containsWord(String[] words, String searchWord) {

        for (String word : words) {

            if (word.equals(searchWord)) {

                return true;
            }
        }

        return false;
    }
}
