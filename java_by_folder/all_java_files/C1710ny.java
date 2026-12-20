package com.yandex.metrica.impl.ob;

import com.ironsource.sdk.constants.Constants;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ny, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1710ny<K, V> {
    private final LinkedHashMap<K, V> a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    public C1710ny(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.c = i;
        this.a = new LinkedHashMap<>(0, 0.75f, true);
    }

    private void a(int i) {
        Map.Entry<K, V> next;
        while (this.b > i && !this.a.isEmpty() && (next = this.a.entrySet().iterator().next()) != null) {
            K key = next.getKey();
            V value = next.getValue();
            this.a.remove(key);
            this.b -= d(key, value);
            this.f++;
            a(key, value);
        }
        if (this.b < 0 || (this.a.isEmpty() && this.b != 0)) {
            throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
        }
    }

    private int d(K k, V v) {
        int iC = c(k, v);
        if (iC >= 0) {
            return iC;
        }
        throw new IllegalStateException("Negative size: " + k + Constants.RequestParameters.EQUAL + v);
    }

    protected V a(K k) {
        return null;
    }

    protected void a(K k, V v) {
    }

    public final synchronized V b(K k) {
        try {
            if (k == null) {
                throw new NullPointerException("key == null");
            }
            V v = this.a.get(k);
            if (v != null) {
                this.g++;
                return v;
            }
            this.h++;
            V vA = a(k);
            if (vA != null) {
                this.e++;
                this.b += d(k, vA);
                this.a.put(k, vA);
                a(this.c);
            }
            return vA;
        } catch (Throwable th) {
            throw th;
        }
    }

    protected int c(K k, V v) {
        throw null;
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.g;
        i2 = this.h + i;
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.c), Integer.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public final synchronized V b(K k, V v) {
        V vPut;
        try {
            if (k != null && v != null) {
                this.d++;
                this.b += d(k, v);
                vPut = this.a.put(k, v);
                if (vPut != null) {
                    this.b -= d(k, vPut);
                }
                a(this.c);
            } else {
                throw new NullPointerException("key == null || value == null");
            }
        } catch (Throwable th) {
            throw th;
        }
        return vPut;
    }

    public final synchronized void a() {
        a(-1);
    }
}
