package com.inmobi.media;

import android.content.ContentValues;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CrashDao.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fr extends fv {
    private static final String a = fr.class.getSimpleName();

    public fr() {
        go goVarA = go.a();
        goVarA.a("crash", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, componentType TEXT NOT NULL, eventId TEXT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, ts TEXT NOT NULL)");
        goVarA.b();
    }

    public static void a(fs fsVar) {
        go goVarA = go.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("eventId", fsVar.b);
        contentValues.put("componentType", fsVar.d);
        contentValues.put("eventType", fsVar.c);
        contentValues.put("payload", fsVar.a());
        contentValues.put("ts", String.valueOf(fsVar.e));
        goVarA.a("crash", contentValues);
        goVarA.b();
    }

    public static List<fs> a(int i) {
        go goVarA = go.a();
        List<ContentValues> listA = goVarA.a("crash", null, null, null, null, null, "ts ASC", String.valueOf(i));
        ArrayList arrayList = new ArrayList();
        goVarA.b();
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(fs.a(it.next()));
        }
        return arrayList;
    }

    @Override // com.inmobi.media.fv
    public final boolean a(long j) {
        List<fs> listA = a(1);
        return listA.size() > 0 && TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - listA.get(0).e) > j;
    }

    @Override // com.inmobi.media.fv
    public final boolean a(long j, long j2) {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) + j;
        List<fs> listA = a(1);
        return listA.size() > 0 && seconds - TimeUnit.MILLISECONDS.toSeconds(listA.get(0).e) >= j2;
    }

    @Override // com.inmobi.media.fv
    public final int a() {
        go goVarA = go.a();
        int iA = goVarA.a("crash");
        goVarA.b();
        return iA;
    }

    @Override // com.inmobi.media.fv
    public final void b(long j) {
        go goVarA = go.a();
        goVarA.a("crash", "ts<?", new String[]{String.valueOf(System.currentTimeMillis() - (j * 1000))});
        goVarA.b();
    }

    @Override // com.inmobi.media.fv
    public final void a(List<Integer> list) {
        if (list.isEmpty()) {
            return;
        }
        go goVarA = go.a();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size() - 1; i++) {
            sb.append(list.get(i));
            sb.append(",");
        }
        sb.append(String.valueOf(list.get(list.size() - 1)));
        goVarA.a("crash", "id IN (" + ((Object) sb) + ")", null);
        goVarA.b();
    }

    public static void b() {
        go goVarA = go.a();
        List<ContentValues> listA = goVarA.a("crash", null, null, null, null, null, "ts ASC", "1");
        if (!listA.isEmpty()) {
            goVarA.a("crash", "id IN (" + listA.get(0).getAsString("id") + ")", null);
        }
        goVarA.b();
    }

    @Override // com.inmobi.media.fv
    public final void c(long j) {
        Context contextC = gu.c();
        if (contextC != null) {
            gp.a(contextC, "batch_processing_info").a("crash_last_batch_process", j);
        }
    }

    @Override // com.inmobi.media.fv
    public final long c() {
        Context contextC = gu.c();
        if (contextC != null) {
            return gp.a(contextC, "batch_processing_info").b("crash_last_batch_process", -1L);
        }
        return -1L;
    }
}
