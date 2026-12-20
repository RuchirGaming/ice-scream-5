package com.inmobi.media;

import android.content.ContentValues;
import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: compiled from: AssetDao.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class as {
    private static final String b = as.class.getSimpleName();
    public static final String[] a = {"id", "pending_attempts", "url", "disk_uri", "ts", "created_ts", "ttl", "soft_ttl"};

    /* JADX INFO: compiled from: AssetDao.java */
    static class a {
        static final as a = new as(0);
    }

    /* synthetic */ as(byte b2) {
        this();
    }

    public static as a() {
        return a.a;
    }

    private as() {
        go goVarA = go.a();
        goVarA.a("asset", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, disk_uri TEXT, ts TEXT NOT NULL, created_ts TEXT NOT NULL, ttl TEXT NOT NULL, soft_ttl TEXT NOT NULL)");
        goVarA.b();
    }

    public final synchronized void a(aj ajVar) {
        if (b(ajVar) <= 0) {
            ContentValues contentValuesD = d(ajVar);
            go goVarA = go.a();
            goVarA.a("asset", contentValuesD);
            goVarA.b();
        }
    }

    static aj b() throws Throwable {
        List<ContentValues> listA = go.a().a("asset", a, null, null, null, null, "ts ASC ", null);
        if (listA.size() == 0) {
            return null;
        }
        return a(listA.get(0));
    }

    static List<aj> c() {
        ArrayList<aj> arrayList = new ArrayList();
        go goVarA = go.a();
        Iterator<ContentValues> it = goVarA.a("asset", a, null, null, null, null, "ts ASC ", null).iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        goVarA.b();
        ArrayList arrayList2 = new ArrayList();
        for (aj ajVar : arrayList) {
            if (!ajVar.a()) {
                arrayList2.add(ajVar);
            }
        }
        return arrayList2;
    }

    static List<aj> d() throws Throwable {
        ArrayList arrayList = new ArrayList();
        go goVarA = go.a();
        if (goVarA.a("asset") == 0) {
            return arrayList;
        }
        List<ContentValues> listA = goVarA.a("asset", a, "disk_uri IS NOT NULL", null, null, null, "created_ts DESC ", null);
        goVarA.b();
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public static String e() throws Throwable {
        List<aj> listD = d();
        if (listD.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<aj> it = listD.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(URLEncoder.encode(it.next().d, C.UTF8_NAME));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return jSONArray.toString();
    }

    static aj a(String str) throws Throwable {
        go goVarA = go.a();
        List<ContentValues> listA = goVarA.a("asset", a, "url=? ", new String[]{str}, null, null, "created_ts DESC ", "1");
        goVarA.b();
        if (listA.isEmpty()) {
            return null;
        }
        return a(listA.get(0));
    }

    public static List<String> f() throws Throwable {
        ArrayList arrayList = new ArrayList();
        go goVarA = go.a();
        if (goVarA.a("asset") == 0) {
            return arrayList;
        }
        List<ContentValues> listA = goVarA.a("asset", new String[]{"url"}, null, null, null, null, "created_ts DESC ", null);
        goVarA.b();
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAsString("url"));
        }
        return arrayList;
    }

    public static aj b(String str) throws Throwable {
        go goVarA = go.a();
        List<ContentValues> listA = goVarA.a("asset", a, "url=? ", new String[]{str}, null, null, "created_ts DESC ", "1");
        goVarA.b();
        if (listA.isEmpty()) {
            return null;
        }
        return a(listA.get(0));
    }

    public static int b(aj ajVar) {
        go goVarA = go.a();
        int iB = goVarA.b("asset", d(ajVar), "url = ?", new String[]{String.valueOf(ajVar.d)});
        goVarA.b();
        return iB;
    }

    public static void c(aj ajVar) {
        go goVarA = go.a();
        goVarA.a("asset", "id = ?", new String[]{String.valueOf(ajVar.b)});
        goVarA.b();
    }

    public static aj a(ContentValues contentValues) {
        return new aj(contentValues.getAsInteger("id").intValue(), contentValues.getAsString("url"), contentValues.getAsString("disk_uri"), contentValues.getAsInteger("pending_attempts").intValue(), Long.valueOf(contentValues.getAsString("ts")).longValue(), Long.valueOf(contentValues.getAsString("created_ts")).longValue(), Long.valueOf(contentValues.getAsString("ttl")).longValue(), Long.valueOf(contentValues.getAsString("soft_ttl")).longValue());
    }

    private static ContentValues d(aj ajVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(ajVar.b));
        contentValues.put("url", ajVar.d);
        contentValues.put("disk_uri", ajVar.e);
        contentValues.put("pending_attempts", Integer.valueOf(ajVar.c));
        contentValues.put("ts", Long.toString(ajVar.f));
        contentValues.put("created_ts", Long.toString(ajVar.g));
        contentValues.put("ttl", Long.toString(ajVar.h));
        contentValues.put("soft_ttl", Long.toString(ajVar.i));
        return contentValues;
    }
}
