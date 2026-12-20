package com.ironsource.environment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class DbHandler extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public DbHandler(Context context) {
        super(context, "reports", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS REPORTS(id INTEGER PRIMARY KEY AUTOINCREMENT , stack_trace TEXT NOT NULL, crash_date TEXT NOT NULL );");
    }

    public static void addReport(ExceptionLog exceptionLog) {
        SQLiteDatabase writableDatabase = new DbHandler(CrashReporter.getInstance().getContext()).getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            ContentValues contentValues = new ContentValues();
            String stacktrace = exceptionLog.getStacktrace();
            String date = exceptionLog.getDate();
            contentValues.put("stack_trace", stacktrace);
            contentValues.put("crash_date", date);
            writableDatabase.insert("REPORTS", null, contentValues);
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public static ExceptionLog getReportById(int i) {
        SQLiteDatabase readableDatabase = new DbHandler(CrashReporter.getInstance().getContext()).getReadableDatabase();
        Cursor cursorRawQuery = readableDatabase.rawQuery("SELECT * FROM REPORTSWHERE id= " + i + ";", null);
        int i2 = cursorRawQuery.getInt(0);
        String string = cursorRawQuery.getString(1);
        String string2 = cursorRawQuery.getString(2);
        cursorRawQuery.close();
        readableDatabase.close();
        return new ExceptionLog(i2, string, string2);
    }

    public static Cursor getExceptionCursorById(int i) {
        return new DbHandler(CrashReporter.getInstance().getContext()).getReadableDatabase().rawQuery("SELECT * FROM REPORTSWHERE id= " + i + ";", null);
    }

    public static List<ExceptionLog> getAllReports() {
        DbHandler dbHandler = new DbHandler(CrashReporter.getInstance().getContext());
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = dbHandler.getReadableDatabase();
        Cursor cursorRawQuery = readableDatabase.rawQuery("SELECT * FROM REPORTS ;", null);
        if (cursorRawQuery.moveToFirst()) {
            do {
                arrayList.add(new ExceptionLog(cursorRawQuery.getInt(0), cursorRawQuery.getString(1), cursorRawQuery.getString(2)));
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayList;
    }

    public static Cursor getExceptionsCursor() {
        DbHandler dbHandler = new DbHandler(CrashReporter.getInstance().getContext());
        new ArrayList();
        return dbHandler.getReadableDatabase().rawQuery("SELECT * FROM REPORTS;", null);
    }

    public static void deleteAllReports() {
        SQLiteDatabase writableDatabase = new DbHandler(CrashReporter.getInstance().getContext()).getWritableDatabase();
        writableDatabase.execSQL("DELETE FROM REPORTS WHERE id >= 0;");
        writableDatabase.close();
    }
}
