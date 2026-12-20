package com.yodo1.sdk.kit.cache;

import android.graphics.Bitmap;
import android.util.LruCache;
import java.io.Serializable;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class Yodo1Cache {
    private static Yodo1Cache b;
    private LruCache<String, CacheEntity> a;

    static class CacheEntity implements Serializable {
        private static final long serialVersionUID = -5137353261556372905L;
        byte[] a;
        long b;

        private CacheEntity(byte[] bArr, long j) {
            this.a = bArr;
            this.b = j;
        }
    }

    private Yodo1Cache() {
        a();
    }

    private CacheEntity a(String str) {
        String strA = CacheUtils.a(str);
        CacheEntity cacheEntity = this.a.get(strA);
        if (!CacheUtils.b(cacheEntity)) {
            return cacheEntity;
        }
        this.a.remove(strA);
        return null;
    }

    private synchronized void a() {
        if (this.a == null) {
            this.a = new LruCache<String, CacheEntity>(this, (int) (Runtime.getRuntime().maxMemory() / 8)) { // from class: com.yodo1.sdk.kit.cache.Yodo1Cache.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.util.LruCache
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int sizeOf(String str, CacheEntity cacheEntity) {
                    return CacheUtils.a(cacheEntity);
                }
            };
        }
    }

    private void a(String str, CacheEntity cacheEntity) {
        this.a.put(CacheUtils.a(str), cacheEntity);
    }

    public static Yodo1Cache getmInstanche() {
        if (b == null) {
            b = new Yodo1Cache();
        }
        return b;
    }

    public synchronized void clear() {
        this.a.evictAll();
    }

    public Bitmap getAsBitmap(String str) {
        byte[] asBytes = getAsBytes(str);
        if (asBytes != null) {
            return CacheUtils.a(asBytes);
        }
        return null;
    }

    public byte[] getAsBytes(String str) {
        CacheEntity cacheEntityA = a(str);
        if (cacheEntityA != null) {
            return cacheEntityA.a;
        }
        return null;
    }

    public Serializable getAsSerializable(String str) {
        byte[] asBytes = getAsBytes(str);
        if (asBytes != null) {
            return (Serializable) CacheUtils.b(asBytes);
        }
        return null;
    }

    public String getAsString(String str) {
        byte[] asBytes = getAsBytes(str);
        if (asBytes != null) {
            return new String(asBytes);
        }
        return null;
    }

    public void put(String str, Bitmap bitmap) {
        put(str, bitmap, 0L);
    }

    public void put(String str, Bitmap bitmap, long j) {
        put(str, CacheUtils.a(bitmap), j);
    }

    public void put(String str, Serializable serializable) {
        put(str, serializable, 0L);
    }

    public void put(String str, Serializable serializable, long j) {
        put(str, CacheUtils.a(serializable), j);
    }

    public void put(String str, String str2) {
        put(str, str2, 0L);
    }

    public void put(String str, String str2, long j) {
        put(str, str2.getBytes(), j);
    }

    public void put(String str, byte[] bArr) {
        put(str, bArr, 0L);
    }

    public void put(String str, byte[] bArr, long j) {
        if (bArr == null) {
            return;
        }
        a(str, new CacheEntity(bArr, j));
    }

    public synchronized void remove(String str) {
        this.a.remove(CacheUtils.a(str));
    }

    public long size() {
        return this.a.size();
    }
}
