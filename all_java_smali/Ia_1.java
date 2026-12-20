package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Ia {
    public static String a(String str) {
        try {
            return a(str.getBytes(com.google.android.exoplayer2.C.UTF8_NAME));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] b(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    C1818sd.a((Closeable) gZIPOutputStream);
                    C1818sd.a((Closeable) byteArrayOutputStream2);
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C1818sd.a((Closeable) gZIPOutputStream);
                    C1818sd.a((Closeable) byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
        }
    }

    public static String c(String str) {
        try {
            return new String(b(str), com.google.android.exoplayer2.C.UTF8_NAME);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] d(byte[] bArr) throws Throwable {
        Throwable th;
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
                try {
                    byte[] bArrA = a(gZIPInputStream);
                    C1818sd.a((Closeable) gZIPInputStream);
                    C1818sd.a((Closeable) byteArrayInputStream2);
                    return bArrA;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayInputStream = byteArrayInputStream2;
                    C1818sd.a((Closeable) gZIPInputStream);
                    C1818sd.a((Closeable) byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                gZIPInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            gZIPInputStream = null;
        }
    }

    public static String a(byte[] bArr) {
        try {
            return Base64.encodeToString(b(bArr), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] c(Context context, File file) {
        Throwable th;
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    fileLockLock = channel.lock(0L, Long.MAX_VALUE, true);
                    try {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) file.length());
                        channel.read(byteBufferAllocate);
                        byteBufferAllocate.flip();
                        byte[] bArrArray = byteBufferAllocate.array();
                        a(file.getAbsolutePath(), fileLockLock);
                        C1818sd.a((Closeable) randomAccessFile);
                        return bArrArray;
                    } catch (IOException | SecurityException unused) {
                        a(file.getAbsolutePath(), fileLockLock);
                        C1818sd.a((Closeable) randomAccessFile);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            C1490ft.a().reportError("error_during_file_reading", th);
                            return null;
                        } finally {
                            a(file.getAbsolutePath(), fileLockLock);
                            C1818sd.a((Closeable) randomAccessFile);
                        }
                    }
                } catch (IOException | SecurityException unused2) {
                    fileLockLock = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileLockLock = null;
                }
            } catch (IOException | SecurityException unused3) {
                randomAccessFile = null;
                fileLockLock = null;
            }
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = null;
            fileLockLock = null;
        }
    }

    public static byte[] a(InputStream inputStream) throws IOException {
        return a(inputStream, Integer.MAX_VALUE);
    }

    public static byte[] a(InputStream inputStream, int i) throws IOException {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        while (true) {
            try {
                int i3 = inputStream.read(bArr);
                if (-1 == i3 || i2 > i) {
                    break;
                    break;
                }
                if (i3 > 0) {
                    byteArrayOutputStream.write(bArr, 0, i3);
                    i2 += i3;
                }
            } catch (Throwable th) {
                C1818sd.a((Closeable) byteArrayOutputStream);
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C1818sd.a((Closeable) byteArrayOutputStream);
        return byteArray;
    }

    public static byte[] d(String str) {
        FileInputStream fileInputStream;
        byte[] bArrA = null;
        if (str != null) {
            try {
                new File(str);
                fileInputStream = new FileInputStream(str);
                try {
                    bArrA = a(fileInputStream);
                    C1818sd.a((Closeable) fileInputStream);
                } catch (Throwable unused) {
                    C1818sd.a((Closeable) fileInputStream);
                }
            } catch (Throwable unused2) {
                fileInputStream = null;
            }
        }
        return bArrA;
    }

    public static String a(Context context, File file) {
        String str;
        byte[] bArrC = c(context, file);
        if (bArrC != null) {
            try {
                str = new String(bArrC, com.google.android.exoplayer2.C.UTF8_NAME);
            } catch (UnsupportedEncodingException e) {
                String str2 = new String(bArrC);
                C1490ft.a().reportError("read_share_file_with_unsupported_encoding", e);
                return str2;
            }
        } else {
            str = null;
        }
        return str;
    }

    public static byte[] b(String str) {
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(Base64.decode(str, 0));
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
                try {
                    byte[] bArrA = a(gZIPInputStream);
                    C1818sd.a((Closeable) gZIPInputStream);
                    C1818sd.a((Closeable) byteArrayInputStream2);
                    return bArrA;
                } catch (Throwable unused) {
                    byteArrayInputStream = byteArrayInputStream2;
                    try {
                        return new byte[0];
                    } finally {
                        C1818sd.a((Closeable) gZIPInputStream);
                        C1818sd.a((Closeable) byteArrayInputStream);
                    }
                }
            } catch (Throwable unused2) {
                gZIPInputStream = null;
            }
        } catch (Throwable unused3) {
            gZIPInputStream = null;
        }
    }

    public static void a(String str, FileLock fileLock) {
        if (fileLock == null || !fileLock.isValid()) {
            return;
        }
        try {
            fileLock.release();
        } catch (IOException unused) {
        }
    }

    public static void a(Context context, String str, String str2) {
        try {
            if (b()) {
                a(str2, str, context.openFileOutput(str, 0));
                b(context, context.getFileStreamPath(str));
            } else {
                a(str2, str, context.openFileOutput(str, 1));
            }
        } catch (FileNotFoundException unused) {
        }
    }

    private static void c(Context context, String str) {
        try {
            File file = new File(context.getNoBackupFilesDir(), str);
            if (file.exists() && file.canWrite()) {
                file.delete();
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, String str) {
        if (b()) {
            c(context, str);
        }
        b(context, str);
    }

    private static void b(Context context, String str) {
        try {
            File file = new File(context.getFileStreamPath(str).getAbsolutePath());
            if (file.exists() && file.canWrite()) {
                file.delete();
            }
        } catch (Throwable unused) {
        }
    }

    public static byte[] c(byte[] bArr) {
        try {
            return MessageDigest.getInstance("MD5").digest(bArr);
        } catch (NoSuchAlgorithmException unused) {
            return new byte[0];
        }
    }

    public static void a(String str, String str2, FileOutputStream fileOutputStream) {
        try {
            FileChannel channel = fileOutputStream.getChannel();
            FileLock fileLockLock = channel.lock();
            byte[] bytes = str.getBytes(com.google.android.exoplayer2.C.UTF8_NAME);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length);
            byteBufferAllocate.put(bytes);
            byteBufferAllocate.flip();
            channel.write(byteBufferAllocate);
            channel.force(true);
            a(str2, fileLockLock);
            C1818sd.a((Closeable) fileOutputStream);
        } catch (IOException unused) {
            a(str2, (FileLock) null);
            C1818sd.a((Closeable) fileOutputStream);
        } catch (Throwable th) {
            a(str2, (FileLock) null);
            C1818sd.a((Closeable) fileOutputStream);
            throw th;
        }
    }

    public static void b(Context context, String str, String str2) {
        File file = new File(context.getNoBackupFilesDir(), str);
        try {
            a(str2, str, new FileOutputStream(file));
            b(context, file);
        } catch (FileNotFoundException unused) {
        }
    }

    public static void b(Context context, File file) {
        if (file.exists()) {
            file.setReadable(true, false);
            if (b()) {
                new File(context.getApplicationInfo().dataDir).setExecutable(true, false);
                return;
            }
            return;
        }
        C1490ft.a().reportEvent("make_non_existed_world_readable", new Ha(file, context));
    }

    private static boolean b() {
        return C1818sd.a(24);
    }

    public static void a(HttpURLConnection httpURLConnection, C1831sq.a.b bVar, String str, int i) {
        try {
            bVar.b(a(httpURLConnection.getInputStream(), i));
        } catch (IOException unused) {
        }
        try {
            bVar.a(a(httpURLConnection.getErrorStream(), i));
        } catch (IOException unused2) {
        }
    }

    public static boolean a() {
        return C1818sd.a(21);
    }
}
