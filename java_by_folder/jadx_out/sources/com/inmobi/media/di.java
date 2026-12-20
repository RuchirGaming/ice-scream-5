package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: DecorViewVisibilityTracker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class di extends Cdo {
    private static final String a = di.class.getSimpleName();
    private ViewTreeObserver.OnPreDrawListener d;
    private final WeakReference<View> e;

    @Override // com.inmobi.media.Cdo
    protected final int a() {
        return 100;
    }

    @Override // com.inmobi.media.Cdo
    protected final void b() {
    }

    di(Cdo.a aVar, Activity activity) {
        super(aVar);
        View decorView = activity.getWindow().getDecorView();
        this.e = new WeakReference<>(decorView);
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.inmobi.media.di.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    di.this.h();
                    return true;
                }
            };
            this.d = onPreDrawListener;
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
        }
    }

    private void i() {
        View view = this.e.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.d);
            }
        }
    }

    @Override // com.inmobi.media.Cdo
    protected final void e() {
        i();
        super.e();
    }

    @Override // com.inmobi.media.Cdo
    public final void c() {
        if (this.b) {
            return;
        }
        i();
        super.c();
    }

    @Override // com.inmobi.media.Cdo
    public final void d() {
        if (this.b) {
            View view = this.e.get();
            if (view != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnPreDrawListener(this.d);
                }
            }
            super.d();
        }
    }
}
