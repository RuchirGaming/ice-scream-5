package com.bytedance.sdk.adnet.core;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DiskBasedCache.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class f implements com.bytedance.sdk.adnet.face.a {
    private final Map<String, a> a;
    private long b;
    private final File c;
    private final int d;

    public f(File file, int i) {
        this.a = new LinkedHashMap(16, 0.75f, true);
        this.b = 0L;
        this.c = file;
        this.d = i;
    }

    public f(File file) {
        this(file, 5242880);
    }

    @Override // com.bytedance.sdk.adnet.face.a
    public synchronized com.bytedance.sdk.adnet.face.a.C0052a a(String str) {
        b bVar;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        a aVar = this.a.get(str);
        if (aVar == null) {
            return null;
        }
        File fileC = c(str);
        try {
            bVar = new b(new BufferedInputStream(a(fileC)), fileC.length());
            try {
                try {
                    a aVarA = a.a(bVar);
                    if (TextUtils.equals(str, aVarA.b)) {
                        com.bytedance.sdk.adnet.face.a.C0052a c0052aA = aVar.a(a(bVar, bVar.a()));
                        bVar.close();
                        try {
                            bVar.close();
                        } catch (Throwable unused) {
                        }
                        return c0052aA;
                    }
                    o.b("%s: key=%s, found=%s", fileC.getAbsolutePath(), str, aVarA.b);
                    e(str);
                    bVar.close();
                    try {
                        bVar.close();
                    } catch (Throwable unused2) {
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    try {
                        o.b("%s: %s", fileC.getAbsolutePath(), th.toString());
                        b(str);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                bVar.close();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            bVar = null;
        }
    }

    @Override // com.bytedance.sdk.adnet.face.a
    public synchronized void a() {
        if (!this.c.exists()) {
            if (!this.c.mkdirs()) {
                o.c("Unable to create cache dir %s", this.c.getAbsolutePath());
            }
            return;
        }
        File[] fileArrListFiles = this.c.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            try {
                long length = file.length();
                b bVar = new b(new BufferedInputStream(a(file)), length);
                try {
                    a aVarA = a.a(bVar);
                    aVarA.a = length;
                    a(aVarA.b, aVarA);
                } catch (Throwable unused) {
                }
                bVar.close();
            } catch (Throwable unused2) {
                file.delete();
            }
        }
    }

    @Override // com.bytedance.sdk.adnet.face.a
    public synchronized void a(String str, com.bytedance.sdk.adnet.face.a.C0052a c0052a) {
        if (this.b + ((long) c0052a.b.length) > this.d && c0052a.b.length > this.d * 0.9f) {
            return;
        }
        File fileC = c(str);
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(b(fileC));
            try {
                a aVar = new a(str, c0052a);
                if (!aVar.a(bufferedOutputStream2)) {
                    bufferedOutputStream2.close();
                    o.b("Failed to write header for %s", fileC.getAbsolutePath());
                    throw new IOException();
                }
                bufferedOutputStream2.write(c0052a.b);
                aVar.a = fileC.length();
                a(str, aVar);
                b();
                try {
                    bufferedOutputStream2.close();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                bufferedOutputStream = bufferedOutputStream2;
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                if (!fileC.delete()) {
                    o.b("Could not clean up file %s", fileC.getAbsolutePath());
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public synchronized void b(String str) {
        boolean zDelete = c(str).delete();
        e(str);
        if (!zDelete) {
            o.b("Could not delete cache entry for key=%s, filename=%s", str, d(str));
        }
    }

    private String d(String str) {
        int length = str.length() / 2;
        return String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode());
    }

    public File c(String str) {
        return new File(this.c, d(str));
    }

    private void b() {
        if (this.b < this.d) {
            return;
        }
        if (o.a) {
            o.a("Pruning old cache entries.", new Object[0]);
        }
        long j = this.b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, a>> it = this.a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (c(value.b).delete()) {
                this.b -= value.a;
            } else {
                o.b("Could not delete cache entry for key=%s, filename=%s", value.b, d(value.b));
            }
            it.remove();
            i++;
            if (this.b < this.d * 0.9f) {
                break;
            }
        }
        if (o.a) {
            o.a("pruned %d files, %d bytes, %d ms", Integer.valueOf(i), Long.valueOf(this.b - j), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    private void a(String str, a aVar) {
        if (!this.a.containsKey(str)) {
            this.b += aVar.a;
        } else {
            this.b += aVar.a - this.a.get(str).a;
        }
        this.a.put(str, aVar);
    }

    private void e(String str) {
        a aVarRemove = this.a.remove(str);
        if (aVarRemove != null) {
            this.b -= aVarRemove.a;
        }
    }

    static byte[] a(b bVar, long j) throws Throwable {
        long jA = bVar.a();
        if (j >= 0 && j <= jA) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(bVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j + ", maxLength=" + jA);
    }

    InputStream a(File file) throws Throwable {
        return new FileInputStream(file);
    }

    OutputStream b(File file) throws Throwable {
        return new FileOutputStream(file);
    }

    /* JADX INFO: compiled from: DiskBasedCache.java */
    static class a {
        long a;
        final String b;
        final String c;
        final long d;
        final long e;
        final long f;
        final long g;
        final List<Header> h;

        private a(String str, String str2, long j, long j2, long j3, long j4, List<Header> list) {
            this.b = str;
            this.c = "".equals(str2) ? null : str2;
            this.d = j;
            this.e = j2;
            this.f = j3;
            this.g = j4;
            this.h = list;
        }

        a(String str, com.bytedance.sdk.adnet.face.a.C0052a c0052a) {
            this(str, c0052a.c, c0052a.d, c0052a.e, c0052a.f, c0052a.g, a(c0052a));
        }

        private static List<Header> a(com.bytedance.sdk.adnet.face.a.C0052a c0052a) {
            if (c0052a.i != null) {
                return c0052a.i;
            }
            return com.bytedance.sdk.adnet.d.c.b(c0052a.h);
        }

        static a a(b bVar) throws Throwable {
            if (f.a((InputStream) bVar) != 538247942) {
                throw new IOException();
            }
            return new a(f.a(bVar), f.a(bVar), f.b((InputStream) bVar), f.b((InputStream) bVar), f.b((InputStream) bVar), f.b((InputStream) bVar), f.b(bVar));
        }

        com.bytedance.sdk.adnet.face.a.C0052a a(byte[] bArr) {
            com.bytedance.sdk.adnet.face.a.C0052a c0052a = new com.bytedance.sdk.adnet.face.a.C0052a();
            c0052a.b = bArr;
            c0052a.c = this.c;
            c0052a.d = this.d;
            c0052a.e = this.e;
            c0052a.f = this.f;
            c0052a.g = this.g;
            c0052a.h = com.bytedance.sdk.adnet.d.c.a(this.h);
            c0052a.i = Collections.unmodifiableList(this.h);
            return c0052a;
        }

        boolean a(OutputStream outputStream) {
            try {
                f.a(outputStream, 538247942);
                f.a(outputStream, this.b);
                f.a(outputStream, this.c == null ? "" : this.c);
                f.a(outputStream, this.d);
                f.a(outputStream, this.e);
                f.a(outputStream, this.f);
                f.a(outputStream, this.g);
                f.a(this.h, outputStream);
                outputStream.flush();
                return true;
            } catch (Throwable th) {
                o.b("%s", th.toString());
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: DiskBasedCache.java */
    static class b extends FilterInputStream {
        private final long a;
        private long b;

        b(InputStream inputStream, long j) {
            super(inputStream);
            this.a = j;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = super.read();
            if (i != -1) {
                this.b++;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = super.read(bArr, i, i2);
            if (i3 != -1) {
                this.b += (long) i3;
            }
            return i3;
        }

        long a() {
            return this.a - this.b;
        }
    }

    private static int c(InputStream inputStream) throws Throwable {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    static void a(OutputStream outputStream, int i) throws Throwable {
        outputStream.write((i >> 0) & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    static int a(InputStream inputStream) throws Throwable {
        return (c(inputStream) << 24) | (c(inputStream) << 0) | 0 | (c(inputStream) << 8) | (c(inputStream) << 16);
    }

    static void a(OutputStream outputStream, long j) throws Throwable {
        outputStream.write((byte) (j >>> 0));
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    static long b(InputStream inputStream) throws Throwable {
        return ((((long) c(inputStream)) & 255) << 0) | 0 | ((((long) c(inputStream)) & 255) << 8) | ((((long) c(inputStream)) & 255) << 16) | ((((long) c(inputStream)) & 255) << 24) | ((((long) c(inputStream)) & 255) << 32) | ((((long) c(inputStream)) & 255) << 40) | ((((long) c(inputStream)) & 255) << 48) | ((255 & ((long) c(inputStream))) << 56);
    }

    static void a(OutputStream outputStream, String str) throws Throwable {
        byte[] bytes = str.getBytes(C.UTF8_NAME);
        a(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    static String a(b bVar) throws Throwable {
        return new String(a(bVar, b((InputStream) bVar)), C.UTF8_NAME);
    }

    static void a(List<Header> list, OutputStream outputStream) throws Throwable {
        if (list != null) {
            a(outputStream, list.size());
            for (Header header : list) {
                a(outputStream, header.getName());
                a(outputStream, header.getValue());
            }
            return;
        }
        a(outputStream, 0);
    }

    static List<Header> b(b bVar) throws Throwable {
        int iA = a((InputStream) bVar);
        if (iA < 0) {
            throw new IOException("readHeaderList size=" + iA);
        }
        List<Header> listEmptyList = iA == 0 ? Collections.emptyList() : new ArrayList<>();
        for (int i = 0; i < iA; i++) {
            listEmptyList.add(new Header(a(bVar).intern(), a(bVar).intern()));
        }
        return listEmptyList;
    }
}
