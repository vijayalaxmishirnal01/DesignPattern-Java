package designpatterns.mediator;

import java.util.ArrayList;
import java.util.List;

public class ChatroomMediator implements Mediator {
   private List<User> users;

   public ChatroomMediator() {
       users = new ArrayList<>();
   }

   @Override
   public void addUser(User user) {
       this.users.add(user);
   }

   @Override
   public void sendMessage(String message, User user) {
       // Forward message to all other users
       for (User u : users) {
           // Skip the sender
           if (u != user) {
               u.receive(message);
           }
       }
   }
}

