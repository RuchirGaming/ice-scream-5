package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bw extends cv {
    private int eh;
    private int ei;

    private bw(String str) {
        super("playheadViewabilityValue", str);
    }

    public static bw t(String str) {
        return new bw(str);
    }

    public int bB() {
        return this.eh;
    }

    public int bC() {
        return this.ei;
    }

    public void o(int i) {
        this.eh = i;
    }

    public void p(int i) {
        this.ei = i;
    }
}
