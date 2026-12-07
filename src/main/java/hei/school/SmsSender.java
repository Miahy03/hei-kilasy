package hei.school;

/**
 * Port for sending a text message to a student.
 *
 * <p>The grading code only depends on this interface. A real provider
 * (Twilio, Vonage, WhatsApp, ...) can be plugged in later by providing
 * another implementation, without touching the grading code.</p>
 */
public interface SmsSender {

    /**
     * Sends a text message.
     *
     * @param phoneNumber recipient number, as stored on the student profile
     * @param message     message body
     * @throws RuntimeException when the provider fails to send the message
     */
    void send(String phoneNumber, String message);
}
