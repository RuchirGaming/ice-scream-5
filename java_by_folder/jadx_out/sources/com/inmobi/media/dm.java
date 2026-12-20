package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: NativeAdTracker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dm {
    private boolean g;
    private byte h;
    private static final String b = dm.class.getSimpleName();
    static final Map<Context, dj> a = new WeakHashMap();
    private static final Map<Context, Cdo> c = new WeakHashMap();
    private static final Map<View, a> d = new HashMap();
    private static final dj.a e = new dj.a() { // from class: com.inmobi.media.dm.1
        @Override // com.inmobi.media.dj.a
        public final void a(View view, Object obj) {
            ((k) obj).a(view);
        }
    };
    private static final Cdo.a f = new Cdo.a() { // from class: com.inmobi.media.dm.2
        private final Rect a = new Rect();

        @Override // com.inmobi.media.Cdo.a
        public final boolean a(View view, View view2, int i, Object obj) {
            em mediaPlayer;
            if (!(obj instanceof k) || ((k) obj).j) {
                return false;
            }
            if (((view2 instanceof es) && (mediaPlayer = ((es) view2).getMediaPlayer()) != null && 3 != mediaPlayer.a) || view2 == null || view == null || !view2.isShown() || view.getParent() == null || !view2.getGlobalVisibleRect(this.a)) {
                return false;
            }
            long jHeight = ((long) this.a.height()) * ((long) this.a.width());
            long width = ((long) view.getWidth()) * ((long) view.getHeight());
            return width > 0 && jHeight * 100 >= ((long) i) * width;
        }
    };

    /* JADX INFO: compiled from: NativeAdTracker.java */
    public interface a {
        void a(View view, boolean z);
    }

    dm(byte b2) {
        this.h = b2;
    }

    final void a(Context context, View view, k kVar, ez.k kVar2) {
        dj djVarA = a(context, kVar2);
        if (this.h == 0) {
            djVarA.a(view, kVar, kVar2.video.impressionMinPercentageViewed, kVar2.video.impressionMinTimeViewed);
        } else {
            djVarA.a(view, kVar, kVar2.impressionMinPercentageViewed, kVar2.impressionMinTimeViewed);
        }
    }

    private dj a(Context context, ez.k kVar) {
        dj djVar = a.get(context);
        if (djVar == null) {
            if (context instanceof Activity) {
                djVar = new dj(kVar, new di(f, (Activity) context), e);
                if (!this.g) {
                    this.g = true;
                }
            } else {
                djVar = new dj(kVar, new dn(f, kVar), e);
            }
            a.put(context, djVar);
        }
        return djVar;
    }

    final void a(Context context, k kVar) {
        dj djVar = a.get(context);
        if (djVar != null) {
            djVar.a(kVar);
            if (djVar.b()) {
                return;
            }
            a(context);
        }
    }

    final void a(Context context) {
        dj djVarRemove = a.remove(context);
        if (djVarRemove != null) {
            djVarRemove.c();
        }
        if ((context instanceof Activity) && a.isEmpty() && this.g) {
            this.g = false;
        }
    }

    public final void a(Context context, View view, k kVar) {
        Cdo cdo = c.get(context);
        if (cdo != null) {
            cdo.a(kVar);
            if (!cdo.g()) {
                d(context);
            }
        }
        d.remove(view);
    }

    private void d(Context context) {
        Cdo cdoRemove = c.remove(context);
        if (cdoRemove != null) {
            cdoRemove.e();
        }
        if ((context instanceof Activity) && c.isEmpty() && this.g) {
            this.g = false;
        }
    }

    static void b(Context context) {
        dj djVar = a.get(context);
        if (djVar != null) {
            djVar.a();
        }
    }

    static void c(Context context) {
        dj djVar = a.get(context);
        if (djVar != null) {
            djVar.a.f();
            djVar.c.removeCallbacksAndMessages(null);
            djVar.b.clear();
        }
    }

    final void a(Context context, View view, k kVar, a aVar, ez.k kVar2) {
        Cdo dnVar;
        Cdo cdo = c.get(context);
        if (cdo == null) {
            boolean z = context instanceof Activity;
            if (z) {
                dnVar = new di(f, (Activity) context);
            } else {
                dnVar = new dn(f, kVar2);
            }
            dnVar.c = new Cdo.c() { // from class: com.inmobi.media.dm.3
                @Override // com.inmobi.media.Cdo.c
                public final void a(List<View> list, List<View> list2) {
                    for (View view2 : list) {
                        a aVar2 = (a) dm.d.get(view2);
                        if (aVar2 != null) {
                            aVar2.a(view2, true);
                        }
                    }
                    for (View view3 : list2) {
                        a aVar3 = (a) dm.d.get(view3);
                        if (aVar3 != null) {
                            aVar3.a(view3, false);
                        }
                    }
                }
            };
            c.put(context, dnVar);
            if (z && !this.g) {
                this.g = true;
            }
            cdo = dnVar;
        }
        d.put(view, aVar);
        if (this.h == 0) {
            cdo.a(view, kVar, kVar2.video.videoMinPercentagePlay);
        } else {
            cdo.a(view, kVar, kVar2.displayMinPercentageAnimate);
        }
    }
}
