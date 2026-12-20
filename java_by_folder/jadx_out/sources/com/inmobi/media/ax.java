package com.inmobi.media;

import android.content.ContentValues;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ClickDao.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ax {
    private static final String b = ax.class.getSimpleName();
    static final String[] a = {"id", "pending_attempts", "url", "ping_in_webview", "follow_redirect", "ts", "created_ts", "track_extras"};

    ax() {
        go goVarA = go.a();
        goVarA.a(TJAdUnitConstants.String.CLICK, "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, ping_in_webview TEXT NOT NULL, follow_redirect TEXT NOT NULL, ts TEXT NOT NULL, track_extras TEXT, created_ts TEXT NOT NULL )");
        goVarA.b();
    }

    public static boolean a() {
        return go.a().a(TJAdUnitConstants.String.CLICK) == 0;
    }

    public final synchronized void a(aw awVar, int i) {
        ContentValues contentValuesB = b(awVar);
        go goVarA = go.a();
        if (goVarA.a(TJAdUnitConstants.String.CLICK) >= i) {
            a(a(goVarA.a(TJAdUnitConstants.String.CLICK, a, "ts= (SELECT MIN(ts) FROM click LIMIT 1)", null, null, null, null, null).get(0)));
        }
        goVarA.a(TJAdUnitConstants.String.CLICK, contentValuesB);
        goVarA.b();
    }

    public static void a(aw awVar) {
        go goVarA = go.a();
        goVarA.a(TJAdUnitConstants.String.CLICK, "id = ?", new String[]{String.valueOf(awVar.a)});
        goVarA.b();
    }

    static aw a(ContentValues contentValues) {
        int iIntValue = contentValues.getAsInteger("id").intValue();
        int iIntValue2 = contentValues.getAsInteger("pending_attempts").intValue();
        String asString = contentValues.getAsString("url");
        long jLongValue = Long.valueOf(contentValues.getAsString("ts")).longValue();
        long jLongValue2 = Long.valueOf(contentValues.getAsString("created_ts")).longValue();
        boolean zBooleanValue = Boolean.valueOf(contentValues.getAsString("follow_redirect")).booleanValue();
        boolean zBooleanValue2 = Boolean.valueOf(contentValues.getAsString("ping_in_webview")).booleanValue();
        String asString2 = contentValues.getAsString("track_extras");
        HashMap map = new HashMap();
        if (asString2 != null) {
            try {
                map.putAll(a(new JSONObject(asString2)));
            } catch (JSONException | Exception unused) {
            }
        }
        return new aw(iIntValue, asString, map, zBooleanValue, zBooleanValue2, iIntValue2, jLongValue, jLongValue2);
    }

    static ContentValues b(aw awVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(awVar.a));
        contentValues.put("url", awVar.b);
        contentValues.put("pending_attempts", Integer.valueOf(awVar.f));
        contentValues.put("ts", Long.toString(awVar.d));
        contentValues.put("created_ts", Long.toString(awVar.e));
        contentValues.put("follow_redirect", Boolean.toString(awVar.i));
        contentValues.put("ping_in_webview", Boolean.toString(awVar.h));
        if (awVar.c != null && awVar.c.size() > 0) {
            contentValues.put("track_extras", new JSONObject(awVar.c).toString());
        }
        return contentValues;
    }

    private static Map<String, String> a(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, (String) jSONObject.get(next));
        }
        return map;
    }
}
