import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @Test
    public void testMessageLengthSuccess() {

        Message message = new Message(
                "+27718693002",
                "Hi Mike, can you join us for dinner tonight?");

        assertTrue(message.checkMessageID());
    }

    @Test
    public void testRecipientNumberSuccess() {

        Message message = new Message(
                "+27718693002",
                "Hello");

        assertEquals(
                "Cell phone number successfully captured.",
                message.checkRecipientCell());
    }

    @Test
    public void testRecipientNumberFail() {

        Message message = new Message(
                "0812345678",
                "Hello");

        assertEquals(
                "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                message.checkRecipientCell());
    }

    @Test
    public void testMessageHashCreated() {

        Message message = new Message(
                "+27718693002",
                "Hi Mike");

        assertNotNull(message.getMessageHash());
    }

    @Test
    public void testSendMessageOption() {

        Message message = new Message(
                "+27718693002",
                "Hello");

        assertEquals(
                "Message successfully sent.",
                message.SentMessage(1));
    }

    @Test
    public void testDisregardMessageOption() {

        Message message = new Message(
                "+27718693002",
                "Hello");

        assertEquals(
                "Press 0 to delete the message.",
                message.SentMessage(2));
    }

    @Test
    public void testStoreMessageOption() {

        Message message = new Message(
                "+27718693002",
                "Hello");

        assertEquals(
                "Message successfully stored.",
                message.SentMessage(3));
    }
}
