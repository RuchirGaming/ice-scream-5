package com.google.gson;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface ExclusionStrategy {
    boolean shouldSkipClass(Class<?> cls);

    boolean shouldSkipField(FieldAttributes fieldAttributes);
}
