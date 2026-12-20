package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cx extends cy {
    private float eM;
    private float value;

    private cx(String str) {
        super("playheadReachedValue", str);
        this.value = -1.0f;
        this.eM = -1.0f;
    }

    public static cx J(String str) {
        return new cx(str);
    }

    public float cu() {
        return this.value;
    }

    public float cv() {
        return this.eM;
    }

    public void l(float f) {
        this.value = f;
    }

    public void m(float f) {
        this.eM = f;
    }

    public String toString() {
        return "ProgressStat{value=" + this.value + ", pvalue=" + this.eM + '}';
    }
}
