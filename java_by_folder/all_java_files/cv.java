package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cv extends da {
    private float duration;
    private float eK;

    protected cv(String str, String str2) {
        super(str, str2);
        this.duration = -1.0f;
        this.eK = 0.0f;
    }

    public static cv H(String str) {
        return new cv("mrcStat", str);
    }

    public float cs() {
        return this.eK;
    }

    public float getDuration() {
        return this.duration;
    }

    public void k(float f) {
        this.eK = f;
    }

    public void setDuration(float f) {
        this.duration = f;
    }
}
