package com.yandex.mobile.ads.mediation.banner;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.yandex.mobile.ads.impl.bk;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class g {
    private final Handler a = new Handler(Looper.getMainLooper());
    private final WeakReference<ViewGroup> b;
    private final bk<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> c;

    g(ViewGroup viewGroup, bk<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> bkVar) {
        this.b = new WeakReference<>(viewGroup);
        this.c = bkVar;
    }

    final void a(final View view) {
        this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.mediation.banner.g.1
            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup = (ViewGroup) g.this.b.get();
                if (viewGroup == null || viewGroup.indexOfChild(view) != -1) {
                    return;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(13);
                viewGroup.addView(view, layoutParams);
                viewGroup.setVisibility(0);
                view.setVisibility(0);
                final g gVar = g.this;
                final View view2 = view;
                view2.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.yandex.mobile.ads.mediation.banner.g.2
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        if (!view2.isShown()) {
                            return true;
                        }
                        view2.getViewTreeObserver().removeOnPreDrawListener(this);
                        g.this.c.c(view2.getContext());
                        g.this.a.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.mediation.banner.g.2.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                g.c(g.this);
                            }
                        }, 50L);
                        return true;
                    }
                });
            }
        });
    }

    static /* synthetic */ void c(g gVar) {
        int childCount;
        ViewGroup viewGroup = gVar.b.get();
        if (viewGroup == null || viewGroup.getChildCount() <= 0 || (childCount = viewGroup.getChildCount() - 1) <= 0) {
            return;
        }
        viewGroup.removeViews(0, childCount);
    }
}
