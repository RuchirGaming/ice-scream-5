package com.my.target;

import android.content.Context;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.ads.mediation.mytarget.MyTargetNativeAdapter;
import com.ironsource.sdk.constants.Constants;
import com.my.target.nativeads.banners.NativeBanner;
import com.my.target.nativeads.banners.NativePromoBanner;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ie {
    static String a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, float f, int i, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("network", str);
            jSONObject.put("navigationType", str2);
            if (ai(str3)) {
                jSONObject.put("title", str3);
            }
            if (ai(str4)) {
                jSONObject.put("ctaText", str4);
            }
            if (ai(str5)) {
                jSONObject.put(Constants.RequestParameters.DOMAIN, str5);
            }
            if (ai(str6)) {
                jSONObject.put(MyTargetNativeAdapter.EXTRA_KEY_AGE_RESTRICTIONS, str6);
            }
            if (ai(str7)) {
                jSONObject.put("disclaimer", str7);
            }
            if (f > 0.0f) {
                jSONObject.put(InMobiNetworkValues.RATING, String.valueOf(f));
            }
            if (i > 0) {
                jSONObject.put(MyTargetNativeAdapter.EXTRA_KEY_VOTES, String.valueOf(i));
            }
            if (ai(str8)) {
                jSONObject.put(InMobiNetworkValues.DESCRIPTION, str8);
            }
            if (z) {
                jSONObject.put("hasVideo", "true");
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public static void a(final String str, final NativeBanner nativeBanner, final Context context) {
        af.b(new Runnable() { // from class: com.my.target.ie.2
            @Override // java.lang.Runnable
            public void run() {
                ie.n(ie.a(str, nativeBanner.getNavigationType(), nativeBanner.getTitle(), nativeBanner.getCtaText(), nativeBanner.getDomain(), nativeBanner.getAgeRestrictions(), nativeBanner.getDisclaimer(), null, nativeBanner.getRating(), nativeBanner.getVotes(), false), context);
            }
        });
    }

    public static void a(final String str, final NativePromoBanner nativePromoBanner, final Context context) {
        af.b(new Runnable() { // from class: com.my.target.ie.1
            @Override // java.lang.Runnable
            public void run() {
                ie.n(ie.a(str, nativePromoBanner.getNavigationType(), nativePromoBanner.getTitle(), nativePromoBanner.getCtaText(), nativePromoBanner.getDomain(), nativePromoBanner.getAgeRestrictions(), nativePromoBanner.getDisclaimer(), nativePromoBanner.getDescription(), nativePromoBanner.getRating(), nativePromoBanner.getVotes(), nativePromoBanner.hasVideo()), context);
            }
        });
    }

    private static boolean ai(String str) {
        return str != null && str.length() > 0;
    }

    static void n(String str, Context context) {
        if (str == null) {
            return;
        }
        dd.cH().L(hz.ah(str)).f("https://ad.mail.ru/mobile/adcontext", context);
    }
}
