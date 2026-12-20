package com.inmobi.media;

import android.content.ContentValues;
import android.util.Log;
import com.tapjoy.TJAdUnitConstants;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CrashEvent.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fs {
    private static final String g = fs.class.getSimpleName();
    int a;
    String b;
    String c;
    String d;
    long e;
    protected String f;

    public fs(Thread thread, Throwable th) {
        this("crashReporting", "CrashEvent");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", th.getClass().getSimpleName());
            jSONObject.put(TJAdUnitConstants.String.MESSAGE, th.getMessage());
            jSONObject.put("stack", Log.getStackTraceString(th));
            jSONObject.put("thread", thread.getName());
            this.f = jSONObject.toString();
        } catch (JSONException unused) {
        }
    }

    public fs(String str, String str2) {
        this.b = UUID.randomUUID().toString();
        this.d = str;
        this.c = str2;
        this.f = null;
        this.e = System.currentTimeMillis();
    }

    private fs(String str, String str2, String str3, String str4) {
        this.b = str;
        this.d = str2;
        this.c = str3;
        this.f = str4;
        this.e = System.currentTimeMillis();
    }

    public final String a() {
        String str = this.f;
        return str == null ? "" : str;
    }

    public String toString() {
        return this.c + "@" + this.d + " ";
    }

    public static fs a(ContentValues contentValues) {
        String asString = contentValues.getAsString("eventId");
        String asString2 = contentValues.getAsString("eventType");
        String asString3 = contentValues.getAsString("componentType");
        String asString4 = contentValues.getAsString("payload");
        long jLongValue = Long.valueOf(contentValues.getAsString("ts")).longValue();
        fs fsVar = new fs(asString, asString3, asString2, asString4);
        fsVar.e = jLongValue;
        fsVar.a = contentValues.getAsInteger("id").intValue();
        return fsVar;
    }
}
