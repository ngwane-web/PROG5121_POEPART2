import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Message {

    private String messageID;
    private int msgNumber;
    private String recipientCell;
    private String textContent;
    private String messageHash;

    public Message(int msgNumber, String recipientCell, String textContent) {
        this.msgNumber = msgNumber;
        this.recipientCell = recipientCell;
        this.textContent = textContent;
        this.messageID = generateRandomID();
        this.messageHash = createMessageHash();
    }

    private String generateRandomID() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
    }

    public String checkMessageLength() {
        if (textContent.length() <= 250) {
            return "Message ready to send.";
        } else {
            int extra = textContent.length() - 250;
            return "Message exceeds 250 characters by " + extra + "; please reduce the size.";
        }
    }

    public boolean checkMessageID() {
        return messageID != null && messageID.length() == 10;
    }

    public String checkRecipientCell() {
        if ((recipientCell.startsWith("+27") && recipientCell.length() == 12) || 
            (recipientCell.startsWith("0") && recipientCell.length() == 10)) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    public String createMessageHash() {
        String idPart = (messageID != null && messageID.length() >= 2) ? messageID.substring(0, 2) : "00";
        String cleanText = textContent.trim();
        String firstWord = "";
        String lastWord = "";
        
        if (!cleanText.isEmpty()) {
            String[] words = cleanText.split("\\s+");
            firstWord = words[0].replaceAll("[^a-zA-Z]", "");
            lastWord = words[words.length - 1].replaceAll("[^a-zA-Z]", "");
        }
        
        return (idPart + ":" + msgNumber + ":" + firstWord + lastWord).toUpperCase();
    }

    public String SentMessage(int choice) {
        if (choice == 1) {
            return "Message successfully sent.";
        } else if (choice == 2) {
            return "Press 0 to delete the message.";
        } else if (choice == 3) {
            storeMessage();
            return "Message successfully stored.";
        }
        return "Invalid action selected.";
    }

    public String printMessages() {
        return "Message ID: " + messageID + "\nHash: " + messageHash;
    }

    public int returnTotalMessagess() {
        return this.msgNumber;
    }

    public void storeMessage() {
        String jsonFileName = "messages_archive.json";
        String safeText = textContent.replace("\"", "\\\"");
        String jsonRecord = "{\n" +
                "  \"messageID\": \"" + messageID + "\",\n" +
                "  \"msgNumber\": " + msgNumber + ",\n" +
                "  \"recipientCell\": \"" + recipientCell + "\",\n" +
                "  \"message\": \"" + safeText + "\",\n" +
                "  \"messageHash\": \"" + messageHash + "\"\n" +
                "}\n";

        try (FileWriter writer = new FileWriter(jsonFileName, true)) {
            writer.write(jsonRecord);
        } catch (IOException e) {
            System.out.println("Failed to save JSON.");
        }
    }

    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
}