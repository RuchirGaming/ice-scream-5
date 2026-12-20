package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class alw {
    private static final Object a = new Object();
    private static volatile alw b;
    private final asg c;
    private final b d;
    private final alv e;

    public interface b {
        Bitmap a(String str);

        void a(String str, Bitmap bitmap);
    }

    public static alw a(Context context) {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new alw(context);
                }
            }
        }
        return b;
    }

    private alw(Context context) {
        LruCache<String, Bitmap> lruCache = new LruCache<String, Bitmap>(fi.a(context)) { // from class: com.yandex.mobile.ads.impl.alw.1
            @Override // android.util.LruCache
            protected final /* synthetic */ int sizeOf(String str, Bitmap bitmap) {
                String str2 = str;
                Bitmap bitmap2 = bitmap;
                if (bitmap2 != null) {
                    return bitmap2.getByteCount() / 1024;
                }
                return super.sizeOf(str2, null);
            }
        };
        arn arnVarA = ce.a(context, 4);
        arnVarA.a();
        a aVar = new a(lruCache);
        alt altVar = new alt();
        this.d = new alx(lruCache, altVar);
        alv alvVar = new alv(fk.i(context));
        this.e = alvVar;
        this.c = new alu(arnVarA, aVar, altVar, alvVar);
    }

    public final b a() {
        return this.d;
    }

    public final asg b() {
        return this.c;
    }

    static class a implements asg.b {
        private final LruCache<String, Bitmap> a;

        a(LruCache<String, Bitmap> lruCache) {
            this.a = lruCache;
        }

        @Override // com.yandex.mobile.ads.impl.asg.b
        public final Bitmap a(String str) {
            return this.a.get(str);
        }

        @Override // com.yandex.mobile.ads.impl.asg.b
        public final void a(String str, Bitmap bitmap) {
            this.a.put(str, bitmap);
        }
    }
}
