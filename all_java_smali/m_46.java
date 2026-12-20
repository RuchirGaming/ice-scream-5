package com.adcolony.sdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class m {
    m() {
    }

    static void a(String str, ContentValues contentValues, SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.insertOrThrow(str, null, contentValues);
                sQLiteDatabase.setTransactionSuccessful();
            } catch (SQLException e) {
                new z.a().a("Exception on insert to " + str + ", db version:").a(sQLiteDatabase.getVersion()).a(". Values: " + contentValues.toString() + " caused: ").a(e.toString()).a(z.h);
            }
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    static void a(int i, long j, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                if (str == null) {
                    j = -1;
                    str = "rowid";
                }
                if (i >= 0) {
                    Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select " + str + " from " + str2 + " order by " + str + " desc limit 1 offset " + i, null);
                    if (cursorRawQuery.moveToFirst()) {
                        j = Math.max(j, cursorRawQuery.getLong(0));
                    }
                    cursorRawQuery.close();
                }
                if (j >= 0) {
                    sQLiteDatabase.execSQL("delete from " + str2 + " where " + str + " <= " + j);
                }
                sQLiteDatabase.setTransactionSuccessful();
            } catch (SQLException e) {
                new z.a().a("Exception on deleting excessive rows:").a(e.toString()).a(z.h);
            }
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }
}
