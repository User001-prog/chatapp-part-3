/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package MessageTest;

import com.mycompany.chatapppart2.Message;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @Test
    public void testSentMessagesArrayPopulated() {
        Message.sentMessages.clear();
        Message m1 = new Message("+27834557896", "Did you get the cake?", "Sent");
        Message m4 = new Message("0838884567", "It is dinner time !", "Sent");
        assertTrue(Message.sentMessages.contains(m1));
        assertTrue(Message.sentMessages.contains(m4));
    }

    @Test
    public void testLongestMessage() {
        Message m2 = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored");
        Message.displayLongestStoredMessage(); // Just checks it runs
    }

    @Test
    public void testSearchByRecipient() {
        Message.searchByRecipient("+27838884567");
    }
}