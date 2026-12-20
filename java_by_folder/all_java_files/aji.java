package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.yandex.mobile.ads.nativeads.Rating;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aji implements View.OnTouchListener {
    private static volatile aji a;
    private static final Object b = new Object();
    private final Handler c = new Handler();
    private final GestureDetector d;
    private boolean e;

    public static aji a(Context context) {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new aji(context);
                }
            }
        }
        return a;
    }

    private aji(Context context) {
        this.d = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener()) { // from class: com.yandex.mobile.ads.impl.aji.1
            @Override // android.view.GestureDetector
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                return super.onTouchEvent(motionEvent);
            }
        };
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(final View view, MotionEvent motionEvent) {
        if (!(view instanceof TextView) && !(view instanceof Rating)) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            if (view != null && !this.e) {
                view.setAlpha(view.getAlpha() / 2.0f);
                this.e = true;
            }
            this.c.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.aji.2
                @Override // java.lang.Runnable
                public final void run() {
                    aji.a(aji.this, view);
                }
            }, 100L);
        }
        return this.d.onTouchEvent(motionEvent);
    }

    static /* synthetic */ void a(aji ajiVar, View view) {
        if (view == null || !ajiVar.e) {
            return;
        }
        view.setAlpha(view.getAlpha() * 2.0f);
        ajiVar.e = false;
    }
}
