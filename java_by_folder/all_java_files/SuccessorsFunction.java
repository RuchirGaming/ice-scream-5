package com.google.common.graph;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface SuccessorsFunction<N> {
    Iterable<? extends N> successors(N n);
}
