package org.apache.tika.fork;

import java.io.DataInputStream;
import java.io.DataOutputStream;

public interface ForkResource {
    Throwable process(DataInputStream arg1, DataOutputStream arg2);
}

