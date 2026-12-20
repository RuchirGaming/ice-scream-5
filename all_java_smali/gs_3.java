package com.inmobi.media;

import android.content.ContentValues;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: TelemetryDao.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gs extends fv {
    private static final String a = gs.class.getSimpleName();

    public gs() {
        go goVarA = go.a();
        goVarA.a("telemetry", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, ts TEXT NOT NULL)");
        goVarA.b();
    }

    public static void a(gt gtVar) {
        go goVarA = go.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("eventType", gtVar.b);
        contentValues.put("payload", gtVar.a());
        contentValues.put("ts", String.valueOf(gtVar.c));
        goVarA.a("telemetry", contentValues);
        goVarA.b();
    }

    public static List<gt> a(int i) throws Throwable {
        go goVarA = go.a();
        List<ContentValues> listA = goVarA.a("telemetry", null, null, null, null, null, "ts ASC", String.valueOf(i));
        ArrayList arrayList = new ArrayList();
        goVarA.b();
        Iterator<ContentValues> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(gt.a(it.next()));
        }
        return arrayList;
    }

    @Override // com.inmobi.media.fv
    public final boolean a(long j) throws Throwable {
        List<gt> listA = a(1);
        return listA.size() > 0 && TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - listA.get(0).c) >= j;
    }

    @Override // com.inmobi.media.fv
    public final boolean a(long j, long j2) throws Throwable {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) + j;
        List<gt> listA = a(1);
        return listA.size() > 0 && seconds - TimeUnit.MILLISECONDS.toSeconds(listA.get(0).c) > j2;
    }

    @Override // com.inmobi.media.fv
    public final int a() {
        go goVarA = go.a();
        int iA = goVarA.a("telemetry");
        goVarA.b();
        return iA;
    }

    @Override // com.inmobi.media.fv
    public final void b(long j) {
        go goVarA = go.a();
        goVarA.a("telemetry", "ts<?", new String[]{String.valueOf(System.currentTimeMillis() - (j * 1000))});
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
        goVarA.a("telemetry", "id IN (" + ((Object) sb) + ")", null);
        goVarA.b();
    }

    @Override // com.inmobi.media.fv
    public final void c(long j) {
        Context contextC = gu.c();
        if (contextC != null) {
            gp.a(contextC, "batch_processing_info").a("telemetry_last_batch_process", j);
        }
    }

    @Override // com.inmobi.media.fv
    public final long c() {
        Context contextC = gu.c();
        if (contextC == null) {
            return -1L;
        }
        return gp.a(contextC, "batch_processing_info").b("telemetry_last_batch_process", -1L);
    }
}
