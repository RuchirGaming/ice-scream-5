package com.pgl.a.a;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class a {
    public static int a = 255;

    public static String a() {
        int i = a;
        if (i != 2) {
            return i != 3 ? "" : "https://bds-va.byteoversea.com";
        }
        return "https://bds-sg.byteoversea.com";
    }

    public static synchronized void a(int i) {
        a = i;
    }

    public static String b() {
        int i = a;
        if (i != 2) {
            return i != 3 ? "" : "https://sdfp-va.byteoversea.com";
        }
        return "https://sdfp-sg.byteoversea.com";
    }
}
