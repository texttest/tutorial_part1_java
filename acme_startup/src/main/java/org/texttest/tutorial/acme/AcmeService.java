package org.texttest.tutorial.acme;

import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import java.util.logging.StreamHandler;

/**
 * Starts the Acme Service, logging its progress to standard output.
 */
public class AcmeService {

    private static final Logger LOGGER = Logger.getLogger(AcmeService.class.getName());

    public static void main(String[] args) throws InterruptedException {
        initLogging();

        LOGGER.info("Initializing Acme Service ...");
        Thread.sleep(250);
        LOGGER.info("Setting up x y and z");
        Thread.sleep(250);
        LOGGER.info("Running self checks");
        Thread.sleep(100);
        LOGGER.info("Acme Service Started! process_id=" + ProcessHandle.current().pid());
        LOGGER.info("Ready to accept connections");
    }

    /**
     * Logs each message to standard output, after the time it was logged,
     * e.g. "2022-08-04 14:32:56,920 Running self checks".
     */
    private static void initLogging() {
        Formatter formatter = new Formatter() {
            @Override
            public String format(LogRecord logRecord) {
                return String.format("%1$tF %1$tT,%1$tL %2$s%n", logRecord.getMillis(), formatMessage(logRecord));
            }
        };
        StreamHandler handler = new StreamHandler(System.out, formatter) {
            @Override
            public synchronized void publish(LogRecord logRecord) {
                super.publish(logRecord);
                flush();
            }
        };
        handler.setLevel(Level.INFO);
        LOGGER.setUseParentHandlers(false);
        LOGGER.setLevel(Level.INFO);
        LOGGER.addHandler(handler);
    }
}
