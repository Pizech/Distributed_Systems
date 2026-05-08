import java.util.ArrayList;

public class ChatSystem {
    private ArrayList<User> users;
    private ArrayList<Message> messages;

    public ChatSystem() {
        users = new ArrayList<>();
        messages = new ArrayList<>();
    }

    public void addUser(String name, boolean isAdmin) {
        // Prevent duplicate names
        if (getUserByName(name) != null) {
            System.out.println("User already exists!");
            return;
        }

        if (isAdmin) {
            users.add(new Admin(name));
            System.out.println("Admin '" + name + "' created.");
        } else {
            users.add(new User(name));
            System.out.println("User '" + name + "' created.");
        }
    }

    public User getUserByName(String name) {
        for (User u : users) {
            if (u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }

    public void sendMessage(String senderName, String receiverName, String content) {
        User sender = getUserByName(senderName);
        User receiver = getUserByName(receiverName);

        if (sender == null || receiver == null) {
            System.out.println("Error: Sender or receiver does not exist.");
            return;
        }

        messages.add(new Message(sender, receiver, content));
        System.out.println("Message sent successfully!");
    }

    // Small Challenge Requirement: Broadcast Message
    public void broadcastMessage(String adminName, String content) {
        User sender = getUserByName(adminName);
        
        if (sender == null) {
            System.out.println("Error: User does not exist.");
            return;
        }
        
        if (!(sender instanceof Admin)) {
            System.out.println("Error: Only Admins can broadcast messages.");
            return;
        }

        int count = 0;
        for (User receiver : users) {
            if (!receiver.getName().equals(sender.getName())) {
                messages.add(new Message(sender, receiver, content));
                count++;
            }
        }
        System.out.println("Broadcast sent to " + count + " users.");
    }

    public void viewMessages(String userName) {
        User user = getUserByName(userName);
        if (user == null) {
            System.out.println("Error: User does not exist.");
            return;
        }

        System.out.println("\n" + user.getName() + " received:");
        boolean hasMessages = false;
        
        for (Message m : messages) {
            if (m.getReceiver().getName().equals(user.getName())) {
                m.display();
                hasMessages = true;
            }
        }

        if (!hasMessages) {
            System.out.println("(No messages)");
        }
    }
}
