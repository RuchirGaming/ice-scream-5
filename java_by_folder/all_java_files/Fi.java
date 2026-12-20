package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Fi {
    private final Ki a;
    private final Mj b;
    private final ContentValues f = new ContentValues();
    private final AtomicLong c = new AtomicLong(f());
    private final AtomicLong d = new AtomicLong(b(Long.MAX_VALUE));
    private final AtomicLong e = new AtomicLong(a(-1L));

    Fi(Ki ki, Mj mj) {
        this.a = ki;
        this.b = mj;
    }

    private long f() {
        try {
            SQLiteDatabase readableDatabase = d().getReadableDatabase();
            if (readableDatabase != null) {
                return Fx.a(readableDatabase, e());
            }
            return 0L;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public long a() {
        return this.d.get();
    }

    protected abstract long a(long j);

    Mj b() {
        return this.b;
    }

    public long c() {
        return this.c.get();
    }

    protected abstract Mj c(long j);

    protected Ki d() {
        return this.a;
    }

    public abstract String e();

    private ContentValues c(long j, String str) {
        this.f.clear();
        this.f.put("incremental_id", Long.valueOf(this.e.get() + 1));
        this.f.put("timestamp", Long.valueOf(j));
        this.f.put("data", str);
        return this.f;
    }

    void a(long j, String str) {
        this.c.incrementAndGet();
        this.e.incrementAndGet();
        c(this.e.get()).a();
        if (this.d.get() > j) {
            this.d.set(j);
        }
    }

    void b(int i) {
        this.c.getAndAdd(-i);
        this.d.set(b(Long.MAX_VALUE));
    }

    public synchronized int d(long j) {
        int iDelete;
        iDelete = 0;
        String str = String.format(Locale.US, "%s <= ?", "incremental_id");
        try {
            SQLiteDatabase writableDatabase = d().getWritableDatabase();
            if (writableDatabase != null && (iDelete = writableDatabase.delete(e(), str, new String[]{String.valueOf(j)})) > 0) {
                b(iDelete);
            }
        } catch (Throwable unused) {
        }
        return iDelete;
    }

    public long b(long j) {
        String str = String.format(Locale.US, "Select min(%s) from %s", "timestamp", e());
        Cursor cursorRawQuery = null;
        try {
            SQLiteDatabase readableDatabase = d().getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(str, null);
                if (cursorRawQuery.moveToFirst()) {
                    long j2 = cursorRawQuery.getLong(0);
                    if (j2 != 0) {
                        j = j2;
                    }
                }
            }
            C1818sd.a(cursorRawQuery);
        } catch (Throwable unused) {
            C1818sd.a(cursorRawQuery);
        }
        return j;
    }

    public synchronized Map<Long, String> a(int i) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase readableDatabase = d().getReadableDatabase();
            if (readableDatabase != null) {
                cursorQuery = readableDatabase.query(e(), new String[]{"incremental_id", "data"}, null, null, null, null, "incremental_id ASC", String.valueOf(i));
                while (cursorQuery.moveToNext()) {
                    this.f.clear();
                    Fx.a(cursorQuery, this.f);
                    Dx.a(linkedHashMap, this.f.getAsLong("incremental_id"), this.f.getAsString("data"));
                }
            }
        } catch (Throwable unused) {
        }
        C1818sd.a(cursorQuery);
        return linkedHashMap;
    }

    public synchronized int c(int i) {
        int iDelete = 0;
        if (i < 1) {
            return 0;
        }
        String str = String.format(Locale.US, "%1$s <= (select max(%1$s) from (select %1$s from %2$s order by %1$s limit ?))", "incremental_id", e());
        try {
            SQLiteDatabase writableDatabase = d().getWritableDatabase();
            if (writableDatabase != null && (iDelete = writableDatabase.delete(e(), str, new String[]{String.valueOf(i)})) > 0) {
                b(iDelete);
            }
        } catch (Throwable unused) {
        }
        return iDelete;
    }

    public synchronized void b(long j, String str) {
        try {
            SQLiteDatabase writableDatabase = d().getWritableDatabase();
            if (writableDatabase != null) {
                if (writableDatabase.insert(e(), null, c(j, str)) != -1) {
                    a(j, str);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
