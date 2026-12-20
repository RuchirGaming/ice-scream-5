package com.yandex.mobile.ads.nativeads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import com.yandex.mobile.ads.impl.aiw;
import com.yandex.mobile.ads.impl.aix;
import com.yandex.mobile.ads.impl.aiz;
import com.yandex.mobile.ads.impl.aoo;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class bu {
    private final aoo a = new aoo();
    private final aiw b = aix.a();
    private b c;
    private aiz d;
    private a e;

    interface b {
        void a();

        void b();
    }

    bu() {
    }

    final void a(View view, b bVar) {
        this.c = bVar;
        b(view.getContext());
        Context contextA = aoo.a(view.getContext());
        if (contextA != null) {
            this.d = new c(contextA);
            this.e = new a(view);
            this.b.a(contextA, this.d);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.e);
        }
    }

    final void a(Context context) {
        this.c = null;
        b(context);
    }

    private void b(Context context) {
        aiz aizVar = this.d;
        if (aizVar != null) {
            this.b.b(context, aizVar);
        }
        a aVar = this.e;
        if (aVar != null) {
            aVar.a();
        }
    }

    private class c implements aiz {
        private final WeakReference<Context> b;

        c(Context context) {
            this.b = new WeakReference<>(context);
        }

        @Override // com.yandex.mobile.ads.impl.aiz
        public final void a(Activity activity) {
            Context context = this.b.get();
            if (context == null || !context.equals(activity) || bu.this.c == null) {
                return;
            }
            bu.this.c.a();
        }

        @Override // com.yandex.mobile.ads.impl.aiz
        public final void b(Activity activity) {
            Context context = this.b.get();
            if (context == null || !context.equals(activity) || bu.this.c == null) {
                return;
            }
            bu.this.c.b();
        }
    }

    private class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private final WeakReference<View> b;

        a(View view) {
            this.b = new WeakReference<>(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            Integer numValueOf;
            View view = this.b.get();
            if (view == null || view.getTag() == (numValueOf = Integer.valueOf(view.getVisibility()))) {
                return;
            }
            view.setTag(numValueOf);
            if (bu.this.c != null) {
                if (numValueOf.intValue() == 0) {
                    bu.this.c.a();
                } else {
                    bu.this.c.b();
                }
            }
        }

        final void a() {
            View view;
            if (Build.VERSION.SDK_INT < 16 || (view = this.b.get()) == null) {
                return;
            }
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }
}
