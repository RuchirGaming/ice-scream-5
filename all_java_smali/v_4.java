package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.yandex.mobile.ads.nativeads.bg;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class v<T extends bg> extends FrameLayout {
    private T a;

    public v(Context context) {
        super(context);
    }

    public v(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public v(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    protected final void a(T t) {
        this.a = t;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        T t = this.a;
        if (t != null) {
            t.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        T t = this.a;
        if (t != null) {
            t.c();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        Integer.valueOf(i);
        Integer.valueOf(getVisibility());
        a((i == 0 && getVisibility() == 0) ? 0 : 8);
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        Integer.valueOf(i);
        a((i == 0 && isShown()) ? 0 : 8);
    }

    private void a(int i) {
        T t = this.a;
        if (t != null) {
            t.a(i);
        }
    }

    public T getNativeAd() {
        return this.a;
    }
}
