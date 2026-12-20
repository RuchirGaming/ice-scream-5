package com.unity3d.services.ads.adunit;

import android.os.ConditionVariable;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.request.SDKMetrics;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.bridge.CallbackStatus;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class AdUnitOpen {
    private static Configuration _configuration;
    private static ConditionVariable _waitShowStatus;

    public static synchronized boolean open(String str, JSONObject jSONObject) throws NoSuchMethodException {
        boolean zBlock;
        Method method = AdUnitOpen.class.getMethod("showCallback", CallbackStatus.class);
        _waitShowStatus = new ConditionVariable();
        if (_configuration == null) {
            _configuration = new Configuration();
        }
        WebViewApp.getCurrentApp().invokeMethod(Constants.ParametersKeys.WEB_VIEW, TJAdUnitConstants.String.BEACON_SHOW_PATH, method, str, jSONObject);
        zBlock = _waitShowStatus.block(_configuration.getShowTimeout());
        _waitShowStatus = null;
        if (!zBlock) {
            SDKMetrics.getInstance().sendEvent("native_show_callback_failed");
        }
        return zBlock;
    }

    public static void showCallback(CallbackStatus callbackStatus) {
        if (_waitShowStatus == null || !callbackStatus.equals(CallbackStatus.OK)) {
            return;
        }
        _waitShowStatus.open();
    }

    public static void setConfiguration(Configuration configuration) {
        _configuration = configuration;
    }
}
