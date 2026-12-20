package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1562il implements Mi {
    private final Wi a;
    private final String b;

    public C1562il(Wi wi, String str) {
        this.a = wi;
        this.b = str;
    }

    @Override // com.yandex.metrica.impl.ob.Mi
    public void a(String str, byte[] bArr) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase sQLiteDatabaseA = this.a.a();
            if (sQLiteDatabaseA != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data_key", str);
                    contentValues.put("value", bArr);
                    sQLiteDatabaseA.insertWithOnConflict(this.b, null, contentValues, 5);
                } catch (Throwable unused) {
                }
            }
            sQLiteDatabase = sQLiteDatabaseA;
        } catch (Throwable unused2) {
        }
        this.a.a(sQLiteDatabase);
    }

    @Override // com.yandex.metrica.impl.ob.Mi
    public void remove(String str) {
        SQLiteDatabase sQLiteDatabaseA;
        try {
            sQLiteDatabaseA = this.a.a();
            if (sQLiteDatabaseA != null) {
                try {
                    new ContentValues().put("data_key", str);
                    sQLiteDatabaseA.delete(this.b, "data_key = ?", new String[]{str});
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            sQLiteDatabaseA = null;
        }
        this.a.a(sQLiteDatabaseA);
    }

    @Override // com.yandex.metrica.impl.ob.Mi
    public byte[] a(String str) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseA;
        try {
            sQLiteDatabaseA = this.a.a();
            if (sQLiteDatabaseA != null) {
                try {
                    cursorQuery = sQLiteDatabaseA.query(this.b, null, "data_key = ?", new String[]{str}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() == 1 && cursorQuery.moveToFirst()) {
                                byte[] blob = cursorQuery.getBlob(cursorQuery.getColumnIndex("value"));
                                C1818sd.a(cursorQuery);
                                this.a.a(sQLiteDatabaseA);
                                return blob;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    C1818sd.b(cursorQuery);
                } catch (Throwable unused2) {
                    cursorQuery = null;
                }
            } else {
                cursorQuery = null;
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
            sQLiteDatabaseA = null;
        }
        C1818sd.a(cursorQuery);
        this.a.a(sQLiteDatabaseA);
        return null;
    }
}
