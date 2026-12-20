package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class asg {
    private final arn a;
    private final b c;
    private Runnable g;
    private int b = 100;
    private final HashMap<String, a> d = new HashMap<>();
    private final HashMap<String, a> e = new HashMap<>();
    private final Handler f = new Handler(Looper.getMainLooper());

    public interface b {
        Bitmap a(String str);

        void a(String str, Bitmap bitmap);
    }

    public interface d extends aro.a {
        void a(c cVar);
    }

    static /* synthetic */ Runnable b(asg asgVar) {
        asgVar.g = null;
        return null;
    }

    public asg(arn arnVar, b bVar) {
        this.a = arnVar;
        this.c = bVar;
    }

    public c a(String str, d dVar, int i, int i2) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            final String strA = a(str, i, i2, scaleType);
            Bitmap bitmapA = this.c.a(strA);
            if (bitmapA != null) {
                c cVar = new c(bitmapA, str, null, null);
                dVar.a(cVar);
                return cVar;
            }
            c cVar2 = new c(null, str, strA, dVar);
            dVar.a(cVar2);
            a aVar = this.d.get(strA);
            if (aVar != null) {
                aVar.a(cVar2);
                return cVar2;
            }
            ash ashVar = new ash(str, new aro.b<Bitmap>() { // from class: com.yandex.mobile.ads.impl.asg.1
                @Override // com.yandex.mobile.ads.impl.aro.b
                public final /* bridge */ /* synthetic */ void a(Object obj) {
                    asg.this.a(strA, (Bitmap) obj);
                }
            }, i, i2, scaleType, Bitmap.Config.RGB_565, new aro.a() { // from class: com.yandex.mobile.ads.impl.asg.2
                @Override // com.yandex.mobile.ads.impl.aro.a
                public final void a(arz arzVar) {
                    asg.this.a(strA, arzVar);
                }
            });
            this.a.a((arm) ashVar);
            this.d.put(strA, new a(ashVar, cVar2));
            return cVar2;
        }
        throw new IllegalStateException("ImageLoader must be invoked from the main thread.");
    }

    protected final void a(String str, Bitmap bitmap) {
        this.c.a(str, bitmap);
        a aVarRemove = this.d.remove(str);
        if (aVarRemove != null) {
            aVarRemove.c = bitmap;
            a(str, aVarRemove);
        }
    }

    protected final void a(String str, arz arzVar) {
        a aVarRemove = this.d.remove(str);
        if (aVarRemove != null) {
            aVarRemove.a(arzVar);
            a(str, aVarRemove);
        }
    }

    public class c {
        private Bitmap b;
        private final d c;
        private final String d;
        private final String e;

        public c(Bitmap bitmap, String str, String str2, d dVar) {
            this.b = bitmap;
            this.e = str;
            this.d = str2;
            this.c = dVar;
        }

        public final Bitmap a() {
            return this.b;
        }
    }

    private class a {
        private final arm<?> b;
        private Bitmap c;
        private arz d;
        private final LinkedList<c> e;

        public a(arm<?> armVar, c cVar) {
            LinkedList<c> linkedList = new LinkedList<>();
            this.e = linkedList;
            this.b = armVar;
            linkedList.add(cVar);
        }

        public final void a(arz arzVar) {
            this.d = arzVar;
        }

        public final arz a() {
            return this.d;
        }

        public final void a(c cVar) {
            this.e.add(cVar);
        }
    }

    private void a(String str, a aVar) {
        this.e.put(str, aVar);
        if (this.g == null) {
            Runnable runnable = new Runnable() { // from class: com.yandex.mobile.ads.impl.asg.3
                @Override // java.lang.Runnable
                public final void run() {
                    for (a aVar2 : asg.this.e.values()) {
                        for (c cVar : aVar2.e) {
                            if (cVar.c != null) {
                                if (aVar2.a() == null) {
                                    cVar.b = aVar2.c;
                                    cVar.c.a(cVar);
                                } else {
                                    cVar.c.a(aVar2.a());
                                }
                            }
                        }
                    }
                    asg.this.e.clear();
                    asg.b(asg.this);
                }
            };
            this.g = runnable;
            this.f.postDelayed(runnable, this.b);
        }
    }

    public String a(String str, int i, int i2, ImageView.ScaleType scaleType) {
        return "#W" + i + "#H" + i2 + "#S" + scaleType.ordinal() + str;
    }
}
