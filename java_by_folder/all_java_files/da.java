package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class da extends cy {
    private float eM;
    private int eT;
    private float value;

    da(String str, String str2) {
        super(str, str2);
        this.value = -1.0f;
        this.eM = -1.0f;
    }

    public int cD() {
        return this.eT;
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

    public void u(int i) {
        this.eT = i;
    }
}
