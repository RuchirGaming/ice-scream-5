package com.fyber.inneractive.sdk.g.a;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public enum h {
    Jpeg(MimeTypes.IMAGE_JPEG),
    Jpg("image/jpg"),
    Gif("image/gif"),
    Png("image/png");

    private static final Map<String, h> f = new HashMap();
    String e;

    static {
        for (h hVar : values()) {
            f.put(hVar.e, hVar);
        }
    }

    h(String str) {
        this.e = str;
    }

    public static h a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f.get(str.toLowerCase());
    }
}
