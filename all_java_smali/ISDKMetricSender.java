package com.unity3d.services.core.request;

import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface ISDKMetricSender {
    void SendSDKMetricEvent(SDKMetricEvents sDKMetricEvents);

    void SendSDKMetricEventWithTag(SDKMetricEvents sDKMetricEvents, HashMap<String, String> map);
}
