package com.sensorsdata.analytics.android.minisdk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.yodo1.nohttp.db.BasicSQLHelper;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class DbAdapter {
    private static final int DATABASE_VERSION = 4;
    public static final int DB_OUT_OF_MEMORY_ERROR = -2;
    public static final int DB_UNDEFINED_CODE = -3;
    public static final int DB_UPDATE_ERROR = -1;
    private static final String EVENTS_TIME_INDEX;
    public static final String KEY_DATA = "data";
    private static final String LOGTAG = "SA.DbAdapter";
    private final Context mContext;
    private DatabaseHelper mDb = null;
    private final String mDbName;
    public static final String KEY_CREATED_AT = "created_at";
    private static final String CREATE_EVENTS_TABLE = "CREATE TABLE " + Table.EVENTS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, " + KEY_CREATED_AT + " INTEGER NOT NULL);";

    private static class DatabaseHelper extends SQLiteOpenHelper {
        private final File mDatabaseFile;

        DatabaseHelper(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 4);
            this.mDatabaseFile = context.getDatabasePath(str);
        }

        public boolean belowMemThreshold() {
            return !this.mDatabaseFile.exists() || Math.max(this.mDatabaseFile.getUsableSpace(), 33554432L) >= this.mDatabaseFile.length();
        }

        public void deleteDatabase() {
            close();
            this.mDatabaseFile.delete();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue()) {
                Log.i(DbAdapter.LOGTAG, "Creating a new Sensors Analytics DB");
            }
            sQLiteDatabase.execSQL(DbAdapter.CREATE_EVENTS_TABLE);
            sQLiteDatabase.execSQL(DbAdapter.EVENTS_TIME_INDEX);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue()) {
                Log.i(DbAdapter.LOGTAG, "Upgrading app, replacing Sensors Analytics DB");
            }
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.EVENTS.getName());
            sQLiteDatabase.execSQL(DbAdapter.CREATE_EVENTS_TABLE);
            sQLiteDatabase.execSQL(DbAdapter.EVENTS_TIME_INDEX);
        }
    }

    public enum Table {
        EVENTS("events");

        private final String mTableName;

        Table(String str) {
            this.mTableName = str;
        }

        public String getName() {
            return this.mTableName;
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("CREATE INDEX IF NOT EXISTS time_idx ON ");
        sb.append(Table.EVENTS.getName());
        sb.append(" (");
        sb.append(KEY_CREATED_AT);
        sb.append(");");
        EVENTS_TIME_INDEX = sb.toString();
    }

    public DbAdapter(Context context, String str) {
        this.mContext = context;
        this.mDbName = str;
        initDB();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public int addJSON(JSONObject jSONObject, Table table) {
        Cursor cursorRawQuery;
        if (!this.mDb.belowMemThreshold()) {
            Log.e(LOGTAG, "There is not enough space left on the device to store events, so will delete some old events");
            String[] strArrGenerateDataString = generateDataString(Table.EVENTS, 100);
            if (strArrGenerateDataString == null || cleanupEvents(strArrGenerateDataString[0], Table.EVENTS) <= 0) {
                return -2;
            }
        }
        String name = table.getName();
        int i = -1;
        synchronized (this.mDb) {
            ?? r3 = 0;
            r3 = 0;
            r3 = 0;
            Cursor cursor = null;
            Cursor cursor2 = null;
            try {
                try {
                    try {
                        try {
                            SQLiteDatabase writableDatabase = this.mDb.getWritableDatabase();
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("data", jSONObject.toString());
                            contentValues.put(KEY_CREATED_AT, Long.valueOf(System.currentTimeMillis()));
                            writableDatabase.insert(name, null, contentValues);
                            cursorRawQuery = writableDatabase.rawQuery("SELECT COUNT(*) FROM " + name, null);
                            try {
                                cursorRawQuery.moveToFirst();
                                i = cursorRawQuery.getInt(0);
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                            } catch (SQLiteException e) {
                                e = e;
                                Log.e(LOGTAG, "Could not add data to table " + name + ". Re-initializing database.", e);
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                } else {
                                    cursor = cursorRawQuery;
                                }
                                initDB();
                                r3 = cursor;
                                if (cursor != null) {
                                    cursor.close();
                                    r3 = cursor;
                                }
                            } catch (IllegalStateException e2) {
                                e = e2;
                                Log.e(LOGTAG, "Could not add data to table " + name + ". Re-initializing database.", e);
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                } else {
                                    cursor2 = cursorRawQuery;
                                }
                                initDB();
                                r3 = cursor2;
                                if (cursor2 != null) {
                                    cursor2.close();
                                    r3 = cursor2;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = jSONObject;
                        if (r3 != 0) {
                            r3.close();
                        }
                        this.mDb.close();
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    cursorRawQuery = null;
                } catch (IllegalStateException e4) {
                    e = e4;
                    cursorRawQuery = null;
                }
                this.mDb.close();
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return i;
    }

    public int cleanupEvents(String str, Table table) {
        int i;
        String name = table.getName();
        synchronized (this.mDb) {
            Cursor cursorRawQuery = null;
            i = -1;
            try {
                try {
                    try {
                        SQLiteDatabase writableDatabase = this.mDb.getWritableDatabase();
                        writableDatabase.delete(name, "_id <= " + str, null);
                        cursorRawQuery = writableDatabase.rawQuery("SELECT COUNT(*) FROM " + name, null);
                        cursorRawQuery.moveToFirst();
                        i = cursorRawQuery.getInt(0);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (SQLiteException e) {
                        Log.e(LOGTAG, "Could not clean sent records from " + name + ". Re-initializing database.", e);
                        initDB();
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                } catch (IllegalStateException e2) {
                    Log.e(LOGTAG, "Could not clean sent records from " + name + ". Re-initializing database.", e2);
                    initDB();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
                this.mDb.close();
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                this.mDb.close();
                throw th;
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    public String[] generateDataString(Table table, int i) {
        Cursor cursorRawQuery;
        DatabaseHelper databaseHelper;
        String string;
        String string2;
        String name = table.getName();
        synchronized (this.mDb) {
            ?? r1 = 0;
            try {
                try {
                    try {
                        cursorRawQuery = this.mDb.getReadableDatabase().rawQuery("SELECT * FROM " + name + " ORDER BY " + KEY_CREATED_AT + " ASC LIMIT " + String.valueOf((int) i), null);
                        try {
                            JSONArray jSONArray = new JSONArray();
                            string2 = null;
                            while (cursorRawQuery.moveToNext()) {
                                if (cursorRawQuery.isLast()) {
                                    string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(BasicSQLHelper.ID));
                                }
                                try {
                                    jSONArray.put(new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data"))));
                                } catch (JSONException unused) {
                                }
                            }
                            string = jSONArray.length() > 0 ? jSONArray.toString() : null;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            databaseHelper = this.mDb;
                        } catch (SQLiteException e) {
                            e = e;
                            Log.e(LOGTAG, "Could not pull records for SensorsData out of database " + name + ". Waiting to send.", e);
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            databaseHelper = this.mDb;
                            string = null;
                            string2 = null;
                        } catch (IllegalStateException e2) {
                            e = e2;
                            Log.e(LOGTAG, "Could not pull records for SensorsData out of database " + name + ". Waiting to send.", e);
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            databaseHelper = this.mDb;
                            string = null;
                            string2 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    cursorRawQuery = null;
                } catch (IllegalStateException e4) {
                    e = e4;
                    cursorRawQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r1 != 0) {
                        r1.close();
                    }
                    this.mDb.close();
                    throw th;
                }
                databaseHelper.close();
            } catch (Throwable th3) {
                th = th3;
                r1 = i;
            }
        }
        if (string2 == null || string == null) {
            return null;
        }
        return new String[]{string2, string};
    }

    public void initDB() {
        DatabaseHelper databaseHelper = this.mDb;
        if (databaseHelper != null) {
            databaseHelper.deleteDatabase();
        }
        this.mDb = new DatabaseHelper(this.mContext, this.mDbName);
    }
}
