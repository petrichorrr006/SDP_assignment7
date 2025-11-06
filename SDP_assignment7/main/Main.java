package SDP_assignment7.main;

import SDP_assignment7.concrete.ChatRoom;
import SDP_assignment7.concrete.User;

public class Main {
    public static void main(String[] args) {
        ChatRoom chatRoom = new ChatRoom();

        User student1 = new User("Student1");
        User student2 = new User("Student2");
        User teacher = new User("Teacher");

        chatRoom.addObserver(student1);
        chatRoom.addObserver(student2);
        chatRoom.addObserver(teacher);

        chatRoom.sendMessage("Hello, everyone!");
        chatRoom.sendMessage("Don't forget our meeting at 3 PM.");

        chatRoom.removeObserver(student2);
        chatRoom.sendMessage("Student2 has left the chat.");
    }
}

