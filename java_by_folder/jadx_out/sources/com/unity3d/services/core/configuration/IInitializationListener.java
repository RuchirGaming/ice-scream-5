package com.unity3d.services.core.configuration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface IInitializationListener {
    void onSdkInitializationFailed(String str, int i);

    void onSdkInitialized();
}
