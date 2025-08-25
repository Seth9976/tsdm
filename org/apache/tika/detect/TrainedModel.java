package org.apache.tika.detect;

public abstract class TrainedModel {
    public abstract double predict(double[] arg1);

    public abstract float predict(float[] arg1);
}

