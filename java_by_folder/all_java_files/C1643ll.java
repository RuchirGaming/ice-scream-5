package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ll, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1643ll implements Ni {
    private final Map<String, Object> a;
    private final Map<String, Object> b;
    private final String c;
    private final a d;
    private volatile boolean e;
    private final Wi f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ll$a */
    private class a extends Ky {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            HashMap map;
            synchronized (C1643ll.this.a) {
                C1643ll.this.b();
                C1643ll.this.e = true;
                C1643ll.this.a.notifyAll();
            }
            while (isRunning()) {
                synchronized (this) {
                    if (C1643ll.this.b.size() == 0) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                    map = new HashMap(C1643ll.this.b);
                    C1643ll.this.b.clear();
                }
                if (map.size() > 0) {
                    C1643ll.this.a(map);
                    map.clear();
                }
            }
        }
    }

    public C1643ll(Ki ki, String str) {
        this(str, new Zi(ki));
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public void commit() {
        synchronized (this.d) {
            this.d.notifyAll();
        }
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public boolean getBoolean(String str, boolean z) {
        Object objB = b(str);
        return objB instanceof Boolean ? ((Boolean) objB).booleanValue() : z;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public int getInt(String str, int i) {
        Object objB = b(str);
        return objB instanceof Integer ? ((Integer) objB).intValue() : i;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public long getLong(String str, long j) {
        Object objB = b(str);
        return objB instanceof Long ? ((Long) objB).longValue() : j;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public String getString(String str, String str2) {
        Object objB = b(str);
        return objB instanceof String ? (String) objB : str2;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public Ni remove(String str) {
        synchronized (this.a) {
            c();
            this.a.remove(str);
        }
        synchronized (this.d) {
            this.b.put(str, this);
            this.d.notifyAll();
        }
        return this;
    }

    protected C1643ll(String str, Wi wi) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.f = wi;
        this.c = str;
        a aVar = new a(String.format(Locale.US, "YMM-DW-%s", Integer.valueOf(Ly.b())));
        this.d = aVar;
        aVar.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void b() {
        SQLiteDatabase sQLiteDatabaseA;
        Object objA;
        Cursor cursor = null;
        try {
            sQLiteDatabaseA = this.f.a();
            if (sQLiteDatabaseA != null) {
                try {
                    Cursor cursorQuery = sQLiteDatabaseA.query(a(), new String[]{Constants.ParametersKeys.KEY, "value", "type"}, null, null, null, null, null);
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex(Constants.ParametersKeys.KEY));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                            int i = cursorQuery.getInt(cursorQuery.getColumnIndex("type"));
                            if (!TextUtils.isEmpty(string)) {
                                if (i != 1) {
                                    if (i == 2) {
                                        objA = Ux.b(string2);
                                    } else if (i != 3) {
                                        objA = string2;
                                        if (i != 4) {
                                            objA = i != 5 ? null : Ux.a(string2);
                                        }
                                    } else {
                                        objA = Ux.c(string2);
                                    }
                                } else if ("true".equals(string2)) {
                                    objA = Boolean.TRUE;
                                } else if ("false".equals(string2)) {
                                    objA = Boolean.FALSE;
                                }
                                if (objA != null) {
                                    this.a.put(string, objA);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    cursor = cursorQuery;
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
            sQLiteDatabaseA = null;
        }
        C1818sd.a(cursor);
        this.f.a(sQLiteDatabaseA);
    }

    private void c() {
        if (this.e) {
            return;
        }
        try {
            this.a.wait();
        } catch (InterruptedException unused) {
        }
    }

    String a() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map) {
        ContentValues[] contentValuesArr = new ContentValues[map.size()];
        int i = 0;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            ContentValues contentValues = new ContentValues();
            String key = entry.getKey();
            Object value = entry.getValue();
            contentValues.put(Constants.ParametersKeys.KEY, key);
            if (value == this) {
                contentValues.putNull("value");
            } else if (value instanceof String) {
                contentValues.put("value", (String) value);
                contentValues.put("type", (Integer) 4);
            } else if (value instanceof Long) {
                contentValues.put("value", (Long) value);
                contentValues.put("type", (Integer) 3);
            } else if (value instanceof Integer) {
                contentValues.put("value", (Integer) value);
                contentValues.put("type", (Integer) 2);
            } else if (value instanceof Boolean) {
                contentValues.put("value", String.valueOf(((Boolean) value).booleanValue()));
                contentValues.put("type", (Integer) 1);
            } else if (value instanceof Float) {
                contentValues.put("value", (Float) value);
                contentValues.put("type", (Integer) 5);
            }
            contentValuesArr[i] = contentValues;
            i++;
        }
        a(contentValuesArr);
    }

    private Object b(String str) {
        Object obj;
        synchronized (this.a) {
            c();
            obj = this.a.get(str);
        }
        return obj;
    }

    private void a(ContentValues[] contentValuesArr) {
        if (contentValuesArr == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase sQLiteDatabaseA = this.f.a();
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.beginTransaction();
                    for (ContentValues contentValues : contentValuesArr) {
                        if (contentValues.getAsString("value") == null) {
                            sQLiteDatabaseA.delete(a(), "key = ?", new String[]{contentValues.getAsString(Constants.ParametersKeys.KEY)});
                        } else {
                            sQLiteDatabaseA.insertWithOnConflict(a(), null, contentValues, 5);
                        }
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                } catch (Throwable unused) {
                }
            }
            sQLiteDatabase = sQLiteDatabaseA;
        } catch (Throwable unused2) {
        }
        C1818sd.b(sQLiteDatabase);
        this.f.a(sQLiteDatabase);
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public synchronized Ni a(String str, String str2) {
        a(str, (Object) str2);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public Ni a(String str, long j) {
        a(str, Long.valueOf(j));
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public synchronized Ni a(String str, int i) {
        a(str, Integer.valueOf(i));
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public Ni a(String str, boolean z) {
        a(str, Boolean.valueOf(z));
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public boolean a(String str) {
        boolean zContainsKey;
        synchronized (this.a) {
            c();
            zContainsKey = this.a.containsKey(str);
        }
        return zContainsKey;
    }

    void a(String str, Object obj) {
        synchronized (this.a) {
            c();
            this.a.put(str, obj);
        }
        synchronized (this.d) {
            this.b.put(str, obj);
            this.d.notifyAll();
        }
    }
}
