package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import com.yandex.mobile.ads.R;
import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.instream.view.InstreamAdControlsView;
import com.yandex.mobile.ads.instream.view.InstreamMuteView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ack {
    private final acc a;
    private final aco b;
    private final acr c;
    private final acp d = new acp();

    public ack(Context context, com.yandex.mobile.ads.instream.a aVar, aca acaVar, avo<MediaFile> avoVar) {
        this.a = new acc(context, avoVar.a());
        this.b = new aco(acaVar);
        this.c = new acr(aVar);
    }

    public final void a(InstreamAdControlsView instreamAdControlsView, afe afeVar) {
        View viewFindViewById = instreamAdControlsView.findViewById(R.id.instream_click);
        if (viewFindViewById != null) {
            this.a.a(viewFindViewById);
        }
        InstreamMuteView instreamMuteViewA = instreamAdControlsView.a();
        if (instreamMuteViewA != null) {
            this.b.a(instreamMuteViewA, afeVar);
        }
        View viewFindViewById2 = instreamAdControlsView.findViewById(R.id.instream_skip);
        if (viewFindViewById2 != null) {
            this.c.a(viewFindViewById2, afeVar);
        }
        ProgressBar progressBarB = instreamAdControlsView.b();
        if (progressBarB != null) {
            progressBarB.setProgress(afeVar.c());
        }
    }
}
