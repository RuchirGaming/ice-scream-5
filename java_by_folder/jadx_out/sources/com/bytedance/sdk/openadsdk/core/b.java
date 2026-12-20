package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.warren.model.AdvertisementDBAdapter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdInfoFactory.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b {
    public static com.bytedance.sdk.openadsdk.core.e.a a(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.e.j jVar) {
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.e.a aVar = new com.bytedance.sdk.openadsdk.core.e.a();
            aVar.a(jSONObject.optString("request_id"));
            aVar.a(jSONObject.optInt("ret"));
            aVar.b(jSONObject.optString(TJAdUnitConstants.String.MESSAGE));
            String strOptString = jSONObject.optString("auction_price");
            if (aVar.a() != 0) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    com.bytedance.sdk.openadsdk.core.e.i iVarB = b(jSONArrayOptJSONArray.optJSONObject(i), adSlot, jVar);
                    if (iVarB != null && a(iVarB)) {
                        iVarB.c(strOptString);
                        aVar.a(iVarB);
                    }
                }
            }
            return aVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static com.bytedance.sdk.openadsdk.core.e.i a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return b(jSONObject, null, null);
    }

    public static com.bytedance.sdk.openadsdk.core.e.i b(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.e.j jVar) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.e.i iVar = new com.bytedance.sdk.openadsdk.core.e.i();
        iVar.o(jSONObject.optInt("interaction_type"));
        iVar.e(jSONObject.optString("target_url"));
        iVar.j(jSONObject.optString("ad_id"));
        iVar.d(jSONObject.optString("source"));
        iVar.s(jSONObject.optInt("dislike_control", 0));
        iVar.j(jSONObject.optInt("play_bar_show_time", AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES));
        iVar.a(jSONObject.optBoolean("is_playable"));
        iVar.d(jSONObject.optInt("playable_type", 0));
        iVar.b(jSONObject.optString("playable_style"));
        iVar.l(jSONObject.optString("gecko_id"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(InMobiNetworkValues.ICON);
        iVar.b(jSONObject.optBoolean("screenshot", false));
        iVar.h(jSONObject.optInt("play_bar_style", 0));
        iVar.m(jSONObject.optString("market_url", ""));
        iVar.f(jSONObject.optInt("video_adaptation", 0));
        iVar.e(jSONObject.optInt("feed_video_opentype", 0));
        iVar.a(jSONObject.optJSONObject("session_params"));
        iVar.c(jSONObject.optString("auction_price", ""));
        iVar.b(jSONObject.optInt("render_control", jVar != null ? jVar.e : 1));
        if (jSONObjectOptJSONObject != null) {
            com.bytedance.sdk.openadsdk.core.e.h hVar = new com.bytedance.sdk.openadsdk.core.e.h();
            hVar.a(jSONObjectOptJSONObject.optString("url"));
            hVar.b(jSONObjectOptJSONObject.optInt("height"));
            hVar.a(jSONObjectOptJSONObject.optInt("width"));
            iVar.a(hVar);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("reward_data");
        if (jSONObjectOptJSONObject2 != null) {
            iVar.a(jSONObjectOptJSONObject2.optInt("reward_amount", 0));
            iVar.a(jSONObjectOptJSONObject2.optString("reward_name", ""));
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("cover_image");
        if (jSONObjectOptJSONObject3 != null) {
            com.bytedance.sdk.openadsdk.core.e.h hVar2 = new com.bytedance.sdk.openadsdk.core.e.h();
            hVar2.a(jSONObjectOptJSONObject3.optString("url"));
            hVar2.b(jSONObjectOptJSONObject3.optInt("height"));
            hVar2.a(jSONObjectOptJSONObject3.optInt("width"));
            iVar.b(hVar2);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                com.bytedance.sdk.openadsdk.core.e.h hVar3 = new com.bytedance.sdk.openadsdk.core.e.h();
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i);
                hVar3.a(jSONObjectOptJSONObject4.optString("url"));
                hVar3.b(jSONObjectOptJSONObject4.optInt("height"));
                hVar3.a(jSONObjectOptJSONObject4.optInt("width"));
                iVar.c(hVar3);
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("show_url");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                iVar.J().add(jSONArrayOptJSONArray2.optString(i2));
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("click_url");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                iVar.K().add(jSONArrayOptJSONArray3.optString(i3));
            }
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("play_start");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                iVar.L().add(jSONArrayOptJSONArray4.optString(i4));
            }
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("click_area");
        if (jSONObjectOptJSONObject5 != null) {
            com.bytedance.sdk.openadsdk.core.e.c cVar = new com.bytedance.sdk.openadsdk.core.e.c();
            cVar.a = jSONObjectOptJSONObject5.optBoolean("click_upper_content_area", true);
            cVar.b = jSONObjectOptJSONObject5.optBoolean("click_upper_non_content_area", true);
            cVar.c = jSONObjectOptJSONObject5.optBoolean("click_lower_content_area", true);
            cVar.d = jSONObjectOptJSONObject5.optBoolean("click_lower_non_content_area", true);
            cVar.e = jSONObjectOptJSONObject5.optBoolean("click_button_area", true);
            cVar.f = jSONObjectOptJSONObject5.optBoolean("click_video_area", true);
            iVar.a(cVar);
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("adslot");
        if (jSONObjectOptJSONObject6 != null) {
            iVar.a(b(jSONObjectOptJSONObject6));
        } else {
            iVar.a(adSlot);
        }
        iVar.i(jSONObject.optInt("intercept_flag", 0));
        iVar.f(jSONObject.optString("phone_num"));
        iVar.g(jSONObject.optString("title"));
        iVar.h(jSONObject.optString(InMobiNetworkValues.DESCRIPTION));
        iVar.i(jSONObject.optString("button_text"));
        iVar.g(jSONObject.optInt("ad_logo", 1));
        iVar.k(jSONObject.optString("ext"));
        iVar.m(jSONObject.optInt("cover_click_area", 0));
        iVar.p(jSONObject.optInt("image_mode"));
        iVar.r(jSONObject.optInt("orientation", 1));
        iVar.a((float) jSONObject.optDouble("aspect_ratio", 100.0d));
        iVar.m(jSONObject.optInt("cover_click_area", 0));
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject(TapjoyConstants.TJC_APP_PLACEMENT);
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("deep_link");
        iVar.a(d(jSONObjectOptJSONObject7));
        iVar.a(f(jSONObjectOptJSONObject8));
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("filter_words");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                FilterWord filterWordC = c(jSONArrayOptJSONArray5.optJSONObject(i5));
                if (filterWordC != null && filterWordC.isValid()) {
                    iVar.a(filterWordC);
                }
            }
        }
        iVar.q(jSONObject.optInt("count_down"));
        iVar.a(jSONObject.optLong("expiration_time"));
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject9 != null) {
            iVar.a(g(jSONObjectOptJSONObject9));
        }
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("download_conf");
        if (jSONObjectOptJSONObject10 != null) {
            iVar.a(e(jSONObjectOptJSONObject10));
        }
        iVar.a(h(jSONObject.optJSONObject("media_ext")));
        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("tpl_info");
        if (jSONObjectOptJSONObject11 != null) {
            com.bytedance.sdk.openadsdk.core.e.i.a aVar = new com.bytedance.sdk.openadsdk.core.e.i.a();
            aVar.b(jSONObjectOptJSONObject11.optString("id"));
            aVar.c(jSONObjectOptJSONObject11.optString(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5));
            aVar.d(jSONObjectOptJSONObject11.optString("url"));
            aVar.e(jSONObjectOptJSONObject11.optString("data"));
            aVar.f(jSONObjectOptJSONObject11.optString("diff_data"));
            aVar.g(jSONObjectOptJSONObject11.optString("dynamic_creative"));
            aVar.a(jSONObjectOptJSONObject11.optString(MediationMetaData.KEY_VERSION));
            iVar.a(aVar);
        }
        iVar.c(jSONObject.optInt("if_block_lp", 0));
        iVar.k(jSONObject.optInt("cache_sort", 1));
        iVar.l(jSONObject.optInt("if_sp_cache", 0));
        iVar.n(jSONObject.optInt("ua_policy", 2));
        return iVar;
    }

    private static AdSlot b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("mCodeId", "");
        int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float fOptDouble = (float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
        int iOptInt3 = jSONObject.optInt("mAdCount", 6);
        boolean zOptBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String strOptString2 = jSONObject.optString("mRewardName", "");
        int iOptInt4 = jSONObject.optInt("mRewardAmount", 0);
        String strOptString3 = jSONObject.optString("mMediaExtra", "");
        String strOptString4 = jSONObject.optString("mUserID", "");
        int iOptInt5 = jSONObject.optInt("mOrientation", 2);
        int iOptInt6 = jSONObject.optInt("mNativeAdType", 0);
        boolean zOptBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        return new AdSlot.Builder().setCodeId(strOptString).setImageAcceptedSize(iOptInt, iOptInt2).setExpressViewAcceptedSize(fOptDouble, fOptDouble2).setAdCount(iOptInt3).setSupportDeepLink(zOptBoolean).setRewardName(strOptString2).setRewardAmount(iOptInt4).setMediaExtra(strOptString3).setUserID(strOptString4).setOrientation(iOptInt5).setNativeAdType(iOptInt6).setIsAutoPlay(zOptBoolean2).isExpressAd(zOptBoolean3).withBid(jSONObject.optString("mBidAdm", "")).build();
    }

    private static FilterWord c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    FilterWord filterWordC = c(jSONArrayOptJSONArray.optJSONObject(i));
                    if (filterWordC != null && filterWordC.isValid()) {
                        filterWord.addOption(filterWordC);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static com.bytedance.sdk.openadsdk.core.e.b d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.e.b bVar = new com.bytedance.sdk.openadsdk.core.e.b();
        bVar.b(jSONObject.optString("app_name"));
        bVar.c(jSONObject.optString("package_name"));
        bVar.a(jSONObject.optString("download_url"));
        bVar.a(jSONObject.optInt("score", 4));
        bVar.b(jSONObject.optInt("comment_num", 6870));
        bVar.c(jSONObject.optInt("app_size", 0));
        return bVar;
    }

    private static com.bytedance.sdk.openadsdk.core.e.f e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.e.f fVar = new com.bytedance.sdk.openadsdk.core.e.f();
        fVar.a(jSONObject.optInt("if_send_click", 0));
        return fVar;
    }

    private static com.bytedance.sdk.openadsdk.core.e.e f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.e.e eVar = new com.bytedance.sdk.openadsdk.core.e.e();
        eVar.a(jSONObject.optString("deeplink_url"));
        eVar.b(jSONObject.optString("fallback_url"));
        eVar.a(jSONObject.optInt("fallback_type"));
        return eVar;
    }

    private static com.bytedance.sdk.openadsdk.core.e.o g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.e.o oVar = new com.bytedance.sdk.openadsdk.core.e.o();
        oVar.b(jSONObject.optInt("cover_height"));
        oVar.c(jSONObject.optInt("cover_width"));
        oVar.a(jSONObject.optString("resolution"));
        oVar.a(jSONObject.optLong("size"));
        oVar.a(jSONObject.optDouble("video_duration"));
        oVar.b(jSONObject.optString("cover_url"));
        oVar.c(jSONObject.optString("video_url"));
        oVar.d(jSONObject.optString("endcard"));
        oVar.e(jSONObject.optString("playable_download_url"));
        oVar.f(jSONObject.optString("file_hash"));
        oVar.d(jSONObject.optInt("if_playable_loading_show", 0));
        oVar.e(jSONObject.optInt("remove_loading_page_type", 0));
        oVar.a(jSONObject.optInt("fallback_endcard_judge", 0));
        return oVar;
    }

    private static Map<String, Object> h(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    private static boolean a(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        boolean z = iVar != null;
        if (iVar != null) {
            if (TextUtils.isEmpty(iVar.P()) || iVar.P().length() <= 1 || !a(iVar.R())) {
                return false;
            }
            int iD = iVar.D();
            if (iD == 2 || iD == 3 ? TextUtils.isEmpty(iVar.G()) : !(iD == 4 ? a(iVar.Q()) : iD != 5 || !TextUtils.isEmpty(iVar.I()))) {
                z = false;
            }
            if (!z) {
                return z;
            }
            int iT = iVar.T();
            if (iT == 2 || iT == 3 || iT == 4) {
                if (!a(iVar.H())) {
                    return false;
                }
            } else if (iT == 5 || iT == 15) {
                if (!a(iVar.B())) {
                    return false;
                }
            } else if (iT == 16) {
                if (!a(iVar.H())) {
                    return false;
                }
            }
        }
        return z;
    }

    private static boolean a(com.bytedance.sdk.openadsdk.core.e.e eVar) {
        if (eVar == null) {
            return true;
        }
        if (TextUtils.isEmpty(eVar.a()) || TextUtils.isEmpty(eVar.b())) {
            return false;
        }
        return eVar.c() == 1 || eVar.c() == 2;
    }

    private static boolean a(com.bytedance.sdk.openadsdk.core.e.o oVar) {
        return (oVar == null || TextUtils.isEmpty(oVar.h()) || TextUtils.isEmpty(oVar.g())) ? false : true;
    }

    private static boolean a(com.bytedance.sdk.openadsdk.core.e.b bVar) {
        return (bVar == null || TextUtils.isEmpty(bVar.a())) ? false : true;
    }

    private static boolean a(List<com.bytedance.sdk.openadsdk.core.e.h> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (com.bytedance.sdk.openadsdk.core.e.h hVar : list) {
            if (hVar == null || TextUtils.isEmpty(hVar.a())) {
                return false;
            }
        }
        return true;
    }
}
