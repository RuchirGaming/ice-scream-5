package com.inmobi.media;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DbStore.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class go {
    private static volatile go b;
    private SQLiteDatabase f;
    private static final String a = go.class.getSimpleName();
    private static final Object c = new Object();
    private static final Object d = new Object();
    private static int e = 0;

    private go() {
        try {
            this.f = new gn(gu.c()).getWritableDatabase();
            b = this;
        } catch (Exception unused) {
        }
    }

    public static go a() {
        synchronized (d) {
            e++;
        }
        go goVar = b;
        if (goVar == null) {
            synchronized (c) {
                goVar = b;
                if (goVar == null) {
                    goVar = new go();
                    b = goVar;
                }
            }
        }
        return goVar;
    }

    public final void a(String str, ContentValues contentValues, String str2, String[] strArr) {
        try {
            synchronized (c) {
                if (-1 == a(str, contentValues)) {
                    b(str, contentValues, str2, strArr);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final long a(String str, ContentValues contentValues) {
        long jInsertWithOnConflict;
        try {
            synchronized (c) {
                jInsertWithOnConflict = this.f.insertWithOnConflict(str, null, contentValues, 4);
            }
            return jInsertWithOnConflict;
        } catch (Exception unused) {
            return -1L;
        }
    }

    public final int a(String str, String str2, String[] strArr) {
        int iDelete;
        try {
            synchronized (c) {
                iDelete = this.f.delete(str, str2, strArr);
            }
            return iDelete;
        } catch (Exception unused) {
            return -1;
        }
    }

    public final int b(String str, ContentValues contentValues, String str2, String[] strArr) {
        int iUpdateWithOnConflict;
        try {
            synchronized (c) {
                iUpdateWithOnConflict = this.f.updateWithOnConflict(str, contentValues, str2, strArr, 4);
            }
            return iUpdateWithOnConflict;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004f A[PHI: r2
      0x004f: PHI (r2v3 android.database.Cursor) = (r2v2 android.database.Cursor), (r2v6 android.database.Cursor) binds: [B:27:0x004d, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    public final List<ContentValues> a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) throws Throwable {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            synchronized (c) {
                try {
                    cursorQuery = this.f.query(str, strArr, str2, strArr2, str3, str4, str5, str6);
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery.moveToFirst()) {
                do {
                    ContentValues contentValues = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursorQuery, contentValues);
                    arrayList.add(contentValues);
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        return arrayList;
    }

    public final int a(String str) {
        Cursor cursorRawQuery;
        Cursor cursor = null;
        try {
            String str2 = "SELECT COUNT(*) FROM " + str + " ; ";
            synchronized (c) {
                cursorRawQuery = this.f.rawQuery(str2, null);
            }
            cursorRawQuery.moveToFirst();
            int i = cursorRawQuery.getInt(0);
            cursorRawQuery.close();
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return i;
        } catch (Exception unused) {
            if (0 == 0) {
                return -1;
            }
            cursor.close();
            return -1;
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final int b(String str, String str2, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            String str3 = "SELECT COUNT(*) FROM " + str + " WHERE " + str2 + " ; ";
            synchronized (c) {
                cursorRawQuery = this.f.rawQuery(str3, strArr);
            }
            cursorRawQuery.moveToFirst();
            int i = cursorRawQuery.getInt(0);
            cursorRawQuery.close();
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return i;
        } catch (Exception unused) {
            if (cursorRawQuery == null) {
                return -1;
            }
            cursorRawQuery.close();
            return -1;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final void b(String str) {
        try {
            String str2 = "DROP TABLE IF EXISTS \"" + str + "\"";
            synchronized (c) {
                this.f.execSQL(str2);
            }
        } catch (Exception unused) {
        }
    }

    public final void a(String str, String str2) {
        try {
            String str3 = "CREATE TABLE IF NOT EXISTS " + str + str2 + ";";
            synchronized (c) {
                this.f.execSQL(str3);
            }
        } catch (Exception unused) {
        }
    }

    public final void b() {
        try {
            synchronized (d) {
                int i = e - 1;
                e = i;
                if (i == 0) {
                    synchronized (c) {
                        this.f.close();
                    }
                    b = null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
