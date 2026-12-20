package com.unity3d.services.core.request;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface IResolveHostListener {
    void onFailed(String str, ResolveHostError resolveHostError, String str2);

    void onResolve(String str, String str2);
}
