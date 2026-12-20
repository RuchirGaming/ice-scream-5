package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ds {
    private final a adConfig;
    private final Context context;
    private final bp fk;
    private boolean logErrors = true;

    private ds(bp bpVar, a aVar, Context context) {
        this.fk = bpVar;
        this.adConfig = aVar;
        this.context = context;
    }

    private void b(String str, String str2, String str3) {
        if (this.logErrors) {
            dh.M(str2).N(str).P(str3).v(this.adConfig.getSlotId()).O(this.fk.getUrl()).v(this.context);
        }
    }

    private ImageData d(JSONObject jSONObject, String str) {
        String str2;
        String strOptString = jSONObject.optString("imageLink");
        if (TextUtils.isEmpty(strOptString)) {
            str2 = "InterstitialAdImageBanner no imageLink for image";
        } else {
            int iOptInt = jSONObject.optInt("width");
            int iOptInt2 = jSONObject.optInt("height");
            if (iOptInt > 0 && iOptInt2 > 0) {
                return ImageData.newImageData(strOptString, iOptInt, iOptInt2);
            }
            str2 = "InterstitialAdImageBanner  image has wrong dimensions, w = " + iOptInt + ", h = " + iOptInt2;
        }
        b(str2, "Required field", str);
        return null;
    }

    public static ds e(bp bpVar, a aVar, Context context) {
        return new ds(bpVar, aVar, context);
    }

    boolean b(JSONObject jSONObject, cd cdVar) {
        ImageData imageDataD;
        ImageData imageDataD2;
        this.logErrors = cdVar.isLogErrors();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("portrait");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("landscape");
        if ((jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) && (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0)) {
            b("No images in InterstitialAdImageBanner", "Required field", cdVar.getId());
            return false;
        }
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (imageDataD2 = d(jSONObjectOptJSONObject, cdVar.getId())) != null) {
                    cdVar.addPortraitImage(imageDataD2);
                }
            }
        }
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject2 != null && (imageDataD = d(jSONObjectOptJSONObject2, cdVar.getId())) != null) {
                    cdVar.addLandscapeImage(imageDataD);
                }
            }
        }
        return (cdVar.getLandscapeImages().isEmpty() && cdVar.getPortraitImages().isEmpty()) ? false : true;
    }
}
