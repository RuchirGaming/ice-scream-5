package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.yandex.metrica.PreloadInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Xo {
    private To a;

    public Xo(PreloadInfo preloadInfo, Wx wx, boolean z) {
        if (preloadInfo != null) {
            if (!TextUtils.isEmpty(preloadInfo.getTrackingId())) {
                this.a = new To(preloadInfo.getTrackingId(), new JSONObject(preloadInfo.getAdditionalParams()), true, z, Qo.APP);
            } else if (wx.c()) {
                wx.a("Required field \"PreloadInfo.trackingId\" is empty!\nThis preload info will be skipped.");
            }
        }
    }

    public JSONObject a(JSONObject jSONObject) {
        To to = this.a;
        if (to != null) {
            try {
                jSONObject.put("preloadInfo", to.b());
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }
}
