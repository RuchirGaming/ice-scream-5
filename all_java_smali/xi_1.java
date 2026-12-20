package com.yandex.mobile.ads.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class xi {
    private static final String[] a = {"name", "length", "last_touch_timestamp"};
    private final mx b;
    private String c;

    public xi(mx mxVar) {
        this.b = mxVar;
    }

    public final void a(long j) throws mw {
        try {
            String hexString = Long.toHexString(j);
            this.c = "ExoPlayerCacheFileMetadata".concat(String.valueOf(hexString));
            if (mz.b(this.b.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.b.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    mz.a(writableDatabase, 2, hexString);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS ".concat(String.valueOf(this.c)));
                    writableDatabase.execSQL("CREATE TABLE " + this.c + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e) {
            throw new mw(e);
        }
    }

    public final void a(String str, long j, long j2) throws mw {
        xu.b(this.c);
        try {
            SQLiteDatabase writableDatabase = this.b.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow(this.c, null, contentValues);
        } catch (SQLException e) {
            throw new mw(e);
        }
    }

    public final void a(String str) throws mw {
        xu.b(this.c);
        try {
            this.b.getWritableDatabase().delete(this.c, "name = ?", new String[]{str});
        } catch (SQLException e) {
            throw new mw(e);
        }
    }

    public final void a(Set<String> set) throws mw {
        xu.b(this.c);
        try {
            SQLiteDatabase writableDatabase = this.b.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.c, "name = ?", new String[]{it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e) {
            throw new mw(e);
        }
    }

    public final Map<String, xh> a() throws mw {
        try {
            xu.b(this.c);
            Cursor cursorQuery = this.b.getReadableDatabase().query(this.c, a, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    map.put(cursorQuery.getString(0), new xh(cursorQuery.getLong(1), cursorQuery.getLong(2)));
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return map;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        } catch (SQLException e) {
            throw new mw(e);
        }
    }
}
