package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface Funnel<T> extends Serializable {
    void funnel(T t, PrimitiveSink primitiveSink);
}
