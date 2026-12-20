package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TrackerAttr.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class db {
    public byte a;
    public Map<String, Object> b = new HashMap();

    public db(byte b) {
        this.a = b;
    }

    public final <T> T a(String str, Class<T> cls) {
        Object obj = this.b.get(str);
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }
}
