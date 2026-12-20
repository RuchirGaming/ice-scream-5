package com.bytedance.sdk.openadsdk.i.b;

import android.content.Context;
import android.database.Cursor;
import com.bytedance.sdk.openadsdk.core.n;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: LogStatsCache.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b {
    private static volatile b a;
    private Context b;
    private AtomicBoolean c = new AtomicBoolean(false);

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b();
                }
            }
        }
        return a;
    }

    private b() {
        b();
    }

    public void b() {
        if (this.c.get() || n.a() == null) {
            return;
        }
        this.b = n.a();
        this.c.set(true);
    }

    public synchronized void c() {
        if (!this.c.get()) {
            b();
        } else {
            try {
                com.bytedance.sdk.openadsdk.multipro.a.a.a(this.b, "logstats", "retry >=?", new String[]{String.valueOf(5)});
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized List<c.a> d() {
        LinkedList linkedList = new LinkedList();
        if (!this.c.get()) {
            b();
            return linkedList;
        }
        Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(this.b, "logstats", new String[]{"id", "value"}, "retry <?", new String[]{String.valueOf(5)}, null, null, null);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                try {
                    try {
                        linkedList.add(new c.a(cursorA.getString(cursorA.getColumnIndex("id")), new JSONObject(cursorA.getString(cursorA.getColumnIndex("value")))));
                    } catch (Exception unused) {
                    }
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
}
