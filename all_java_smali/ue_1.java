package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface ue {
    public static final ue a = new ue() { // from class: com.yandex.mobile.ads.impl.ue.1
        @Override // com.yandex.mobile.ads.impl.ue
        public final boolean a(le leVar) {
            String str = leVar.i;
            return MimeTypes.TEXT_VTT.equals(str) || MimeTypes.TEXT_SSA.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str) || MimeTypes.APPLICATION_PGS.equals(str);
        }

        @Override // com.yandex.mobile.ads.impl.ue
        public final uc b(le leVar) {
            String str = leVar.i;
            if (str != null) {
                switch (str) {
                    case "text/vtt":
                        return new vn();
                    case "text/x-ssa":
                        return new uu(leVar.k);
                    case "application/x-mp4-vtt":
                        return new vi();
                    case "application/ttml+xml":
                        return new va();
                    case "application/x-subrip":
                        return new uy();
                    case "application/x-quicktime-tx3g":
                        return new vf(leVar.k);
                    case "application/cea-608":
                    case "application/x-mp4-cea-608":
                        return new uj(str, leVar.B);
                    case "application/cea-708":
                        return new ul(leVar.B);
                    case "application/dvbsubs":
                        return new up(leVar.k);
                    case "application/pgs":
                        return new us();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: ".concat(String.valueOf(str)));
        }
    };

    boolean a(le leVar);

    uc b(le leVar);
}
