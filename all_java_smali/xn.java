package com.yandex.mobile.ads.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.ironsource.sdk.constants.Constants;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class xn {
    private final HashMap<String, xm> a;
    private final SparseArray<String> b;
    private final SparseBooleanArray c;
    private final SparseBooleanArray d;
    private c e;
    private c f;

    private interface c {
        void a(long j);

        void a(xm xmVar);

        void a(xm xmVar, boolean z);

        void a(HashMap<String, xm> map) throws IOException;

        void a(HashMap<String, xm> map, SparseArray<String> sparseArray) throws IOException;

        boolean a() throws IOException;

        void b() throws IOException;

        void b(HashMap<String, xm> map) throws IOException;
    }

    public xn(mx mxVar, File file) {
        xu.b((mxVar == null && file == null) ? false : true);
        this.a = new HashMap<>();
        this.b = new SparseArray<>();
        this.c = new SparseBooleanArray();
        this.d = new SparseBooleanArray();
        a aVar = mxVar != null ? new a(mxVar) : null;
        b bVar = file != null ? new b(new File(file, "cached_content_index.exi")) : null;
        if (aVar == null) {
            this.e = bVar;
            this.f = null;
        } else {
            this.e = aVar;
            this.f = bVar;
        }
    }

    public final void a(long j) throws IOException {
        c cVar;
        this.e.a(j);
        c cVar2 = this.f;
        if (cVar2 != null) {
            cVar2.a(j);
        }
        if (!this.e.a() && (cVar = this.f) != null && cVar.a()) {
            this.f.a(this.a, this.b);
            this.e.a(this.a);
        } else {
            this.e.a(this.a, this.b);
        }
        c cVar3 = this.f;
        if (cVar3 != null) {
            cVar3.b();
            this.f = null;
        }
    }

    public final void a() throws IOException {
        this.e.b(this.a);
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            this.b.remove(this.c.keyAt(i));
        }
        this.c.clear();
        this.d.clear();
    }

    public final xm a(String str) {
        xm xmVar = this.a.get(str);
        if (xmVar != null) {
            return xmVar;
        }
        SparseArray<String> sparseArray = this.b;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        xm xmVar2 = new xm(iKeyAt, str);
        this.a.put(str, xmVar2);
        this.b.put(iKeyAt, str);
        this.d.put(iKeyAt, true);
        this.e.a(xmVar2);
        return xmVar2;
    }

    public final xm b(String str) {
        return this.a.get(str);
    }

    public final Collection<xm> b() {
        return this.a.values();
    }

    public final int c(String str) {
        return a(str).a;
    }

    public final String a(int i) {
        return this.b.get(i);
    }

    public final void d(String str) {
        xm xmVar = this.a.get(str);
        if (xmVar == null || !xmVar.d() || xmVar.b()) {
            return;
        }
        this.a.remove(str);
        int i = xmVar.a;
        boolean z = this.d.get(i);
        this.e.a(xmVar, z);
        if (z) {
            this.b.remove(i);
            this.d.delete(i);
        } else {
            this.b.put(i, null);
            this.c.put(i, true);
        }
    }

    public final void c() {
        int size = this.a.size();
        String[] strArr = new String[size];
        this.a.keySet().toArray(strArr);
        for (int i = 0; i < size; i++) {
            d(strArr[i]);
        }
    }

    public final void a(String str, xp xpVar) {
        xm xmVarA = a(str);
        if (xmVarA.a(xpVar)) {
            this.e.a(xmVarA);
        }
    }

    public final xo e(String str) {
        xm xmVarB = b(str);
        return xmVarB != null ? xmVarB.a() : xq.a;
    }

    private static class b implements c {
        private final boolean a;
        private final Cipher b;
        private final SecretKeySpec c;
        private final Random d;
        private final xv e;
        private boolean f;
        private yo g;

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void a(long j) {
        }

        public b(File file) {
            xu.a(true);
            this.a = false;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = new xv(file);
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final boolean a() {
            return this.e.a();
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void b() {
            this.e.b();
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void a(HashMap<String, xm> map, SparseArray<String> sparseArray) {
            xu.b(!this.f);
            if (b(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.e.b();
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void b(HashMap<String, xm> map) throws Throwable {
            if (this.f) {
                a(map);
            }
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void a(xm xmVar) {
            this.f = true;
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void a(xm xmVar, boolean z) {
            this.f = true;
        }

        private boolean b(HashMap<String, xm> map, SparseArray<String> sparseArray) throws Throwable {
            xq xqVarA;
            if (!this.e.a()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.e.d());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i = dataInputStream2.readInt();
                    if (i >= 0 && i <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.b != null) {
                                byte[] bArr = new byte[16];
                                dataInputStream2.readFully(bArr);
                                try {
                                    this.b.init(2, this.c, new IvParameterSpec(bArr));
                                    dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.b));
                                } catch (InvalidAlgorithmParameterException e) {
                                    e = e;
                                    throw new IllegalStateException(e);
                                } catch (InvalidKeyException e2) {
                                    e = e2;
                                    throw new IllegalStateException(e);
                                }
                            } else {
                                yw.a((Closeable) dataInputStream2);
                                return false;
                            }
                        } else if (this.a) {
                            this.f = true;
                        }
                        int i2 = dataInputStream2.readInt();
                        int iA = 0;
                        for (int i3 = 0; i3 < i2; i3++) {
                            int i4 = dataInputStream2.readInt();
                            String utf = dataInputStream2.readUTF();
                            if (i < 2) {
                                long j = dataInputStream2.readLong();
                                xp xpVar = new xp();
                                xp.a(xpVar, j);
                                xqVarA = xq.a.a(xpVar);
                            } else {
                                xqVarA = xn.a(dataInputStream2);
                            }
                            xm xmVar = new xm(i4, utf, xqVarA);
                            map.put(xmVar.b, xmVar);
                            sparseArray.put(xmVar.a, xmVar.b);
                            iA += a(xmVar, i);
                        }
                        int i5 = dataInputStream2.readInt();
                        boolean z = dataInputStream2.read() == -1;
                        if (i5 == iA && z) {
                            yw.a((Closeable) dataInputStream2);
                            return true;
                        }
                        yw.a((Closeable) dataInputStream2);
                        return false;
                    }
                    yw.a((Closeable) dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        yw.a((Closeable) dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        yw.a((Closeable) dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private static int a(xm xmVar, int i) {
            int iHashCode = (xmVar.a * 31) + xmVar.b.hashCode();
            if (i < 2) {
                long jA = xo.CC.a(xmVar.a());
                return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
            }
            return (iHashCode * 31) + xmVar.a().hashCode();
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void a(HashMap<String, xm> map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamC = this.e.c();
                if (this.g == null) {
                    this.g = new yo(outputStreamC);
                } else {
                    this.g.a(outputStreamC);
                }
                DataOutputStream dataOutputStream2 = new DataOutputStream(this.g);
                try {
                    dataOutputStream2.writeInt(2);
                    dataOutputStream2.writeInt(this.a ? 1 : 0);
                    if (this.a) {
                        byte[] bArr = new byte[16];
                        this.d.nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            this.b.init(1, this.c, new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(this.g, this.b));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(map.size());
                    int iA = 0;
                    for (xm xmVar : map.values()) {
                        dataOutputStream2.writeInt(xmVar.a);
                        dataOutputStream2.writeUTF(xmVar.b);
                        xn.a(xmVar.a(), dataOutputStream2);
                        iA += a(xmVar, 2);
                    }
                    dataOutputStream2.writeInt(iA);
                    this.e.a(dataOutputStream2);
                    yw.a((Closeable) null);
                    this.f = false;
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    yw.a((Closeable) dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    private static final class a implements c {
        private static final String[] a = {"id", Constants.ParametersKeys.KEY, "metadata"};
        private final mx b;
        private final SparseArray<xm> c = new SparseArray<>();
        private String d;
        private String e;

        public a(mx mxVar) {
            this.b = mxVar;
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void a(long j) {
            String hexString = Long.toHexString(j);
            this.d = hexString;
            this.e = a(hexString);
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final boolean a() throws mw {
            return mz.b(this.b.getReadableDatabase(), 1, this.d) != -1;
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void b() throws mw {
            mx mxVar = this.b;
            String str = this.d;
            try {
                String strA = a(str);
                SQLiteDatabase writableDatabase = mxVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    mz.a(writableDatabase, str);
                    a(writableDatabase, strA);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e) {
                throw new mw(e);
            }
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void a(HashMap<String, xm> map, SparseArray<String> sparseArray) throws IOException {
            xu.b(this.c.size() == 0);
            try {
                if (mz.b(this.b.getReadableDatabase(), 1, this.d) != 1) {
                    SQLiteDatabase writableDatabase = this.b.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        a(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorQuery = this.b.getReadableDatabase().query(this.e, a, null, null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    try {
                        xm xmVar = new xm(cursorQuery.getInt(0), cursorQuery.getString(1), xn.a(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2)))));
                        map.put(xmVar.b, xmVar);
                        sparseArray.put(xmVar.a, xmVar.b);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            if (cursorQuery != null) {
                                try {
                                    cursorQuery.close();
                                } catch (Throwable th4) {
                                    th2.addSuppressed(th4);
                                }
                            }
                            throw th3;
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLiteException e) {
                map.clear();
                sparseArray.clear();
                throw new mw(e);
            }
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void a(HashMap<String, xm> map) throws IOException {
            try {
                SQLiteDatabase writableDatabase = this.b.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    a(writableDatabase);
                    Iterator<xm> it = map.values().iterator();
                    while (it.hasNext()) {
                        a(writableDatabase, it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.c.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e) {
                throw new mw(e);
            }
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void b(HashMap<String, xm> map) throws IOException {
            if (this.c.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.b.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i = 0; i < this.c.size(); i++) {
                    try {
                        xm xmVarValueAt = this.c.valueAt(i);
                        if (xmVarValueAt != null) {
                            a(writableDatabase, xmVarValueAt);
                        } else {
                            writableDatabase.delete(this.e, "id = ?", new String[]{Integer.toString(this.c.keyAt(i))});
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.c.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e) {
                throw new mw(e);
            }
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void a(xm xmVar) {
            this.c.put(xmVar.a, xmVar);
        }

        @Override // com.yandex.mobile.ads.impl.xn.c
        public final void a(xm xmVar, boolean z) {
            if (z) {
                this.c.delete(xmVar.a);
            } else {
                this.c.put(xmVar.a, null);
            }
        }

        private void a(SQLiteDatabase sQLiteDatabase) throws mw {
            mz.a(sQLiteDatabase, 1, this.d);
            a(sQLiteDatabase, this.e);
            sQLiteDatabase.execSQL("CREATE TABLE " + this.e + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        private void a(SQLiteDatabase sQLiteDatabase, xm xmVar) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            xn.a(xmVar.a(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(xmVar.a));
            contentValues.put(Constants.ParametersKeys.KEY, xmVar.b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow(this.e, null, contentValues);
        }

        private static void a(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(String.valueOf(str)));
        }

        private static String a(String str) {
            return "ExoPlayerCacheIndex".concat(String.valueOf(str));
        }
    }

    static /* synthetic */ xq a(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                throw new IOException("Invalid value size: ".concat(String.valueOf(i3)));
            }
            int iMin = Math.min(i3, 10485760);
            byte[] bArrCopyOf = yw.f;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, 10485760);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new xq(map);
    }

    static /* synthetic */ void a(xq xqVar, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setA = xqVar.a();
        dataOutputStream.writeInt(setA.size());
        for (Map.Entry<String, byte[]> entry : setA) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }
}
