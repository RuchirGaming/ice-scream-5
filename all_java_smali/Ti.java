package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;
import android.util.SparseArray;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ti {
    private final String a;
    private final AbstractC1346aj b;
    private final AbstractC1346aj c;
    private final SparseArray<AbstractC1346aj> d;
    private final Ui e;

    public static class a {
        public Ti a(String str, AbstractC1346aj abstractC1346aj, AbstractC1346aj abstractC1346aj2, SparseArray<AbstractC1346aj> sparseArray, Ui ui) {
            return new Ti(str, abstractC1346aj, abstractC1346aj2, sparseArray, ui);
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase) {
        a(this.b, sQLiteDatabase);
    }

    public void b(SQLiteDatabase sQLiteDatabase) {
        try {
            if (this.e == null || this.e.a(sQLiteDatabase)) {
                return;
            }
            c(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    void c(SQLiteDatabase sQLiteDatabase) {
        b(this.c, sQLiteDatabase);
        a(this.b, sQLiteDatabase);
    }

    private Ti(String str, AbstractC1346aj abstractC1346aj, AbstractC1346aj abstractC1346aj2, SparseArray<AbstractC1346aj> sparseArray, Ui ui) {
        this.a = str;
        this.b = abstractC1346aj;
        this.c = abstractC1346aj2;
        this.d = sparseArray;
        this.e = ui;
    }

    void a(AbstractC1346aj abstractC1346aj, SQLiteDatabase sQLiteDatabase) {
        try {
            abstractC1346aj.a(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        boolean z;
        if (i2 > i) {
            z = false;
            for (int i3 = i + 1; i3 <= i2; i3++) {
                try {
                    AbstractC1346aj abstractC1346aj = this.d.get(i3);
                    if (abstractC1346aj != null) {
                        abstractC1346aj.a(sQLiteDatabase);
                    }
                } catch (Throwable unused) {
                }
            }
        } else {
            z = true;
        }
        if ((!this.e.a(sQLiteDatabase)) || z) {
            c(sQLiteDatabase);
        }
    }

    private void b(AbstractC1346aj abstractC1346aj, SQLiteDatabase sQLiteDatabase) {
        try {
            abstractC1346aj.a(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }
}
