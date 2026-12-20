package com.bytedance.sdk.openadsdk.j.a;

import android.text.TextUtils;
import android.util.LruCache;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.b.d;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.i;
import com.bytedance.sdk.openadsdk.utils.q;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: GifCache.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    private static String a;
    private static volatile a e;
    private WeakHashMap<String, String> b = new WeakHashMap<>();
    private final LruCache<String, C0069a> d = new LruCache<String, C0069a>(5242880) { // from class: com.bytedance.sdk.openadsdk.j.a.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, C0069a c0069a) {
            int length = c0069a.a != null ? 0 + c0069a.a.length : 0;
            return length == 0 ? super.sizeOf(str, c0069a) : length;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z, String str, C0069a c0069a, C0069a c0069a2) {
            super.entryRemoved(z, str, c0069a, c0069a2);
            if (!z || c0069a == null) {
                return;
            }
            c0069a.a = null;
        }
    };
    private final com.bytedance.sdk.openadsdk.b.a c = new d();

    public static a a() {
        if (e == null) {
            synchronized (a.class) {
                if (e == null) {
                    e = new a();
                }
            }
        }
        return e;
    }

    private a() {
    }

    public synchronized void a(String str, byte[] bArr) {
        b(str, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0081 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:25:0x0067, B:27:0x0073, B:29:0x007b, B:31:0x0081, B:32:0x0084, B:33:0x0087), top: B:54:0x0067 }] */
    public synchronized void b(String str, byte[] bArr) {
        File file;
        File file2;
        FileOutputStream fileOutputStream;
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a(bArr)) {
                try {
                    this.d.put(str, new C0069a(bArr));
                } catch (Throwable th) {
                    q.c("GifCache", "gifCache mLruCache.put error ", th);
                }
                file = new File(b(), str);
                if (file.exists() || !file.isFile() || file.length() <= 0) {
                    file2 = new File(file + ".tmp");
                    file2.delete();
                    FileOutputStream fileOutputStream2 = null;
                    try {
                        try {
                            file2.createNewFile();
                            fileOutputStream = new FileOutputStream(file2);
                            try {
                                fileOutputStream.write(bArr);
                                fileOutputStream.flush();
                                if (file2.exists() && file2.length() > 0) {
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                    file2.renameTo(file);
                                }
                                this.c.a(file);
                                fileOutputStream.close();
                            } catch (Throwable unused) {
                                fileOutputStream2 = fileOutputStream;
                                try {
                                    file2.delete();
                                    file.delete();
                                    if (fileOutputStream2 != null) {
                                        fileOutputStream2.close();
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    if (fileOutputStream2 != null) {
                                        try {
                                            fileOutputStream2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th2;
                                }
                            }
                        } catch (Throwable unused3) {
                        }
                    } catch (IOException unused4) {
                    }
                    return;
                }
                return;
            }
            file = new File(b(), str);
            if (file.exists()) {
            }
            file2 = new File(file + ".tmp");
            file2.delete();
            FileOutputStream fileOutputStream3 = null;
            file2.createNewFile();
            fileOutputStream = new FileOutputStream(file2);
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            if (file2.exists()) {
                if (file.exists()) {
                    file.delete();
                }
                file2.renameTo(file);
            }
            this.c.a(file);
            fileOutputStream.close();
            return;
            throw th;
        }
    }

    private boolean a(byte[] bArr) {
        return bArr != null && bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }

    public synchronized File a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(b(), str);
        if (!file.exists() || file.length() <= 0) {
            return null;
        }
        return file;
    }

    public synchronized C0069a b(String str) {
        FileInputStream fileInputStream;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C0069a c0069a = this.d.get(str);
        if (c0069a != null) {
            return c0069a;
        }
        File file = new File(b(), str);
        if (file.exists()) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Long.valueOf(file.length()).intValue());
                    fileInputStream.getChannel().read(byteBufferAllocate);
                    byte[] bArrArray = byteBufferAllocate.array();
                    try {
                        C0069a c0069a2 = new C0069a(bArrArray);
                        try {
                            fileInputStream.close();
                        } catch (IOException unused) {
                        }
                        return c0069a2;
                    } catch (Throwable unused2) {
                        if (bArrArray != null) {
                            C0069a c0069a3 = new C0069a(bArrArray);
                            this.d.put(str, c0069a3);
                            try {
                                fileInputStream.close();
                            } catch (IOException unused3) {
                            }
                            return c0069a3;
                        }
                        try {
                            fileInputStream.close();
                        } catch (IOException unused4) {
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        q.c("GifCache", "gifCache get error ", th);
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        }
        return null;
    }

    public synchronized String a(String str, int i, int i2, ImageView.ScaleType scaleType) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("https")) {
            str = str.replaceFirst("https", "http");
        }
        String str2 = this.b.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String strA = i.a(str);
        this.b.put(str, strA);
        return strA;
    }

    private static String b() {
        if (TextUtils.isEmpty(a)) {
            File file = new File(com.bytedance.sdk.adnet.a.b(n.a()), "diskGif");
            file.mkdirs();
            a = file.getAbsolutePath();
        }
        return a;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.j.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GifCache.java */
    public static class C0069a {
        byte[] a;

        public C0069a(byte[] bArr) {
            this.a = bArr;
        }
    }
}
