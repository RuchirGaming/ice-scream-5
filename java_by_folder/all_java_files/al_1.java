package com.tapjoy.internal;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class al<K, V> implements ai<K, V> {
    @Nullable
    protected abstract aj<V> a(K k, boolean z);

    @Override // com.tapjoy.internal.ai
    public final V a(K k) {
        aj<V> ajVarA = a((Object) k, false);
        if (ajVarA != null) {
            return ajVarA.a();
        }
        return null;
    }

    @Override // com.tapjoy.internal.ai
    public void a(K k, V v) {
        a((Object) k, true).a(v);
    }
}
