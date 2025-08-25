package io.flutter.embedding.engine.mutatorsstack;

import android.graphics.Matrix;
import android.graphics.Path.Direction;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import g.a;
import java.util.ArrayList;
import java.util.List;
import z2.d;

@a
public class FlutterMutatorsStack {
    private List finalClippingPaths;
    private Matrix finalMatrix;
    private float finalOpacity;
    private List mutators;

    public FlutterMutatorsStack() {
        this.mutators = new ArrayList();
        this.finalMatrix = new Matrix();
        this.finalClippingPaths = new ArrayList();
        this.finalOpacity = 1.0f;
    }

    public List getFinalClippingPaths() {
        return this.finalClippingPaths;
    }

    public Matrix getFinalMatrix() {
        return this.finalMatrix;
    }

    public float getFinalOpacity() {
        return this.finalOpacity;
    }

    public List getMutators() {
        return this.mutators;
    }

    public void pushClipPath(Path path0) {
        d d0 = new d(26);
        this.mutators.add(d0);
        path0.transform(this.finalMatrix);
        this.finalClippingPaths.add(path0);
    }

    public void pushClipRRect(int v, int v1, int v2, int v3, float[] arr_f) {
        Rect rect0 = new Rect(v, v1, v2, v3);
        d d0 = new d(26);
        this.mutators.add(d0);
        Path path0 = new Path();
        path0.addRoundRect(new RectF(rect0), arr_f, Path.Direction.CCW);
        path0.transform(this.finalMatrix);
        this.finalClippingPaths.add(path0);
    }

    public void pushClipRect(int v, int v1, int v2, int v3) {
        Rect rect0 = new Rect(v, v1, v2, v3);
        d d0 = new d(26);
        this.mutators.add(d0);
        Path path0 = new Path();
        path0.addRect(new RectF(rect0), Path.Direction.CCW);
        path0.transform(this.finalMatrix);
        this.finalClippingPaths.add(path0);
    }

    public void pushOpacity(float f) {
        d d0 = new d(26);
        this.mutators.add(d0);
        this.finalOpacity *= f;
    }

    public void pushTransform(float[] arr_f) {
        Matrix matrix0 = new Matrix();
        matrix0.setValues(arr_f);
        d d0 = new d(26);
        this.mutators.add(d0);
        this.finalMatrix.preConcat(matrix0);
    }
}

