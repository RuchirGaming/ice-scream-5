package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.impl.akx;
import com.yandex.mobile.ads.impl.akz;
import com.yandex.mobile.ads.impl.ala;
import com.yandex.mobile.ads.impl.ale;
import com.yandex.mobile.ads.impl.alw;
import com.yandex.mobile.ads.impl.anj;
import com.yandex.mobile.ads.impl.ann;
import com.yandex.mobile.ads.impl.anr;
import com.yandex.mobile.ads.impl.anu;
import com.yandex.mobile.ads.impl.arz;
import com.yandex.mobile.ads.impl.asg;
import com.yandex.mobile.ads.impl.fi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class i {
    private final anr b;
    private final asg e;
    private final alw.b f;
    private final ann a = new ann();
    private final anj c = new anj();
    private final anu d = new anu();

    public i(Context context) {
        this.b = new anr(context);
        alw alwVarA = alw.a(context);
        this.e = alwVarA.b();
        this.f = alwVarA.a();
    }

    public final void a(Set<ala> set, k kVar) {
        if (set.size() == 0) {
            kVar.a(Collections.emptyMap());
        } else {
            new a(this.e, set, kVar).a();
        }
    }

    public final void a(Map<String, Bitmap> map) {
        for (Map.Entry<String, Bitmap> entry : map.entrySet()) {
            String key = entry.getKey();
            Bitmap value = entry.getValue();
            if (value != null) {
                this.f.a(key, value);
            }
        }
    }

    static class a {
        private final asg b;
        private final AtomicInteger c;
        private final Set<ala> d;
        private final k e;
        private final Handler a = new Handler(Looper.getMainLooper());
        private final fi f = new fi();

        a(asg asgVar, Set<ala> set, k kVar) {
            this.b = asgVar;
            this.d = set;
            this.e = kVar;
            this.c = new AtomicInteger(set.size());
        }

        final void a() {
            final HashMap map = new HashMap();
            for (final ala alaVar : this.d) {
                final String strC = alaVar.c();
                final int iB = alaVar.b();
                final int iA = alaVar.a();
                int iB2 = alaVar.b();
                int iA2 = alaVar.a();
                Runtime runtime = Runtime.getRuntime();
                if (((float) Runtime.getRuntime().maxMemory()) - (((float) runtime.totalMemory()) - ((float) runtime.freeMemory())) >= ((float) ((iB2 * iA2) * 4)) + 1048576.0f) {
                    this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.nativeads.i.a.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.b.a(strC, new asg.d() { // from class: com.yandex.mobile.ads.nativeads.i.a.1.1
                                @Override // com.yandex.mobile.ads.impl.aro.a
                                public final void a(arz arzVar) {
                                    a.this.a((Map<String, Bitmap>) map);
                                }

                                @Override // com.yandex.mobile.ads.impl.asg.d
                                public final void a(asg.c cVar) {
                                    String strC2 = alaVar.c();
                                    Bitmap bitmapA = cVar.a();
                                    if (bitmapA != null) {
                                        if (strC2 != null) {
                                            map.put(strC2, bitmapA);
                                        }
                                        a.this.a((Map<String, Bitmap>) map);
                                    }
                                }
                            }, iA, iB);
                        }
                    });
                } else {
                    a(map);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Map<String, Bitmap> map) {
            if (this.c.decrementAndGet() == 0) {
                this.e.a(map);
            }
        }
    }

    public final Set<ala> a(List<ale> list) {
        ala alaVarA;
        HashSet hashSet = new HashSet();
        for (ale aleVar : list) {
            hashSet.addAll(anj.a(aleVar));
            ArrayList arrayList = new ArrayList();
            akx akxVarB = aleVar.b("feedback");
            if (akxVarB != null && (akxVarB.c() instanceof akz) && (alaVarA = ((akz) akxVarB.c()).a()) != null) {
                arrayList.add(alaVarA);
            }
            hashSet.addAll(arrayList);
            hashSet.addAll(this.b.a(aleVar));
            hashSet.addAll(anu.a(aleVar));
        }
        return hashSet;
    }
}
