package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class asc implements arf {
    private final Map<String, a> a = new LinkedHashMap(16, 0.75f, true);
    private long b = 0;
    private final File c;
    private final int d;

    public asc(File file, int i) {
        this.c = file;
        this.d = i;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00c9: IF  (r6 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:59:0x00d1, block:B:54:0x00c9 */
    @Override // com.yandex.mobile.ads.impl.arf
    public final synchronized arf.a a(String str) {
        b bVar;
        b bVar2;
        a aVar = this.a.get(str);
        if (aVar == null) {
            return null;
        }
        File fileD = d(str);
        try {
            try {
                bVar = new b(new BufferedInputStream(new FileInputStream(fileD)), (byte) 0);
                try {
                    a.a(bVar);
                    byte[] bArrA = a(bVar, (int) (fileD.length() - ((long) bVar.a)));
                    arf.a aVar2 = new arf.a();
                    aVar2.a = bArrA;
                    aVar2.b = aVar.c;
                    aVar2.c = aVar.d;
                    aVar2.d = aVar.e;
                    aVar2.e = aVar.f;
                    aVar2.f = aVar.g;
                    aVar2.g = aVar.h;
                    try {
                        bVar.close();
                        return aVar2;
                    } catch (IOException unused) {
                        return null;
                    }
                } catch (IOException e) {
                    e = e;
                    arr.b("%s: %s", fileD.getAbsolutePath(), e.toString());
                    b(str);
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (IOException unused2) {
                            return null;
                        }
                    }
                    return null;
                } catch (NegativeArraySizeException e2) {
                    e = e2;
                    arr.b("%s: %s", fileD.getAbsolutePath(), e.toString());
                    b(str);
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (IOException unused3) {
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    arr.b("%s: %s", fileD.getAbsolutePath(), th.toString());
                    b(str);
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (IOException unused4) {
                            return null;
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                if (bVar2 != null) {
                    try {
                        bVar2.close();
                    } catch (IOException unused5) {
                        return null;
                    }
                }
                throw th2;
            }
        } catch (IOException e3) {
            e = e3;
            bVar = null;
        } catch (NegativeArraySizeException e4) {
            e = e4;
            bVar = null;
        } catch (Throwable th3) {
            th = th3;
            bVar = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.arf
    public final synchronized void a() {
        try {
            if (!this.c.exists()) {
                if (!this.c.mkdirs()) {
                    arr.c("Unable to create cache dir %s", this.c.getAbsolutePath());
                }
                return;
            }
            File[] fileArrListFiles = this.c.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                BufferedInputStream bufferedInputStream = null;
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                    try {
                        a aVarA = a.a(bufferedInputStream2);
                        aVarA.a = file.length();
                        a(aVarA.b, aVarA);
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException unused) {
                        }
                    } catch (Throwable unused2) {
                        bufferedInputStream = bufferedInputStream2;
                        if (file != null) {
                            try {
                                file.delete();
                            } catch (Throwable th) {
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                throw th;
                            }
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                    }
                } catch (Throwable unused4) {
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.yandex.mobile.ads.impl.arf
    public final synchronized void a(String str, arf.a aVar) {
        long length = aVar.a.length;
        if (this.b + length >= this.d) {
            if (arr.b) {
                arr.a("Pruning old cache entries.", new Object[0]);
            }
            long j = this.b;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Iterator<Map.Entry<String, a>> it = this.a.entrySet().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    j = j;
                    break;
                }
                a value = it.next().getValue();
                if (d(value.b).delete()) {
                    this.b -= value.a;
                } else {
                    arr.b("Could not delete cache entry for key=%s, filename=%s", value.b, c(value.b));
                }
                it.remove();
                i++;
                if (this.b + length < this.d * 0.9f) {
                    break;
                }
                j = j;
                it = it;
            }
            if (arr.b) {
                arr.a("pruned %d files, %d bytes, %d ms", Integer.valueOf(i), Long.valueOf(this.b - j), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        }
        File fileD = d(str);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileD));
            a aVar2 = new a(str, aVar);
            if (!aVar2.a(bufferedOutputStream)) {
                bufferedOutputStream.close();
                arr.b("Failed to write header for %s", fileD.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(aVar.a);
            bufferedOutputStream.close();
            a(str, aVar2);
        } catch (IOException unused) {
            if (fileD.delete()) {
                return;
            }
            arr.b("Could not clean up file %s", fileD.getAbsolutePath());
        }
    }

    private synchronized void b(String str) {
        boolean zDelete = d(str).delete();
        a aVar = this.a.get(str);
        if (aVar != null) {
            this.b -= aVar.a;
            this.a.remove(str);
        }
        if (!zDelete) {
            arr.b("Could not delete cache entry for key=%s, filename=%s", str, c(str));
        }
    }

    private static String c(String str) {
        int length = str.length() / 2;
        return String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode());
    }

    private File d(String str) {
        return new File(this.c, c(str));
    }

    private void a(String str, a aVar) {
        if (!this.a.containsKey(str)) {
            this.b += aVar.a;
        } else {
            this.b += aVar.a - this.a.get(str).a;
        }
        this.a.put(str, aVar);
    }

    private static byte[] a(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                break;
            }
            i2 += i3;
        }
        if (i2 == i) {
            return bArr;
        }
        throw new IOException("Expected " + i + " bytes, read " + i2 + " bytes");
    }

    static class a {
        public long a;
        public String b;
        public String c;
        public long d;
        public long e;
        public long f;
        public long g;
        public Map<String, String> h;

        private a() {
        }

        public a(String str, arf.a aVar) {
            this.b = str;
            this.a = aVar.a.length;
            this.c = aVar.b;
            this.d = aVar.c;
            this.e = aVar.d;
            this.f = aVar.e;
            this.g = aVar.f;
            this.h = aVar.g;
        }

        public static a a(InputStream inputStream) throws IOException {
            a aVar = new a();
            if (asc.a(inputStream) != 538247942) {
                throw new IOException();
            }
            aVar.b = asc.c(inputStream);
            String strC = asc.c(inputStream);
            aVar.c = strC;
            if (strC.equals("")) {
                aVar.c = null;
            }
            aVar.d = asc.b(inputStream);
            aVar.e = asc.b(inputStream);
            aVar.f = asc.b(inputStream);
            aVar.g = asc.b(inputStream);
            aVar.h = asc.d(inputStream);
            return aVar;
        }

        public final boolean a(OutputStream outputStream) {
            try {
                asc.a(outputStream, 538247942);
                asc.a(outputStream, this.b);
                asc.a(outputStream, this.c == null ? "" : this.c);
                asc.a(outputStream, this.d);
                asc.a(outputStream, this.e);
                asc.a(outputStream, this.f);
                asc.a(outputStream, this.g);
                Map<String, String> map = this.h;
                if (map != null) {
                    asc.a(outputStream, map.size());
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        asc.a(outputStream, entry.getKey());
                        asc.a(outputStream, entry.getValue());
                    }
                } else {
                    asc.a(outputStream, 0);
                }
                outputStream.flush();
                return true;
            } catch (IOException e) {
                arr.b("%s", e.toString());
                return false;
            }
        }
    }

    private static final class b extends FilterInputStream {
        private int a;

        /* synthetic */ b(InputStream inputStream, byte b) {
            this(inputStream);
        }

        private b(InputStream inputStream) {
            super(inputStream);
            this.a = 0;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read() throws IOException {
            int i = super.read();
            if (i != -1) {
                this.a++;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = super.read(bArr, i, i2);
            if (i3 != -1) {
                this.a += i3;
            }
            return i3;
        }
    }

    private static int e(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    static void a(OutputStream outputStream, int i) throws IOException {
        outputStream.write((i >> 0) & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    static int a(InputStream inputStream) throws IOException {
        return (e(inputStream) << 24) | (e(inputStream) << 0) | 0 | (e(inputStream) << 8) | (e(inputStream) << 16);
    }

    static void a(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) (j >>> 0));
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    static long b(InputStream inputStream) throws IOException {
        return ((((long) e(inputStream)) & 255) << 0) | 0 | ((((long) e(inputStream)) & 255) << 8) | ((((long) e(inputStream)) & 255) << 16) | ((((long) e(inputStream)) & 255) << 24) | ((((long) e(inputStream)) & 255) << 32) | ((((long) e(inputStream)) & 255) << 40) | ((((long) e(inputStream)) & 255) << 48) | ((255 & ((long) e(inputStream))) << 56);
    }

    static void a(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes(C.UTF8_NAME);
        a(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    static String c(InputStream inputStream) throws IOException {
        return new String(a(inputStream, (int) b(inputStream)), C.UTF8_NAME);
    }

    static Map<String, String> d(InputStream inputStream) throws IOException {
        int iA = a(inputStream);
        Map<String, String> mapEmptyMap = iA == 0 ? Collections.emptyMap() : new HashMap<>(iA);
        for (int i = 0; i < iA; i++) {
            mapEmptyMap.put(c(inputStream).intern(), c(inputStream).intern());
        }
        return mapEmptyMap;
    }
}
