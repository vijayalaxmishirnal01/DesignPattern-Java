package designpatterns.mediator;

public class MainDemo {

public static void main(String[] args) {
	
       ChatroomMediator chatroom = new ChatroomMediator();

       User user1 = new User("Alice", chatroom);
       User user2 = new User("Bob", chatroom);
       User user3 = new User("Charlie", chatroom);

       chatroom.addUser(user1);
       chatroom.addUser(user2);
       chatroom.addUser(user3);

       user1.send("Hello everyone!");
       user2.send("Hi, how are you?");
       user3.send("Good morning!");
   }
}

