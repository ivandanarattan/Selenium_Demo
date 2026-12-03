package com.GreenCart.framework.utils;

import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.appender.AbstractAppender;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.layout.PatternLayout;
import org.apache.logging.log4j.LogManager;

public class ThreadBufferAppender extends AbstractAppender {

    private static final String NAME = "ThreadBuffer";
    private static final ThreadLocal<StringBuilder> BUFFER = new ThreadLocal<>();

    private ThreadBufferAppender() {
        super(NAME, null,
                PatternLayout.newBuilder()
                        .withPattern("%d{HH:mm:ss} %-5level %logger{1} - %msg%n")
                        .build(),
                true, null);
    }

    /** Registers the appender with Log4j once. Safe to call more than once. */
    public static void install() {
        LoggerContext ctx = (LoggerContext) LogManager.getContext(false);
        Configuration config = ctx.getConfiguration();
        if (config.getAppender(NAME) != null) {
            return;
        }
        ThreadBufferAppender appender = new ThreadBufferAppender();
        appender.start();
        config.addAppender(appender);
        config.getRootLogger().addAppender(appender, null, null);
        ctx.updateLoggers();
    }

    /** Starts collecting log lines for the current thread. */
    public static void startCapture() {
        BUFFER.set(new StringBuilder());
    }

    /** Stops collecting for the current thread and returns what was captured. */
    public static String stopCapture() {
        StringBuilder sb = BUFFER.get();
        BUFFER.remove();
        return sb == null ? "" : sb.toString();
    }

    @Override
    public void append(LogEvent event) {
        StringBuilder sb = BUFFER.get();
        if (sb != null) {
            sb.append(getLayout().toSerializable(event).toString());
        }
    }
}