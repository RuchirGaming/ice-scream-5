package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.cache.ContentMetadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xp {
    private final Map<String, Object> a = new HashMap();
    private final List<String> b = new ArrayList();

    public final List<String> a() {
        return Collections.unmodifiableList(new ArrayList(this.b));
    }

    public final Map<String, Object> b() {
        HashMap map = new HashMap(this.a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    private xp a(String str, Object obj) {
        this.a.put((String) xu.b(str), xu.b(obj));
        this.b.remove(str);
        return this;
    }

    public static xp a(xp xpVar, long j) {
        return xpVar.a(ContentMetadata.KEY_CONTENT_LENGTH, Long.valueOf(j));
    }

    public static xp a(xp xpVar, Uri uri) {
        if (uri == null) {
            xpVar.b.add(ContentMetadata.KEY_REDIRECTED_URI);
            xpVar.a.remove(ContentMetadata.KEY_REDIRECTED_URI);
            return xpVar;
        }
        return xpVar.a(ContentMetadata.KEY_REDIRECTED_URI, uri.toString());
    }
}
