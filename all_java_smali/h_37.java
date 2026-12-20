package com.bytedance.sdk.openadsdk.m;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.tapjoy.TapjoyConstants;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: TrackRetryRepertoryImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class h implements g {
    private Context a;

    public h(Context context) {
        this.a = context;
    }

    @Override // com.bytedance.sdk.openadsdk.m.g
    public synchronized List<f> a() {
        LinkedList linkedList;
        linkedList = new LinkedList();
        Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(this.a, "trackurl", null, null, null, null, null, null);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                try {
                    linkedList.add(new f(cursorA.getString(cursorA.getColumnIndex("id")), cursorA.getString(cursorA.getColumnIndex("url")), cursorA.getInt(cursorA.getColumnIndex(TapjoyConstants.TJC_RETRY))));
                } catch (Throwable th) {
                    if (cursorA != null) {
                        cursorA.close();
                    }
                    throw th;
                }
            }
            if (cursorA != null) {
                cursorA.close();
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.openadsdk.m.g
    public synchronized void a(f fVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", fVar.a());
        contentValues.put("url", fVar.b());
        contentValues.put("replaceholder", (Integer) 1);
        contentValues.put(TapjoyConstants.TJC_RETRY, Integer.valueOf(fVar.c()));
        com.bytedance.sdk.openadsdk.multipro.a.a.a(this.a, "trackurl", contentValues);
    }

    @Override // com.bytedance.sdk.openadsdk.m.g
    public synchronized void b(f fVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", fVar.a());
        contentValues.put("url", fVar.b());
        contentValues.put("replaceholder", (Integer) 1);
        contentValues.put(TapjoyConstants.TJC_RETRY, Integer.valueOf(fVar.c()));
        com.bytedance.sdk.openadsdk.multipro.a.a.a(this.a, "trackurl", contentValues, "id=?", new String[]{fVar.a()});
    }

    @Override // com.bytedance.sdk.openadsdk.m.g
    public synchronized void c(f fVar) {
        com.bytedance.sdk.openadsdk.multipro.a.a.a(this.a, "trackurl", "id=?", new String[]{fVar.a()});
    }

    public static String b() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, " + TapjoyConstants.TJC_RETRY + " INTEGER default 0)";
    }
}
