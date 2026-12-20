package com.bytedance.sdk.openadsdk.preload.geckox.model;

import android.os.Build;
import com.bytedance.sdk.openadsdk.preload.a.a.c;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class Common {

    @c(a = "ac")
    public String ac;

    @c(a = "aid")
    public long aid;

    @c(a = "app_name")
    public String appName;

    @c(a = TapjoyConstants.TJC_APP_VERSION_NAME)
    public String appVersion;

    @c(a = "device_id")
    public String deviceId;

    @c(a = TtmlNode.TAG_REGION)
    public String region;

    @c(a = "uid")
    public String uid;

    @c(a = "os")
    public int os = 0;

    @c(a = TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME)
    public String osVersion = Build.VERSION.SDK_INT + "";

    @c(a = "device_model")
    public String deviceModel = Build.MODEL;

    @c(a = "device_platform")
    public String devicePlatform = TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;

    @c(a = "sdk_version")
    public String sdkVersion = "2.0.3-rc.9-pangle";

    public Common(long j, String str, String str2, String str3, String str4) {
        this.aid = j;
        this.appVersion = str;
        this.deviceId = str2;
        this.appName = str3;
        this.ac = str4;
    }

    public Common(long j, String str, String str2, String str3, String str4, String str5, String str6) {
        this.aid = j;
        this.appVersion = str;
        this.deviceId = str2;
        this.appName = str3;
        this.ac = str4;
        this.uid = str5;
        this.region = str6;
    }
}
