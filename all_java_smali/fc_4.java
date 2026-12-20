package com.inmobi.media;

import android.content.ContentValues;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigDao.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fc {
    private static final String a = fc.class.getSimpleName();
    private static final String[] b = {"account_id", "config_value", "config_type", "update_ts"};

    private static String[] d(String str, String str2) {
        return new String[]{str2, str};
    }

    private static fa a(ContentValues contentValues) throws JSONException {
        String asString = contentValues.getAsString("config_value");
        if (asString == null) {
            return null;
        }
        return fa.a(contentValues.getAsString("config_type"), new JSONObject(asString), contentValues.getAsString("account_id"));
    }

    public fc() {
        go goVarA = go.a();
        goVarA.a("config_db", "(account_id TEXT NOT NULL,config_value TEXT NOT NULL,config_type TEXT NOT NULL,update_ts INTEGER DEFAULT 0,UNIQUE(account_id,config_type))");
        goVarA.b();
    }

    public static void a(fa faVar) {
        try {
            if (faVar.g() == null) {
                return;
            }
            go goVarA = go.a();
            ContentValues contentValues = new ContentValues();
            contentValues.put("account_id", faVar.g());
            JSONObject jSONObjectC = faVar.c();
            if (jSONObjectC == null) {
                jSONObjectC = new JSONObject();
            }
            contentValues.put("config_value", jSONObjectC.toString());
            contentValues.put("config_type", faVar.b());
            contentValues.put("update_ts", Long.valueOf(System.currentTimeMillis()));
            goVarA.a("config_db", contentValues, "account_id=? AND config_type=?", d(faVar.b(), faVar.g()));
            goVarA.b();
        } catch (Exception unused) {
        }
    }

    public static fa a(String str, String str2) throws Throwable {
        fa faVarA;
        try {
            go goVarA = go.a();
            List<ContentValues> listA = goVarA.a("config_db", b, "account_id=? AND config_type=?", d(str, str2), null, null, null, null);
            faVarA = !listA.isEmpty() ? a(listA.get(0)) : null;
            try {
                goVarA.b();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            faVarA = null;
        }
        return faVarA == null ? fa.a(str, null) : faVarA;
    }

    public static LinkedList<fa> a() throws Throwable {
        LinkedList<fa> linkedList = new LinkedList<>();
        try {
            go goVarA = go.a();
            List<ContentValues> listA = goVarA.a("config_db", b, null, null, null, null, null, null);
            if (!listA.isEmpty()) {
                Iterator<ContentValues> it = listA.iterator();
                while (it.hasNext()) {
                    linkedList.add(a(it.next()));
                }
            }
            goVarA.b();
        } catch (Exception unused) {
        }
        return linkedList;
    }

    public static boolean b(String str, String str2) {
        try {
            go goVarA = go.a();
            int iB = goVarA.b("config_db", "account_id=? AND config_type=?", d(str, str2));
            goVarA.b();
            return iB <= 0;
        } catch (Exception unused) {
            return true;
        }
    }

    public static long c(String str, String str2) throws Throwable {
        long jLongValue = 0;
        try {
            go goVarA = go.a();
            List<ContentValues> listA = goVarA.a("config_db", b, "account_id=? AND config_type=?", d(str, str2), null, null, null, null);
            jLongValue = listA.isEmpty() ? 0L : listA.get(0).getAsLong("update_ts").longValue();
            goVarA.b();
        } catch (Exception unused) {
        }
        return jLongValue;
    }

    public static void a(String str, String str2, long j) {
        try {
            go goVarA = go.a();
            ContentValues contentValues = new ContentValues();
            contentValues.put("update_ts", Long.valueOf(j));
            goVarA.b("config_db", contentValues, "account_id=? AND config_type=?", d(str, str2));
            goVarA.b();
        } catch (Exception unused) {
        }
    }
}
