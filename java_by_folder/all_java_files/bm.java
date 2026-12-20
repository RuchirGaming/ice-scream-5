package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bm {
    private final int dc;
    private final String dd;

    private bm() {
        this.dc = -1;
        this.dd = "none";
    }

    private bm(String str, int i) {
        this.dd = str;
        this.dc = i;
    }

    public static bm aQ() {
        return new bm();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public static bm o(String str) {
        byte b;
        int iHashCode = str.hashCode();
        int i = 0;
        if (iHashCode != 3387192) {
            if (iHashCode != 729267099) {
                if (iHashCode == 1430647483 && str.equals("landscape")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (str.equals("portrait")) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (str.equals("none")) {
            b = 0;
        } else {
            b = -1;
        }
        if (b == 0) {
            i = -1;
        } else if (b == 1) {
            i = 1;
        } else if (b != 2) {
            return null;
        }
        return new bm(str, i);
    }

    public int aR() {
        return this.dc;
    }

    public String toString() {
        return this.dd;
    }
}
