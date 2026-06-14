package com.mycompany.chatapppart2;

import java.io.*;
import java.util.*;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class Message {

    private String messageID;
    private String recipient;
    private String message;
    private String messageHash;
    private String flag;

    public static int totalMessages = 0;

    // Required Arrays (no hard-coding)
    public static ArrayList<Message> sentMessages = new ArrayList<>();
    public static ArrayList<Message> disregardedMessages = new ArrayList<>();
    public static ArrayList<Message> storedMessages = new ArrayList<>();
    public static ArrayList<String> messageHashes = new ArrayList<>();
    public static ArrayList<String> messageIDs = new ArrayList<>();

    public Message(String recipient, String message, String flag) {
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.message = message;
        this.flag = flag;
        totalMessages++;
        this.messageHash = createMessageHash();
        populateArrays();
    }

    private void populateArrays() {
        messageIDs.add(messageID);
        messageHashes.add(messageHash);

        if (flag.equalsIgnoreCase("Sent")) {
            sentMessages.add(this);
        } else if (flag.equalsIgnoreCase("Stored")) {
            storedMessages.add(this);
            storeMessage();
        } else if (flag.equalsIgnoreCase("Disregard")) {
            disregardedMessages.add(this);
        }
    }

    public String generateMessageID() {
        Random rand = new Random();
        String id = "";
        for (int i = 0; i < 10; i++) id += rand.nextInt(10);
        return id;
    }

    public String checkRecipientCell() {
        if (recipient.matches("\\+27\\d{9}")) {
            return "Cellphone number successfully captured";
        }
        return "Cellphone number is not correctly formatted or doesnt contain an international code. please correct the number and try again.";
    }

    public String checkMessageLength() {
        if (message.length() <= 250) {
            return "Message ready to send";
        }
        return "Message exceeds 250 characters by " + (message.length() - 250) + "; please reduce the size.";
    }

    public String createMessageHash() {
        String firstTwo = messageID.substring(0, 2);
        String[] words = message.split(" ");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        return firstTwo + ":" + totalMessages + ":" + firstWord + lastWord;
    }

    public String sentMessage(int option) {
        if (option == 1) return "Message successfully sent";
        if (option == 2) return "Press 0 to delete the message";
        if (option == 3) return "Message successfully stored";
        return "Invalid option";
    }

    public String printMessages() {
        return "Message ID: " + messageID + "\nMessage Hash: " + messageHash +
               "\nRecipient: " + recipient + "\nMessage: " + message;
    }

    public void storeMessage() {
        try (FileWriter file = new FileWriter("messages.json", true)) {
            file.write("{\n\"MessageID\":\"" + messageID + "\",\n");
            file.write("\"Recipient\":\"" + recipient + "\",\n");
            file.write("\"Message\":\"" + message + "\"\n}\n");
        } catch (IOException e) {
            System.out.println("Error saving message");
        }
    }

    public static void loadStoredMessagesFromJSON() {
        storedMessages.clear();
        try {
            File file = new File("messages.json");
            if (!file.exists()) return;

            Scanner scanner = new Scanner(file);
            StringBuilder sb = new StringBuilder();
            while (scanner.hasNextLine()) sb.append(scanner.nextLine());
            scanner.close();

            String content = sb.toString().trim().replace("}{", "},{");
            if (content.isEmpty()) return;

            JSONParser parser = new JSONParser();
            Object obj = parser.parse("[" + content + "]");
            JSONArray array = (JSONArray) obj;

            for (Object o : array) {
                JSONObject json = (JSONObject) o;
                String rec = (String) json.get("Recipient");
                String msgText = (String) json.get("Message");
                String id = (String) json.get("MessageID");

                Message m = new Message(rec, msgText, "Stored");
                m.messageID = id;
                storedMessages.add(m);
            }
        } catch (Exception e) {
            // Silent for simplicity
        }
    }

    public static void displayStoredSenderRecipient() {
        for (Message m : storedMessages) {
            System.out.println("Sender: " + Login.username + " | Recipient: " + m.recipient);
            System.out.println("Message: " + m.message + "\n");
        }
    }

    public static void displayLongestStoredMessage() {
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages.");
            return;
        }
        Message longest = storedMessages.get(0);
        for (Message m : storedMessages) {
            if (m.message.length() > longest.message.length()) longest = m;
        }
        System.out.println("Longest stored message: " + longest.message);
    }

    public static void searchByMessageID(String id) {
        for (Message m : storedMessages) {
            if (m.messageID.equals(id)) {
                System.out.println("Recipient: " + m.recipient);
                System.out.println("Message: " + m.message);
                return;
            }
        }
        System.out.println("Message ID not found.");
    }

    public static void searchByRecipient(String recip) {
        boolean found = false;
        for (Message m : storedMessages) {
            if (m.recipient.equals(recip)) {
                System.out.println("Message: " + m.message);
                found = true;
            }
        }
        if (!found) System.out.println("No messages found for this recipient.");
    }

    public static void deleteByHash(String hash) {
        for (int i = 0; i < storedMessages.size(); i++) {
            if (storedMessages.get(i).messageHash.equals(hash)) {
                String deletedMsg = storedMessages.get(i).message;
                storedMessages.remove(i);
                System.out.println("Message: \"" + deletedMsg + "\" successfully deleted.");
                return;
            }
        }
        System.out.println("Message not found.");
    }

    public static void displayFullReport() {
        System.out.println("=== FULL STORED MESSAGES REPORT ===");
        for (Message m : storedMessages) {
            System.out.println("Message Hash: " + m.messageHash);
            System.out.println("Recipient: " + m.recipient);
            System.out.println("Message: " + m.message);
            System.out.println("--------------------------------");
        }
    }
}