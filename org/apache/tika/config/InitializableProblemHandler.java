package org.apache.tika.config;

import org.apache.tika.exception.TikaConfigException;
import q3.d;

public interface InitializableProblemHandler {
    public static final InitializableProblemHandler DEFAULT;
    public static final InitializableProblemHandler IGNORE;
    public static final InitializableProblemHandler INFO;
    public static final InitializableProblemHandler THROW;
    public static final InitializableProblemHandler WARN;

    static {
        InitializableProblemHandler.IGNORE = new InitializableProblemHandler() {
            @Override  // org.apache.tika.config.InitializableProblemHandler
            public void handleInitializableProblem(String s, String s1) {
            }

            @Override
            public String toString() {
                return "IGNORE";
            }
        };
        InitializableProblemHandler.INFO = new InitializableProblemHandler() {
            @Override  // org.apache.tika.config.InitializableProblemHandler
            public void handleInitializableProblem(String s, String s1) {
                d.c(s).r(s1);
            }

            @Override
            public String toString() {
                return "INFO";
            }
        };
        org.apache.tika.config.InitializableProblemHandler.3 initializableProblemHandler$30 = new InitializableProblemHandler() {
            @Override  // org.apache.tika.config.InitializableProblemHandler
            public void handleInitializableProblem(String s, String s1) {
                d.c(s).t(s1);
            }

            @Override
            public String toString() {
                return "WARN";
            }
        };
        InitializableProblemHandler.WARN = initializableProblemHandler$30;
        InitializableProblemHandler.THROW = new InitializableProblemHandler() {
            @Override  // org.apache.tika.config.InitializableProblemHandler
            public void handleInitializableProblem(String s, String s1) {
                throw new TikaConfigException(s1);
            }

            @Override
            public String toString() {
                return "THROW";
            }
        };
        InitializableProblemHandler.DEFAULT = initializableProblemHandler$30;
    }

    void handleInitializableProblem(String arg1, String arg2);
}

