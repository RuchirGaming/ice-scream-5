package com.fyber.inneractive.sdk.g.a;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public enum o {
    MEDIA_TYPE_MP4(MimeTypes.VIDEO_MP4),
    MEDIA_TYPE_3GPP(MimeTypes.VIDEO_H263),
    MEDIA_TYPE_WEBM(MimeTypes.VIDEO_WEBM),
    UNKNOWN("unknown");

    private static final Map<String, o> f = new HashMap();
    final String e;

    static {
        for (o oVar : values()) {
            f.put(oVar.e, oVar);
        }
    }

    o(String str) {
        this.e = str;
    }

    public static o a(String str) {
        return f.containsKey(str) ? f.get(str) : UNKNOWN;
    }
}
