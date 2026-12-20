package com.yandex.mobile.ads.impl;

import android.widget.ImageView;
import android.widget.TextView;
import com.yandex.mobile.ads.nativeads.MediaView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ahs {
    private final com.yandex.mobile.ads.nativeads.j a;
    private final ahu b;

    ahs(com.yandex.mobile.ads.nativeads.j jVar, ahu ahuVar) {
        this.a = jVar;
        this.b = ahuVar;
    }

    static ahm<String> a(TextView textView) {
        ail ailVar = textView != null ? new ail(textView) : null;
        if (ailVar != null) {
            return new aho(ailVar);
        }
        return null;
    }

    final ahm<ala> a(ImageView imageView) {
        aig aigVar = imageView != null ? new aig(imageView, this.a) : null;
        if (aigVar != null) {
            return new ahq(aigVar);
        }
        return null;
    }

    final ahm<ald> a(ImageView imageView, MediaView mediaView) {
        aig aigVar = imageView != null ? new aig(imageView, this.a) : null;
        aih aihVarA = mediaView != null ? this.b.a(mediaView, this.a) : null;
        if (aigVar == null && aihVarA == null) {
            return null;
        }
        return new ahr(aigVar, aihVarA);
    }

    final ahm<akz> b(TextView textView) {
        aif aifVar = textView != null ? new aif(textView, this.a) : null;
        if (aifVar != null) {
            return new ahq(aifVar);
        }
        return null;
    }
}
