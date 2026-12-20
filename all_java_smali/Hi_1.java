package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TapjoyConstants;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Hi implements Closeable {
    private static final HashSet<Integer> a;
    private final ReentrantReadWriteLock b;
    private final Lock c;
    private final Lock d;
    private final Ki e;
    private final a f;
    private final Object g;
    private final List<ContentValues> h;
    private final Context i;
    private final Qe j;
    private final AtomicLong k;
    private final List<InterfaceC1349am> l;
    private final Gi m;
    private volatile oz<C1491fu.b, Object> n;
    private final pz<C1491fu.b, Object> o;

    private class a extends Ky {
        private Qe b;

        a(Qe qe) {
            this.b = qe;
        }

        synchronized void a(List<ContentValues> list) {
            ArrayList arrayList = new ArrayList();
            Iterator<ContentValues> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Hi.this.d(it.next())));
            }
            Iterator it2 = Hi.this.l.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1349am) it2.next()).a(arrayList);
            }
            Qe qe = this.b;
            if (qe != null) {
                qe.o().c();
            }
        }

        synchronized void b() {
            a();
            this.b = null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            while (isRunning()) {
                try {
                    synchronized (this) {
                        try {
                            if (Hi.this.f()) {
                                wait();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable unused) {
                    a();
                }
                synchronized (Hi.this.g) {
                    arrayList = new ArrayList(Hi.this.h);
                    Hi.this.h.clear();
                }
                Hi.this.a(arrayList);
                a(arrayList);
            }
        }
    }

    static {
        HashSet<Integer> hashSet = new HashSet<>();
        a = hashSet;
        hashSet.add(Integer.valueOf(C1789ra.a.EVENT_TYPE_INIT.b()));
        a.add(Integer.valueOf(C1789ra.a.EVENT_TYPE_START.b()));
    }

    public Hi(Qe qe, Ki ki) {
        this(qe, ki, new Gi(qe.v()));
    }

    private long e() {
        this.c.lock();
        long jA = 0;
        try {
            SQLiteDatabase readableDatabase = this.e.getReadableDatabase();
            jA = readableDatabase != null ? Fx.a(readableDatabase, "reports") : 0L;
            this.c.unlock();
        } catch (Throwable unused) {
            this.c.unlock();
        }
        return jA;
    }

    private String f(ContentValues contentValues) {
        return b(contentValues, "value");
    }

    private void g() {
        Cursor cursorRawQuery;
        this.c.lock();
        Cursor cursorRawQuery2 = null;
        try {
            SQLiteDatabase readableDatabase = this.e.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(" SELECT DISTINCT id From sessions order by id asc ", new String[0]);
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("All sessions in db: ");
                    while (cursorRawQuery.moveToNext()) {
                        stringBuffer.append(cursorRawQuery.getString(0));
                        stringBuffer.append(", ");
                    }
                    cursorRawQuery2 = readableDatabase.rawQuery(" SELECT DISTINCT session_id From reports order by session_id asc ", new String[0]);
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("All sessions in reports db: ");
                    while (cursorRawQuery2.moveToNext()) {
                        stringBuffer2.append(cursorRawQuery2.getString(0));
                        stringBuffer2.append(", ");
                    }
                } catch (Throwable unused) {
                }
            } else {
                cursorRawQuery = null;
            }
        } catch (Throwable unused2) {
        }
        this.c.unlock();
        C1818sd.a(cursorRawQuery);
        C1818sd.a(cursorRawQuery2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.h.clear();
        this.f.b();
    }

    public Hi(Qe qe, Ki ki, Gi gi) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.b = reentrantReadWriteLock;
        this.c = reentrantReadWriteLock.readLock();
        this.d = this.b.writeLock();
        this.g = new Object();
        this.h = new ArrayList(3);
        this.k = new AtomicLong();
        this.l = new ArrayList();
        this.o = new pz<>();
        this.e = ki;
        this.i = qe.j();
        this.j = qe;
        this.m = gi;
        this.k.set(e());
        a aVar = new a(qe);
        this.f = aVar;
        aVar.setName(a(qe));
        b(qe.y());
    }

    private void b(C1411cu c1411cu) {
        C1491fu c1491fu;
        C1491fu c1491fu2;
        C1491fu.a aVar = null;
        C1491fu.a aVar2 = (!c1411cu.q.r || (c1491fu2 = c1411cu.H) == null) ? null : c1491fu2.b;
        if (c1411cu.q.r && (c1491fu = c1411cu.H) != null) {
            aVar = c1491fu.a;
        }
        EnumMap enumMap = new EnumMap(C1491fu.b.class);
        enumMap.put(C1491fu.b.WIFI, aVar2 == null ? new qz() : new wz(new vz(new zz(), new Az()), new C1441dy(), aVar2.a, aVar2.b));
        enumMap.put(C1491fu.b.CELL, aVar == null ? new qz() : new wz(new vz(new C1684mz.a(), new nz()), new C1441dy(), aVar.a, aVar.b));
        this.n = new oz<>(enumMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        boolean zIsEmpty;
        synchronized (this.g) {
            zIsEmpty = this.h.isEmpty();
        }
        return zIsEmpty;
    }

    public long c() {
        this.c.lock();
        try {
            return this.k.get();
        } finally {
            this.c.unlock();
        }
    }

    public void d() {
        this.f.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d(ContentValues contentValues) {
        return a(contentValues, "type");
    }

    public long a(Set<Integer> set) {
        this.c.lock();
        Cursor cursorRawQuery = null;
        long j = 0;
        try {
            SQLiteDatabase readableDatabase = this.e.getReadableDatabase();
            if (readableDatabase != null) {
                StringBuilder sb = new StringBuilder("SELECT count() FROM reports");
                if (!set.isEmpty()) {
                    sb.append(" WHERE ");
                }
                int i = 0;
                for (Integer num : set) {
                    if (i > 0) {
                        sb.append(" OR ");
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("type == ");
                    sb2.append(num);
                    sb.append(sb2.toString());
                    i++;
                }
                cursorRawQuery = readableDatabase.rawQuery(sb.toString(), null);
                if (cursorRawQuery.moveToFirst()) {
                    j = cursorRawQuery.getLong(0);
                }
            }
            C1818sd.a(cursorRawQuery);
            this.c.unlock();
        } catch (Throwable unused) {
            C1818sd.a(cursorRawQuery);
            this.c.unlock();
        }
        return j;
    }

    private void c(ContentValues contentValues, String str) {
        if (C1789ra.c(e(contentValues))) {
            StringBuilder sb = new StringBuilder(str);
            sb.append(": ");
            sb.append(c(contentValues));
            String strF = f(contentValues);
            if (C1789ra.e(d(contentValues)) && !TextUtils.isEmpty(strF)) {
                sb.append(" with value ");
                sb.append(strF);
            }
            this.j.t().b(sb.toString());
        }
    }

    private static int e(ContentValues contentValues) {
        Integer asInteger = contentValues.getAsInteger("type");
        if (asInteger != null) {
            return asInteger.intValue();
        }
        return -1;
    }

    public void b(ContentValues contentValues) {
        g(contentValues);
    }

    public Cursor b(long j, EnumC1952xh enumC1952xh) throws SQLiteException {
        this.c.lock();
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.e.getReadableDatabase();
            cursorQuery = readableDatabase != null ? readableDatabase.query("reports", null, "session_id = ? AND session_type = ?", new String[]{Long.toString(j), Integer.toString(enumC1952xh.a())}, null, null, "number ASC", null) : null;
            this.c.unlock();
        } catch (Throwable unused) {
            this.c.unlock();
        }
        return cursorQuery;
    }

    private String c(ContentValues contentValues) {
        return b(contentValues, "name");
    }

    public List<ContentValues> b() {
        ArrayList arrayList = new ArrayList();
        this.c.lock();
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.e.getReadableDatabase();
                if (readableDatabase != null) {
                    cursorRawQuery = readableDatabase.rawQuery(_i.f.c, null);
                    while (cursorRawQuery.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues);
                        arrayList.add(contentValues);
                    }
                }
                C1818sd.a(cursorRawQuery);
                this.c.unlock();
            } finally {
                C1818sd.a(cursorRawQuery);
                this.c.unlock();
            }
        } catch (Throwable unused) {
            arrayList = new ArrayList();
        }
        return arrayList;
    }

    private void g(ContentValues contentValues) {
        if (contentValues == null) {
            return;
        }
        this.d.lock();
        try {
            SQLiteDatabase writableDatabase = this.e.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.insertOrThrow("sessions", null, contentValues);
            }
        } catch (Throwable unused) {
        }
        this.d.unlock();
    }

    public void a(InterfaceC1349am interfaceC1349am) {
        this.l.add(interfaceC1349am);
    }

    private static String a(Ye ye) {
        return "DatabaseWorker [" + ye.a().c() + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    public void a(long j, EnumC1952xh enumC1952xh, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Long.valueOf(j));
        contentValues.put("start_time", Long.valueOf(j2));
        contentValues.put("server_time_offset", Long.valueOf(C1495fy.d()));
        contentValues.put("obtained_before_first_sync", Boolean.valueOf(C1361ay.b().e()));
        contentValues.put("type", Integer.valueOf(enumC1952xh.a()));
        new C1364ba(this.i).a(this.j.p()).a(contentValues).a();
        b(contentValues);
    }

    private String b(ContentValues contentValues, String str) {
        return C1662md.d(contentValues.getAsString(str), "");
    }

    public void a(C1917vy c1917vy, int i, C1874uh c1874uh, C1658m.a aVar, Ve ve) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("number", Long.valueOf(c1874uh.a()));
        contentValues.put("global_number", Integer.valueOf(C1789ra.d(i) ? ve.a() : 0));
        contentValues.put("number_of_type", Integer.valueOf(ve.a(i)));
        contentValues.put("time", Long.valueOf(c1874uh.b()));
        contentValues.put(TapjoyConstants.TJC_SESSION_ID, Long.valueOf(c1874uh.c()));
        contentValues.put("session_type", Integer.valueOf(c1874uh.d().a()));
        new C1364ba(this.i).a(this.j.p()).a(contentValues).a(c1917vy, aVar, a(i));
        a(contentValues);
    }

    tz<C1491fu.b, Object> a(int i) {
        return a.contains(Integer.valueOf(i)) ? this.o : this.n;
    }

    public void a(ContentValues contentValues) {
        synchronized (this.g) {
            this.h.add(contentValues);
        }
        synchronized (this.f) {
            this.f.notifyAll();
        }
    }

    public int a(long j) {
        this.d.lock();
        int iDelete = 0;
        try {
            if (_i.a.booleanValue()) {
                g();
            }
            SQLiteDatabase writableDatabase = this.e.getWritableDatabase();
            iDelete = writableDatabase != null ? writableDatabase.delete("sessions", _i.f.d, new String[]{String.valueOf(j)}) : 0;
            this.d.unlock();
        } catch (Throwable unused) {
            this.d.unlock();
        }
        return iDelete;
    }

    public void a() {
        SQLiteDatabase writableDatabase;
        try {
            this.d.lock();
            if (this.k.get() > this.j.p().P() && (writableDatabase = this.e.getWritableDatabase()) != null) {
                this.k.addAndGet(-a(writableDatabase));
            }
        } catch (Throwable unused) {
        }
        this.d.unlock();
    }

    private int a(SQLiteDatabase sQLiteDatabase) {
        try {
            Object[] objArr = new Object[7];
            objArr[0] = "id";
            objArr[1] = "reports";
            objArr[2] = "type";
            objArr[3] = TextUtils.join(", ", C1789ra.i);
            objArr[4] = TextUtils.join(", ", C1789ra.j);
            objArr[5] = "id";
            objArr[6] = 10;
            String str = String.format("%1$s IN (SELECT %1$s FROM %2$s ORDER BY CASE WHEN %3$s IN (%4$s) THEN 2 WHEN %3$s IN (%5$s) THEN 1 ELSE 0 END, %6$s LIMIT (SELECT count() FROM %2$s) / %7$s)", objArr);
            return this.m.a(sQLiteDatabase, "reports", str, Gi.b.DB_OVERFLOW, this.j.a().a(), true).b;
        } catch (Throwable th) {
            C1490ft.a().reportError("deleteExcessiveReports exception", th);
            return 0;
        }
    }

    public void a(long j, int i, int i2, boolean z) throws SQLiteException {
        if (i2 <= 0) {
            return;
        }
        this.d.lock();
        try {
            Locale locale = Locale.US;
            Object[] objArr = new Object[7];
            objArr[0] = TapjoyConstants.TJC_SESSION_ID;
            objArr[1] = Long.toString(j);
            objArr[2] = "session_type";
            objArr[3] = Integer.toString(i);
            objArr[4] = "id";
            objArr[5] = "reports";
            objArr[6] = Integer.toString(i2 - 1);
            String str = String.format(locale, "%1$s = %2$s AND %3$s = %4$s AND %5$s <= (SELECT %5$s FROM %6$s WHERE %1$s = %2$s AND %3$s = %4$s ORDER BY %5$s ASC LIMIT %7$s, 1)", objArr);
            SQLiteDatabase writableDatabase = this.e.getWritableDatabase();
            if (writableDatabase != null) {
                Gi.a aVarA = this.m.a(writableDatabase, "reports", str, Gi.b.BAD_REQUEST, this.j.a().a(), z);
                if (aVarA.a != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<ContentValues> it = aVarA.a.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(d(it.next())));
                    }
                    Iterator<InterfaceC1349am> it2 = this.l.iterator();
                    while (it2.hasNext()) {
                        it2.next().b(arrayList);
                    }
                }
                if (this.j.t().c() && aVarA.a != null) {
                    a(aVarA.a, "Event removed from db");
                }
                this.k.addAndGet(-aVarA.b);
            }
        } catch (Throwable unused) {
        }
        this.d.unlock();
    }

    public Cursor a(Map<String, String> map) {
        this.c.lock();
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.e.getReadableDatabase();
            cursorQuery = readableDatabase != null ? readableDatabase.query("sessions", null, a("id >= ?", map), a(new String[]{Long.toString(0L)}, map), null, null, "id ASC", null) : null;
            this.c.unlock();
        } catch (Throwable unused) {
            this.c.unlock();
        }
        return cursorQuery;
    }

    void a(List<ContentValues> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.d.lock();
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase writableDatabase = this.e.getWritableDatabase();
            if (writableDatabase != null) {
                try {
                    writableDatabase.beginTransaction();
                    for (ContentValues contentValues : list) {
                        writableDatabase.insertOrThrow("reports", null, contentValues);
                        this.k.incrementAndGet();
                        c(contentValues, "Event saved to db");
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.k.get();
                } catch (Throwable unused) {
                }
            }
            sQLiteDatabase = writableDatabase;
        } catch (Throwable unused2) {
        }
        C1818sd.b(sQLiteDatabase);
        this.d.unlock();
    }

    private void a(List<ContentValues> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            c(list.get(i), str);
        }
    }

    public ContentValues a(long j, EnumC1952xh enumC1952xh) {
        ContentValues contentValues = new ContentValues();
        this.c.lock();
        Cursor cursorRawQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.e.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(String.format(Locale.US, "SELECT report_request_parameters FROM sessions WHERE id = %s AND type = %s ORDER BY id DESC LIMIT 1", Long.valueOf(j), Integer.valueOf(enumC1952xh.a())), null);
                if (cursorRawQuery.moveToNext()) {
                    ContentValues contentValues2 = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues2);
                    contentValues = contentValues2;
                }
            }
            C1818sd.a(cursorRawQuery);
            this.c.unlock();
        } catch (Throwable unused) {
            C1818sd.a(cursorRawQuery);
            this.c.unlock();
        }
        return contentValues;
    }

    private static String a(String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder(str);
        for (String str2 : map.keySet()) {
            sb.append(sb.length() > 0 ? " AND " : "");
            sb.append(str2 + " = ? ");
        }
        if (TextUtils.isEmpty(sb.toString())) {
            return null;
        }
        return sb.toString();
    }

    private static String[] a(String[] strArr, Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(strArr));
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private int a(ContentValues contentValues, String str) {
        return contentValues.getAsInteger(str).intValue();
    }

    public void a(C1411cu c1411cu) {
        b(c1411cu);
    }
}
