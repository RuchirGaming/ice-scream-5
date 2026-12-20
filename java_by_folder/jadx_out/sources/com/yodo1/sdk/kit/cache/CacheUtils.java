package com.yodo1.sdk.kit.cache;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
class CacheUtils {
    private static final String a = "CacheUtils";

    CacheUtils() {
    }

    static int a(YCacheUtils.CacheEntity cacheEntity) {
        if (cacheEntity == null) {
            return 1;
        }
        byte[] bArr = cacheEntity.a;
        if (bArr != null) {
            return 8 + bArr.length;
        }
        return 8;
    }

    @Deprecated
    static int a(Yodo1Cache.CacheEntity cacheEntity) {
        if (cacheEntity == null) {
            return 1;
        }
        byte[] bArr = cacheEntity.a;
        if (bArr != null) {
            return 8 + bArr.length;
        }
        return 8;
    }

    static Bitmap a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }

    static String a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(C.UTF8_NAME));
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return String.valueOf(str.hashCode());
        }
    }

    static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                Log.e(a, "", e);
            }
        }
    }

    static byte[] a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        a((Closeable) byteArrayOutputStream);
        return byteArray;
    }

    static byte[] a(Object obj) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        byte[] byteArray = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(obj);
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (Exception e) {
                    e = e;
                    Log.e(a, "", e);
                }
            } catch (Throwable th) {
                th = th;
                objectOutputStream2 = objectOutputStream;
                a((Closeable) objectOutputStream2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            objectOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            a((Closeable) objectOutputStream2);
            throw th;
        }
        a((Closeable) objectOutputStream);
        return byteArray;
    }

    static Object b(byte[] bArr) throws Throwable {
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2 = null;
        Object object = null;
        try {
            objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr));
            try {
                try {
                    object = objectInputStream.readObject();
                } catch (Exception e) {
                    e = e;
                    Log.e(a, "", e);
                }
            } catch (Throwable th) {
                th = th;
                objectInputStream2 = objectInputStream;
                a((Closeable) objectInputStream2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            a((Closeable) objectInputStream2);
            throw th;
        }
        a((Closeable) objectInputStream);
        return object;
    }

    static boolean b(YCacheUtils.CacheEntity cacheEntity) {
        return (cacheEntity == null || cacheEntity.b == 0 || System.currentTimeMillis() <= cacheEntity.b) ? false : true;
    }

    @Deprecated
    static boolean b(Yodo1Cache.CacheEntity cacheEntity) {
        return (cacheEntity == null || cacheEntity.b == 0 || System.currentTimeMillis() <= cacheEntity.b) ? false : true;
    }
}
