package hei.school;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Simulated SMS provider used until a real provider is chosen.
 * The message is written to the application logs.
 */
@Component
public class LogSmsSender implements SmsSender {

    private static final Logger log = LoggerFactory.getLogger(LogSmsSender.class);

    @Override
    public void send(String phoneNumber, String message) {
        log.info("[SMS] {} : {}", phoneNumber, message);
    }
}
