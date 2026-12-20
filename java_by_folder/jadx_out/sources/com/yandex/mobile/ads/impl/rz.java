package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface rz {
    public static final rz a = new rz() { // from class: com.yandex.mobile.ads.impl.rz.1
        @Override // com.yandex.mobile.ads.impl.rz
        public final boolean a(le leVar) {
            String str = leVar.i;
            return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || MimeTypes.APPLICATION_ICY.equals(str);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.yandex.mobile.ads.impl.rz
        public final ry b(le leVar) {
            String str = leVar.i;
            if (str != null) {
                byte b = -1;
                switch (str.hashCode()) {
                    case -1348231605:
                        if (str.equals(MimeTypes.APPLICATION_ICY)) {
                            b = 3;
                        }
                        break;
                    case -1248341703:
                        if (str.equals(MimeTypes.APPLICATION_ID3)) {
                            b = 0;
                        }
                        break;
                    case 1154383568:
                        if (str.equals(MimeTypes.APPLICATION_EMSG)) {
                            b = 1;
                        }
                        break;
                    case 1652648887:
                        if (str.equals(MimeTypes.APPLICATION_SCTE35)) {
                            b = 2;
                        }
                        break;
                }
                if (b == 0) {
                    return new sr();
                }
                if (b == 1) {
                    return new se();
                }
                if (b == 2) {
                    return new ta();
                }
                if (b == 3) {
                    return new si();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: ".concat(String.valueOf(str)));
        }
    };

    boolean a(le leVar);

    ry b(le leVar);
}
