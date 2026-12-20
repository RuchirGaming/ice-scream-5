package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xq implements xo {
    public static final xq a = new xq(Collections.emptyMap());
    private int b;
    private final Map<String, byte[]> c;

    public xq() {
        this(Collections.emptyMap());
    }

    public xq(Map<String, byte[]> map) {
        this.c = Collections.unmodifiableMap(map);
    }

    public final xq a(xp xpVar) {
        HashMap map = new HashMap(this.c);
        a((HashMap<String, byte[]>) map, xpVar.a());
        a((HashMap<String, byte[]>) map, xpVar.b());
        return a(this.c, map) ? this : new xq(map);
    }

    public final Set<Map.Entry<String, byte[]>> a() {
        return this.c.entrySet();
    }

    @Override // com.yandex.mobile.ads.impl.xo
    public final String a(String str) {
        if (this.c.containsKey(str)) {
            return new String(this.c.get(str), Charset.forName(C.UTF8_NAME));
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.xo
    public final long b(String str) {
        if (this.c.containsKey(str)) {
            return ByteBuffer.wrap(this.c.get(str)).getLong();
        }
        return -1L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return a(this.c, ((xq) obj).c);
    }

    public final int hashCode() {
        if (this.b == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.c.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.b = iHashCode;
        }
        return this.b;
    }

    private static boolean a(Map<String, byte[]> map, Map<String, byte[]> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static void a(HashMap<String, byte[]> map, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            map.remove(list.get(i));
        }
    }

    private static void a(HashMap<String, byte[]> map, Map<String, Object> map2) {
        byte[] bytes;
        for (String str : map2.keySet()) {
            Object obj = map2.get(str);
            if (obj instanceof Long) {
                bytes = ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
            } else if (obj instanceof String) {
                bytes = ((String) obj).getBytes(Charset.forName(C.UTF8_NAME));
            } else if (obj instanceof byte[]) {
                bytes = (byte[]) obj;
            } else {
                throw new IllegalArgumentException();
            }
            map.put(str, bytes);
        }
    }
}
