package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ProgressBar;
import com.yandex.mobile.ads.R;
import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;
import com.yandex.mobile.ads.instream.view.InstreamAdControlsView;
import com.yandex.mobile.ads.instream.view.InstreamMuteView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afg {
    private final afi a;
    private final com.yandex.mobile.ads.instream.player.ad.a b = new com.yandex.mobile.ads.instream.player.ad.a();
    private final afd c = new afd();

    public afg(afi afiVar) {
        this.a = afiVar;
    }

    public final void a(avo<MediaFile> avoVar, InstreamAdView instreamAdView) {
        Boolean boolValueOf;
        InstreamAdControlsView instreamAdControlsViewA = com.yandex.mobile.ads.instream.player.ad.a.a(instreamAdView);
        if (instreamAdControlsViewA != null) {
            InstreamMuteView instreamMuteViewA = instreamAdControlsViewA.a();
            Boolean boolValueOf2 = instreamMuteViewA != null ? Boolean.valueOf(instreamMuteViewA.a()) : null;
            View viewFindViewById = instreamAdControlsViewA.findViewById(R.id.instream_skip);
            if (viewFindViewById != null) {
                boolValueOf = Boolean.valueOf(viewFindViewById.getVisibility() == 0);
            } else {
                boolValueOf = null;
            }
            ProgressBar progressBarB = instreamAdControlsViewA.b();
            Integer numValueOf = progressBarB != null ? Integer.valueOf(progressBarB.getProgress()) : null;
            afe.a aVar = new afe.a();
            if (boolValueOf2 != null) {
                aVar.a(boolValueOf2.booleanValue());
            }
            if (boolValueOf != null) {
                aVar.b(boolValueOf.booleanValue());
            }
            if (numValueOf != null) {
                aVar.a(numValueOf.intValue());
            }
            this.a.a(avoVar, aVar.a());
        }
    }
}
