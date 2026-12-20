package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.google.android.exoplayer2.util.MimeTypes;
import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.models.ad.MediaFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awh {
    private final awj a;
    private final awg b;

    public awh(Context context) {
        awj awjVarA = new awi(context).a();
        this.a = awjVarA;
        this.b = new awg(awjVarA);
    }

    public final MediaFile a(Creative creative) {
        double d;
        double d2 = -1.0d;
        MediaFile mediaFile = null;
        for (MediaFile mediaFile2 : creative.getMediaFiles()) {
            double d3 = MimeTypes.VIDEO_MP4.equals(mediaFile2.getMimeType()) ? 1.5d : 1.0d;
            int iA = this.b.a(mediaFile2);
            int iC = this.a.c();
            int iMax = Math.max(0, iA);
            if (iMax < 100) {
                d = 10.0d;
            } else {
                double dAbs = Math.abs(iC - iMax);
                double d4 = iC;
                Double.isNaN(dAbs);
                Double.isNaN(d4);
                d = dAbs / d4;
            }
            double d5 = d3 / (d + 1.0d);
            if (d5 > d2) {
                mediaFile = mediaFile2;
                d2 = d5;
            }
        }
        return mediaFile;
    }
}
