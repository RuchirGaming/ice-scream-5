package com.yandex.mobile.ads;

import android.content.Context;
import android.util.AttributeSet;
import com.yandex.mobile.ads.impl.e;
import com.yandex.mobile.ads.impl.ei;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class AdView extends e {
    public AdView(Context context) {
        super(context);
    }

    public AdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final void loadAd(AdRequest adRequest) {
        super.loadAd(adRequest);
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final void setAdEventListener(AdEventListener adEventListener) {
        super.setAdEventListener(adEventListener);
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final AdEventListener getAdEventListener() {
        return super.getAdEventListener();
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final VideoController getVideoController() {
        return super.getVideoController();
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final void setAutoRefreshEnabled(boolean z) {
        super.setAutoRefreshEnabled(z);
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final void setAdSize(AdSize adSize) {
        super.setAdSize(adSize);
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final AdSize getAdSize() {
        return super.getAdSize();
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final void setBlockId(String str) {
        super.setBlockId(str);
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final String getBlockId() {
        return super.getBlockId();
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final void destroy() {
        super.destroy();
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final void pause() {
        super.pause();
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final void resume() {
        super.resume();
    }

    @Override // com.yandex.mobile.ads.impl.e
    public final void shouldOpenLinksInApp(boolean z) {
        super.shouldOpenLinksInApp(z);
    }

    @Override // com.yandex.mobile.ads.impl.e
    protected final com.yandex.mobile.ads.impl.a a(Context context, com.yandex.mobile.ads.impl.c cVar, ei eiVar) {
        return new com.yandex.mobile.ads.impl.a(context, this, cVar, eiVar);
    }
}
