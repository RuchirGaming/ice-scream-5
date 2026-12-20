package com.inmobi.media;

import android.content.ContentValues;

/* JADX INFO: compiled from: TelemetryEvent.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gt {
    int a;
    String b;
    long c;
    String d;

    public gt(String str) {
        this.b = str;
        this.d = null;
        this.c = System.currentTimeMillis();
    }

    private gt(String str, String str2) {
        this.b = str;
        this.d = str2;
        this.c = System.currentTimeMillis();
    }

    public final String a() {
        String str = this.d;
        return str == null ? "" : str;
    }

    public String toString() {
        return this.b + " ";
    }

    public static gt a(ContentValues contentValues) {
        String asString = contentValues.getAsString("eventType");
        String asString2 = contentValues.getAsString("payload");
        long jLongValue = Long.valueOf(contentValues.getAsString("ts")).longValue();
        gt gtVar = new gt(asString, asString2);
        gtVar.c = jLongValue;
        gtVar.a = contentValues.getAsInteger("id").intValue();
        return gtVar;
    }
}
