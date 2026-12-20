package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.yandex.mobile.ads.AdEventListener;
import com.yandex.mobile.ads.AdRequest;
import com.yandex.mobile.ads.AdSize;
import com.yandex.mobile.ads.VideoController;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class e extends RelativeLayout {
    private final a a;
    private final f b;
    private AdSize c;

    protected abstract a a(Context context, c cVar, ei eiVar);

    public void pause() {
    }

    public void resume() {
    }

    public e(Context context) {
        this(context, null);
    }

    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public e(Context context, AttributeSet attributeSet, int i) {
        f aVar;
        super(context, attributeSet, i);
        ei eiVar = new ei();
        c cVar = new c(context, eiVar);
        a aVarA = a(context, cVar, eiVar);
        this.a = aVarA;
        cVar.a(aVarA.s());
        a aVar2 = this.a;
        if (isInEditMode()) {
            aVar = new g.b();
        } else {
            aVar = new g.a(aVar2);
        }
        this.b = aVar;
        aVar.a(context, this);
    }

    public void loadAd(AdRequest adRequest) {
        this.a.a(adRequest);
    }

    public void setAdEventListener(AdEventListener adEventListener) {
        this.a.a(adEventListener);
    }

    public VideoController getVideoController() {
        return this.a.i();
    }

    public AdEventListener getAdEventListener() {
        return this.a.j();
    }

    public void setAutoRefreshEnabled(boolean z) {
        this.a.a(z);
    }

    public void setAdSize(AdSize adSize) {
        this.c = adSize;
        this.a.b(com.yandex.mobile.ads.a.a(adSize));
    }

    public AdSize getAdSize() {
        return this.c;
    }

    public void setBlockId(String str) {
        this.a.a_(str);
    }

    public String getBlockId() {
        return this.a.r();
    }

    public void destroy() {
        if (fc.a((ag) this.a)) {
            return;
        }
        this.a.e();
    }

    public void shouldOpenLinksInApp(boolean z) {
        this.a.a_(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getClass();
        f fVar = this.b;
        getContext();
        fVar.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getClass();
        f fVar = this.b;
        getContext();
        fVar.b();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        Integer.valueOf(i);
        Integer.valueOf(getVisibility());
        a((i == 0 && getVisibility() == 0) ? 0 : 8);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        Integer.valueOf(i);
        ht htVarA = hs.a().a(getContext());
        if (!(htVarA != null && htVarA.o()) || this == view) {
            a(i);
        }
    }

    private void a(int i) {
        if (fc.a((ag) this.a)) {
            return;
        }
        this.b.a(i);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!fc.a((ag) this.a)) {
            setVisibility(this.a.c() ? 0 : 8);
        }
        configuration.toString();
    }
}
