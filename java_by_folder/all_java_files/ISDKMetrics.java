package com.unity3d.services.core.request;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface ISDKMetrics {
    void sendEvent(String str);

    void sendEventWithTags(String str, Map<String, String> map);
}
