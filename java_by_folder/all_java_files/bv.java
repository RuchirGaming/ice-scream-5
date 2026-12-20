package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bv extends cy {
    private int eh;
    private int ei;
    private int ej;

    private bv(String str) {
        super("playheadTimerValue", str);
        this.ej = 1;
    }

    public static bv s(String str) {
        return new bv(str);
    }

    public int bB() {
        return this.eh;
    }

    public int bC() {
        return this.ei;
    }

    public int bD() {
        return this.ej;
    }

    public void o(int i) {
        this.eh = i;
    }

    public void p(int i) {
        this.ei = i;
    }

    public void q(int i) {
        this.ej = i;
    }
}
