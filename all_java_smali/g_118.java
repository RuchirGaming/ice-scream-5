package com.bytedance.sdk.openadsdk.d;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdEventRepertoryImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class g implements f<a> {
    private final Context a;
    private final com.bytedance.sdk.openadsdk.core.c b = com.bytedance.sdk.openadsdk.core.c.a(c());

    public g(Context context) {
        this.a = context;
    }

    public Context c() {
        Context context = this.a;
        return context == null ? com.bytedance.sdk.openadsdk.core.n.a() : context;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0042 A[Catch: all -> 0x006a, TRY_LEAVE, TryCatch #1 {all -> 0x006a, blocks: (B:10:0x003c, B:12:0x0042, B:13:0x0056), top: B:30:0x003c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0066 A[Catch: all -> 0x0073, TRY_ENTER, TryCatch #0 {, blocks: (B:5:0x0004, B:7:0x000a, B:8:0x001e, B:16:0x0066, B:19:0x006d, B:20:0x0070, B:10:0x003c, B:12:0x0042, B:13:0x0056), top: B:29:0x0004, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x003c A[EXC_TOP_SPLITTER, LOOP:0: B:30:0x003c->B:34:0x003c, LOOP_START, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.d.f
    public synchronized List<a> a(int i, String str) {
        LinkedList linkedList;
        Cursor cursorA;
        String str2 = null;
        if (i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str2 = str + " DESC limit " + i;
            }
            linkedList = new LinkedList();
            cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(c(), "adevent", new String[]{"id", "value"}, null, null, null, null, str2);
            if (cursorA != null) {
                while (cursorA.moveToNext()) {
                    try {
                        try {
                            linkedList.add(new a(cursorA.getString(cursorA.getColumnIndex("id")), new JSONObject(cursorA.getString(cursorA.getColumnIndex("value")))));
                        } catch (JSONException unused) {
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
        } else {
            linkedList = new LinkedList();
            cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(c(), "adevent", new String[]{"id", "value"}, null, null, null, null, str2);
            if (cursorA != null) {
                while (cursorA.moveToNext()) {
                    linkedList.add(new a(cursorA.getString(cursorA.getColumnIndex("id")), new JSONObject(cursorA.getString(cursorA.getColumnIndex("value")))));
                }
                if (cursorA != null) {
                    cursorA.close();
                }
            }
        }
        throw th;
        return linkedList;
    }

    @Override // com.bytedance.sdk.openadsdk.d.f
    public synchronized void a(a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", aVar.a);
        contentValues.put("value", aVar.b.toString());
        contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put(TapjoyConstants.TJC_RETRY, (Integer) 0);
        com.bytedance.sdk.openadsdk.multipro.a.a.a(c(), "adevent", contentValues);
    }

    @Override // com.bytedance.sdk.openadsdk.d.f
    public synchronized void a(List<a> list) {
        if (com.bytedance.sdk.openadsdk.utils.o.a(list)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<a> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().a);
        }
        com.bytedance.sdk.openadsdk.multipro.a.a.a(c(), "DELETE FROM adevent WHERE " + a("id", linkedList, 1000, true));
    }

    @Override // com.bytedance.sdk.openadsdk.d.f
    public synchronized void a(int i, long j) {
        b(i, j);
    }

    private synchronized void b(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        com.bytedance.sdk.openadsdk.multipro.a.a.a(c(), "adevent", "gen_time <? AND retry >?", new String[]{jCurrentTimeMillis + "", i + ""});
    }

    @Override // com.bytedance.sdk.openadsdk.d.f
    public synchronized void a(List<a> list, int i, long j) {
        if (com.bytedance.sdk.openadsdk.utils.o.a(list)) {
            return;
        }
        try {
            b(list);
            b(i, j);
        } catch (Exception unused) {
        }
    }

    private synchronized void b(List<a> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<a> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().a);
        }
        com.bytedance.sdk.openadsdk.multipro.a.a.a(c(), "UPDATE adevent SET " + TapjoyConstants.TJC_RETRY + " = " + TapjoyConstants.TJC_RETRY + "+1 WHERE " + a("id", linkedList, 1000, true));
    }

    @Override // com.bytedance.sdk.openadsdk.d.f
    public void a(boolean z) {
        this.b.a("serverbusy_flag", z);
    }

    @Override // com.bytedance.sdk.openadsdk.d.f
    public boolean a() {
        return this.b.b("serverbusy_flag", false);
    }

    @Override // com.bytedance.sdk.openadsdk.d.f
    public int b() {
        return this.b.b("serverbusy_retrycount", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.d.f
    public void a(int i) {
        this.b.a("serverbusy_retrycount", i);
    }

    public static String d() {
        return "CREATE TABLE IF NOT EXISTS adevent (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , " + TapjoyConstants.TJC_RETRY + " INTEGER default 0)";
    }

    private static String a(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int iMin = Math.min(i, 1000);
        int size = list.size();
        if (size % iMin == 0) {
            i2 = size / iMin;
        } else {
            i2 = (size / iMin) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * iMin;
            String strA = a(TextUtils.join("','", list.subList(i4, Math.min(i4 + iMin, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(strA);
            sb.append("')");
        }
        return a(sb.toString(), str + str2 + "('')");
    }

    private static String a(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
