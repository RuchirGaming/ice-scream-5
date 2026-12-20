package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.core.n;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.warren.model.AdvertisementDBAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: TmplDbHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class c {
    private static volatile c a;
    private LruCache<String, m> c = new LruCache<String, m>(2000) { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.c.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, m mVar) {
            return 1;
        }
    };
    private Set<String> b = Collections.synchronizedSet(new HashSet());

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    private c() {
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00b2 A[DONT_GENERATE] */
    m a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        m mVar = this.c.get(String.valueOf(str));
        if (mVar != null) {
            return mVar;
        }
        Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (cursorA != null) {
            try {
                if (cursorA.moveToNext()) {
                    String string = cursorA.getString(cursorA.getColumnIndex("rit"));
                    String string2 = cursorA.getString(cursorA.getColumnIndex("id"));
                    String string3 = cursorA.getString(cursorA.getColumnIndex(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5));
                    String string4 = cursorA.getString(cursorA.getColumnIndex("url"));
                    String string5 = cursorA.getString(cursorA.getColumnIndex("data"));
                    m mVarA = new m().a(string).b(string2).c(string3).d(string4).e(string5).f(cursorA.getString(cursorA.getColumnIndex(MediationMetaData.KEY_VERSION))).a(Long.valueOf(cursorA.getLong(cursorA.getColumnIndex("update_time"))));
                    this.c.put(string2, mVarA);
                    this.b.add(string2);
                    if (cursorA != null) {
                        cursorA.close();
                    }
                    return mVarA;
                }
                if (cursorA != null) {
                }
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    if (cursorA != null) {
                        cursorA.close();
                    }
                }
            }
        }
        return null;
    }

    Set<String> b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
        if (cursorA == null) {
            return null;
        }
        while (cursorA.moveToNext()) {
            try {
                hashSet.add(cursorA.getString(cursorA.getColumnIndex("id")));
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
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x00a3 A[DONT_GENERATE] */
    List<m> b() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff_new", null, null, null, null, null, null);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                try {
                    String string = cursorA.getString(cursorA.getColumnIndex("rit"));
                    String string2 = cursorA.getString(cursorA.getColumnIndex("id"));
                    String string3 = cursorA.getString(cursorA.getColumnIndex(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5));
                    String string4 = cursorA.getString(cursorA.getColumnIndex("url"));
                    String string5 = cursorA.getString(cursorA.getColumnIndex("data"));
                    arrayList.add(new m().a(string).b(string2).c(string3).d(string4).e(string5).f(cursorA.getString(cursorA.getColumnIndex(MediationMetaData.KEY_VERSION))).a(Long.valueOf(cursorA.getLong(cursorA.getColumnIndex("update_time")))));
                    this.c.put(string2, (m) arrayList.get(arrayList.size() - 1));
                    this.b.add(string2);
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                    } finally {
                        if (cursorA != null) {
                            cursorA.close();
                        }
                    }
                }
            }
            if (cursorA != null) {
            }
        }
        return arrayList;
    }

    void a(m mVar) {
        if (mVar == null || TextUtils.isEmpty(mVar.b())) {
            return;
        }
        Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff_new", null, "id=?", new String[]{mVar.b()}, null, null, null);
        boolean z = cursorA != null && cursorA.getCount() > 0;
        if (cursorA != null) {
            try {
                cursorA.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", mVar.a());
        contentValues.put("id", mVar.b());
        contentValues.put(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5, mVar.c());
        contentValues.put("url", mVar.d());
        contentValues.put("data", mVar.e());
        contentValues.put(MediationMetaData.KEY_VERSION, mVar.f());
        contentValues.put("update_time", mVar.g());
        if (z) {
            com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff_new", contentValues, "id=?", new String[]{mVar.b()});
        } else {
            com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff_new", contentValues);
        }
        this.c.put(mVar.b(), mVar);
        this.b.add(mVar.b());
    }

    void a(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                c(strArr[i]);
                com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff_new", "id=?", new String[]{strArr[i]});
            }
        }
    }

    private void c(String str) {
        LruCache<String, m> lruCache;
        if (TextUtils.isEmpty(str) || (lruCache = this.c) == null || lruCache.size() <= 0) {
            return;
        }
        this.c.remove(str);
    }

    public static String c() {
        return "CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE," + AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5 + " TEXT ,url TEXT , data TEXT , " + MediationMetaData.KEY_VERSION + " TEXT ,update_time TEXT)";
    }
}
