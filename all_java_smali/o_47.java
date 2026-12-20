package com.bytedance.sdk.a.b.a.e;

import java.io.IOException;

/* JADX INFO: compiled from: StreamResetException.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class o extends IOException {
    public final b a;

    public o(b bVar) {
        super("stream was reset: " + bVar);
        this.a = bVar;
    }
}
