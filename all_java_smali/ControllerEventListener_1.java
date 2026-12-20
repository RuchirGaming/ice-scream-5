package com.ironsource.sdk.controller;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
interface ControllerEventListener {
    void handleControllerFailed(String str);

    void handleControllerLoaded();

    void handleControllerReady();

    void handleOnRenderProcessGone(String str);
}
