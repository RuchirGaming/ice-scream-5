package com.tapjoy.internal;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bs<N, T> extends ReferenceQueue<T> {
    public final br<N, T> a() {
        return (br) super.poll();
    }

    @Override // java.lang.ref.ReferenceQueue
    public final /* bridge */ /* synthetic */ Reference poll() {
        return (br) super.poll();
    }
}
