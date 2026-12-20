package com.unity3d.services.core.webview.bridge;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface IWebViewBridgeInvoker {
    boolean invokeMethod(String str, String str2, Method method, Object... objArr);
}
