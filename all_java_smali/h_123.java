package com.fyber.inneractive.sdk.m;

import android.util.LruCache;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class h<K> extends LruCache<K, j> {
    @Override // android.util.LruCache
    protected final /* synthetic */ int sizeOf(Object obj, j jVar) {
        String str;
        j jVar2 = jVar;
        int length = 0;
        for (String str2 : jVar2.b.keySet()) {
            if (str2 != null && (str = jVar2.b.get(str2)) != null) {
                length += str2.length() + str.length();
            }
        }
        return length + jVar2.a.length;
    }

    public h() {
        super(1048576);
    }
}
