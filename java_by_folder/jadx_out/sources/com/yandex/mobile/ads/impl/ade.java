package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.InstreamAdBreak;
import com.yandex.mobile.ads.instream.InstreamAdBreakEventListener;
import com.yandex.mobile.ads.instream.inroll.Inroll;
import com.yandex.mobile.ads.instream.pauseroll.Pauseroll;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayer;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ade implements Inroll, Pauseroll {
    private final com.yandex.mobile.ads.instream.model.b a;
    private final adg b;
    private final adh c;
    private adf d;

    public ade(Context context, com.yandex.mobile.ads.instream.model.b bVar, afk afkVar) {
        this.a = bVar;
        adh adhVar = new adh();
        this.c = adhVar;
        this.b = new adg(context, bVar, afkVar, adhVar);
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final InstreamAdBreak getInstreamAdBreak() {
        return this.a;
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void setListener(InstreamAdBreakEventListener instreamAdBreakEventListener) {
        this.c.a(instreamAdBreakEventListener);
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void prepare(InstreamAdPlayer instreamAdPlayer) {
        a();
        adf adfVarA = this.b.a(instreamAdPlayer);
        this.d = adfVarA;
        adfVarA.a();
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void play(InstreamAdView instreamAdView) {
        adf adfVar = this.d;
        if (adfVar != null) {
            adfVar.a(instreamAdView);
        }
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void pause() {
        adf adfVar = this.d;
        if (adfVar != null) {
            adfVar.b();
        }
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void resume() {
        adf adfVar = this.d;
        if (adfVar != null) {
            adfVar.c();
        }
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void invalidate() {
        a();
    }

    private void a() {
        adf adfVar = this.d;
        if (adfVar != null) {
            adfVar.d();
        }
        this.d = null;
    }
}
