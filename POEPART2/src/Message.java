import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Message {

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;

    private static int totalMessages = 0;

    // Constructor
    public Message(String recipient, String message) {

        this.recipient = recipient;
        this.message = message;

        generateMessageID();

        totalMessages++;
        this.messageNumber = totalMessages;

        this.messageHash = createMessageHash();
    }

    // Generate random 10 digit message ID
    private void generateMessageID() {

        Random random = new Random();

        String id = "";

        for (int i = 0; i < 10; i++) {
            id += random.nextInt(10);
        }

        this.messageID = id;
    }

    // Check message ID
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // Check recipient cellphone number
    public String checkRecipientCell() {

        if (recipient.matches("^\\+27\\d{9}$")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    // Create message hash
    public String createMessageHash() {

        String[] words = message.split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        String hash =
                messageID.substring(0, 2)
                        + ":" +
                        messageNumber
                        + ":" +
                        firstWord +
                        lastWord;

        return hash.toUpperCase();
    }

    // Send/store/disregard message
    public String SentMessage(int choice) {

        if (choice == 1) {
            return "Message successfully sent.";
        }

        else if (choice == 2) {
            return "Press 0 to delete the message.";
        }

        else if (choice == 3) {
            return storeMessage();
        }

        else {
            return "Invalid option.";
        }
    }

    // Print message details
    public String printMessages() {

        return
                "Message ID: " + messageID +
                        "\nMessage Hash: " + messageHash +
                        "\nRecipient: " + recipient +
                        "\nMessage: " + message;
    }

    // Return total messages
    public static int returnTotalMessages() {
        return totalMessages;
    }

    public String storeMessage() {

        String json =
                "{\n" +
                        "  \"messageID\": \"" + messageID + "\",\n" +
                        "  \"messageHash\": \"" + messageHash + "\",\n" +
                        "  \"recipient\": \"" + recipient + "\",\n" +
                        "  \"message\": \"" + message + "\"\n" +
                        "}";

        try {
            FileWriter writer = new FileWriter("src/storedMessages.json", true);
            writer.write(json + "\n");
            writer.close();

            return "Message successfully stored.";
        } catch (IOException e) {
            return "Message could not be stored.";
        }
    }

    // Getters
    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }
}
