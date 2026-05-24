import java.util.Scanner;

public class LoginSystem {

    static Scanner sc = new Scanner(System.in);

    public static boolean validateUser(String uName) {
        return uName.contains("_") && uName.length() <= 5;
    }
    public static boolean checkPass(String pword) {
        return pword.matches("^(?=.*[A-Z])(?=.*\\d).{8,}$");
    }

    public static boolean isPhoneValid(String cell) {
        return cell.matches("^\\+27\\d{9}$");
    }

    public static boolean doRegistration(String uName, String pword) {
        if (!validateUser(uName)) {
            System.out.println("Error: Username needs an '_' and can't be longer than 5 characters.");
            return false;
        }
        if (!checkPass(pword)) {
            System.out.println("Error: Password needs 8+ chars, a number, and a capital letter.");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.print("Enter max number of messages allowed for this session: ");
        int maxMessages = sc.nextInt();
        sc.nextLine(); // Clear scanner buffer

        Message[] messageArchive = new Message[maxMessages];
        int totalMessagesSaved = 0; 
        
        String currentUser = "";
        String currentPass = "";

        // -------- REGISTRATION --------
        while (true) {
            System.out.print("Register Username: ");
            String user = sc.nextLine();

            System.out.print("Register Password: ");
            String pass = sc.nextLine();

            if (doRegistration(user, pass)) {
                System.out.println("Success! You are registered.");
                currentUser = user;
                currentPass = pass;
                break;
            }
            System.out.println("Please try again.\n");
        }

        // -------- PHONE --------
        while (true) {
            System.out.print("Enter your phone number (start with +27): ");
            String phoneNum = sc.nextLine();

            if (isPhoneValid(phoneNum)) {
                System.out.println("Phone saved.");
                break;
            }
            System.out.println("That phone number is invalid.");
        }

        // -------- LOGIN --------
        System.out.println("\n--- Login Page ---");
        while (true) {
            System.out.print("Username: ");
            String loginUName = sc.nextLine();

            System.out.print("Password: ");
            String loginPword = sc.nextLine();

            if (loginUName.equals(currentUser) && loginPword.equals(currentPass)) {
                System.out.println("\nWelcome to Quick chat");
                break;
            } else {
                System.out.println("Incorrect credentials, try again.");
            }
        }

        // -------- MAIN INTERFACE LOOP --------
        while (true) {
            System.out.println("\nMenu Options:");
            System.out.println("1. Send messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. Quit");
            System.out.print("Choose an option: ");
            
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                if (totalMessagesSaved >= maxMessages) {
                    System.out.println("Limit reached. You can only send " + maxMessages + " messages.");
                    continue;
                }

                System.out.println("\n--- Compose Message (" + (totalMessagesSaved + 1) + "/" + maxMessages + ") ---");
                
                System.out.print("Enter Recipient Mobile Number: ");
                String cell = sc.nextLine();
                
                System.out.print("Enter Message Content: ");
                String content = sc.nextLine();

                Message tempMsg = new Message(totalMessagesSaved, cell, content);

                String lengthCheckStatus = tempMsg.checkMessageLength();
                System.out.println(lengthCheckStatus);
                
                if (lengthCheckStatus.startsWith("Message exceeds")) {
                    System.out.println("Action Aborted. Please reduce character size.");
                    continue;
                }

                String cellCheckStatus = tempMsg.checkRecipientCell();
                System.out.println(cellCheckStatus);
                if (cellCheckStatus.contains("incorrectly formatted")) {
                    System.out.println("Action Aborted. Check recipient specs.");
                    continue;
                }

                System.out.println("Message ID generated: " + tempMsg.getMessageID());
                System.out.println("Calculated Hash: " + tempMsg.getMessageHash());

                System.out.println("\nDelivery Actions:");
                System.out.println("1. Send Message");
                System.out.println("2. Disregard Message");
                System.out.println("3. Store Message to send later");
                System.out.print("Select handling mode: ");
                
                int actionChoice = sc.nextInt();
                sc.nextLine(); // clear stream

                String processFeedback = tempMsg.SentMessage(actionChoice);
                System.out.println(processFeedback);

                if (actionChoice == 1 || actionChoice == 3) {
                    messageArchive[totalMessagesSaved] = tempMsg;
                    totalMessagesSaved++;
                } else if (actionChoice == 2) {
                    System.out.println("Draft cleared.");
                }

            } else if (choice.equals("2")) {
                System.out.println("Coming Soon.");
                
            } else if (choice.equals("3")) {
                System.out.println("Exiting application. Goodbye!");
                break;
                
            } else {
                System.out.println("Invalid selection. Try again.");
            }
        }
    }
}