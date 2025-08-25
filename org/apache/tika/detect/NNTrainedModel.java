package org.apache.tika.detect;

import java.lang.reflect.Array;

public class NNTrainedModel extends TrainedModel {
    private final float[][] Theta1;
    private final float[][] Theta2;
    private final int numOfHidden;
    private final int numOfInputs;
    private final int numOfOutputs;

    public NNTrainedModel(int v, int v1, int v2, float[] arr_f) {
        this.numOfInputs = v;
        this.numOfHidden = v1;
        this.numOfOutputs = v2;
        Class class0 = Float.TYPE;
        this.Theta1 = (float[][])Array.newInstance(class0, new int[]{v1, v + 1});
        this.Theta2 = (float[][])Array.newInstance(class0, new int[]{v2, v1 + 1});
        this.populateThetas(arr_f);
    }

    private void populateThetas(float[] arr_f) {
        int v1 = 0;
        for(int v = 0; v < this.Theta1[0].length; ++v) {
            for(int v2 = 0; v2 < this.Theta1.length; ++v2) {
                this.Theta1[v2][v] = arr_f[v1];
                ++v1;
            }
        }
        for(int v3 = 0; v3 < this.Theta2[0].length; ++v3) {
            for(int v4 = 0; v4 < this.Theta2.length; ++v4) {
                this.Theta2[v4][v3] = arr_f[v1];
                ++v1;
            }
        }
    }

    @Override  // org.apache.tika.detect.TrainedModel
    public double predict(double[] arr_f) {
        return 0.0;
    }

    @Override  // org.apache.tika.detect.TrainedModel
    public float predict(float[] arr_f) {
        int v = this.Theta1[0].length;
        float[] arr_f1 = new float[this.Theta1.length + 1];
        arr_f1[0] = 1.0f;
        int v1 = 0;
        while(true) {
            double f = 0.0;
            if(v1 >= this.Theta1.length) {
                break;
            }
            for(int v2 = 0; v2 < v; ++v2) {
                f += (double)(this.Theta1[v1][v2] * arr_f[v2]);
            }
            ++v1;
            arr_f1[v1] = (float)(1.0 / (Math.exp(-f) + 1.0));
        }
        int v3 = this.Theta2[0].length;
        float[] arr_f2 = new float[this.Theta2.length];
        for(int v4 = 0; v4 < this.Theta2.length; ++v4) {
            double f1 = 0.0;
            for(int v5 = 0; v5 < v3; ++v5) {
                f1 += (double)(this.Theta2[v4][v5] * arr_f1[v5]);
            }
            arr_f2[v4] = (float)(1.0 / (Math.exp(-f1) + 1.0));
        }
        return arr_f2[0];
    }
}

