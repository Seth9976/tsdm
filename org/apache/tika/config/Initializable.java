package org.apache.tika.config;

import java.util.Map;

public interface Initializable {
    void checkInitialization(InitializableProblemHandler arg1);

    void initialize(Map arg1);
}

