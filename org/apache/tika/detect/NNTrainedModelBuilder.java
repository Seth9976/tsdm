package org.apache.tika.detect;

import org.apache.tika.mime.MediaType;

public class NNTrainedModelBuilder {
    private int numOfHidden;
    private int numOfInputs;
    private int numOfOutputs;
    private float[] params;
    private MediaType type;

    public NNTrainedModel build() {
        return new NNTrainedModel(this.numOfInputs, this.numOfHidden, this.numOfOutputs, this.params);
    }

    public int getNumOfHidden() {
        return this.numOfHidden;
    }

    public int getNumOfInputs() {
        return this.numOfInputs;
    }

    public int getNumOfOutputs() {
        return this.numOfOutputs;
    }

    public float[] getParams() {
        return this.params;
    }

    public MediaType getType() {
        return this.type;
    }

    public void setNumOfHidden(int v) {
        this.numOfHidden = v;
    }

    public void setNumOfInputs(int v) {
        this.numOfInputs = v;
    }

    public void setNumOfOutputs(int v) {
        this.numOfOutputs = v;
    }

    public void setParams(float[] arr_f) {
        this.params = arr_f;
    }

    public void setType(MediaType mediaType0) {
        this.type = mediaType0;
    }
}

