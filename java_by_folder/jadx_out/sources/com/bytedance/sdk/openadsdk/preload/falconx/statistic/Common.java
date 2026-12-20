package com.bytedance.sdk.openadsdk.preload.falconx.statistic;

import android.os.Build;
import com.bytedance.sdk.openadsdk.preload.a.a.c;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class Common {

    @c(a = TapjoyConstants.TJC_APP_VERSION_NAME)
    public String appVersion;

    @c(a = "device_id")
    public String deviceId;

    @c(a = TtmlNode.TAG_REGION)
    public String region;

    @c(a = "sdk_version")
    public String sdkVersion = "2.0.3-rc.9-pangle";

    @c(a = "device_model")
    public String deviceModel = Build.MODEL;

    @c(a = "os")
    public int os = 0;
}
