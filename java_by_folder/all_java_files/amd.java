package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.AuctionDataUtils;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.model.AdvertisementDBAdapter;
import com.yandex.mobile.ads.nativeads.NativeAdType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amd {
    private final amg a;
    private final ami b;
    private final amf c = new amf();

    public amd(Context context) {
        ami amiVar = new ami();
        this.b = amiVar;
        this.a = new amg(context, amiVar);
    }

    public final alf a(String str) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        List<ale> listC;
        alf alfVarA = a(new JSONObject(str));
        boolean z = false;
        if (alfVarA != null && (listC = alfVarA.c()) != null && !listC.isEmpty()) {
            z = true;
        }
        if (z) {
            return alfVarA;
        }
        throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    private alf a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        boolean z;
        alf alfVar = (alf) km.a(alf.class, new Object[0]);
        if (alfVar != null) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(TapjoyConstants.TJC_PLUGIN_NATIVE);
            if (!ame.a(jSONObject2, "ads")) {
                throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
            }
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!"ads".equals(next)) {
                    if ("assets".equals(next)) {
                        List<akx> listG = g(jSONObject2);
                        if (listG.isEmpty()) {
                            listG = null;
                        }
                        alfVar.a(listG);
                    } else if (AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS.equals(next)) {
                        alfVar.a(b(jSONObject2));
                    } else if ("showNotices".equals(next)) {
                        alfVar.c(c(jSONObject2));
                    } else if ("ver".equals(next)) {
                        alfVar.a(a(jSONObject2, next));
                    } else if ("renderTrackingUrls".equals(next)) {
                        alfVar.d(d(jSONObject2));
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObject2.getJSONArray("ads");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        ale aleVarF = f(jSONArray.getJSONObject(i));
                        if (aleVarF != null) {
                            List<akx> listC = aleVarF.c();
                            alb albVarA = aleVarF.a();
                            NativeAdType nativeAdTypeB = aleVarF.b();
                            if (!listC.isEmpty()) {
                                z = (albVarA != null) && nativeAdTypeB != null;
                            }
                        }
                        if (z) {
                            arrayList.add(aleVarF);
                        } else {
                            throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
                        }
                    }
                    alfVar.b(arrayList);
                }
            }
        }
        return alfVar;
    }

    private static alg b(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        alg algVar = (alg) km.a(alg.class, new Object[0]);
        if (algVar != null) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if ("templateType".equals(next)) {
                    algVar.a(a(jSONObject2, next));
                } else if ("highlightingEnabled".equals(next)) {
                    algVar.a(jSONObject2.getBoolean(next));
                }
            }
        }
        return algVar;
    }

    private static List<bw> c(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("showNotices");
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(e(jSONArray.getJSONObject(i)));
        }
        return arrayList;
    }

    private static List<String> d(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("renderTrackingUrls");
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }

    private static bw e(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        bw bwVar = (bw) km.a(bw.class, new Object[0]);
        if (bwVar != null) {
            if (!ame.a(jSONObject, AdvertisementDBAdapter.AdvertisementColumns.COLUMN_DELAY, "url")) {
                throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (AdvertisementDBAdapter.AdvertisementColumns.COLUMN_DELAY.equals(next)) {
                    bwVar.a(jSONObject.getLong(next));
                } else if ("url".equals(next)) {
                    bwVar.a(amf.a(jSONObject, next));
                } else if ("visibilityPercent".equals(next)) {
                    bwVar.a(Math.max(Math.min(jSONObject.optInt(next, 0), 100), 0));
                }
            }
        }
        return bwVar;
    }

    private ale f(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        ale aleVar = (ale) km.a(ale.class, new Object[0]);
        if (aleVar != null) {
            if (!ame.a(jSONObject, "adType", "assets", "link")) {
                throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if ("adType".equals(next)) {
                    aleVar.a(a(jSONObject, next));
                } else if ("assets".equals(next)) {
                    aleVar.a(g(jSONObject));
                } else if ("link".equals(next)) {
                    aleVar.a(this.b.a(jSONObject.getJSONObject(next)));
                } else if ("showNotice".equals(next)) {
                    aleVar.a(e(jSONObject.getJSONObject(next)));
                } else if (TJAdUnitConstants.String.VIDEO_INFO.equals(next)) {
                    aleVar.e(jSONObject.optString(next, null));
                } else if ("hideConditions".equals(next)) {
                    aleVar.a(amh.a(jSONObject, next));
                } else if ("showConditions".equals(next)) {
                    aleVar.b(amh.a(jSONObject, next));
                } else if ("renderTrackingUrl".equals(next)) {
                    aleVar.c(amf.a(jSONObject, next));
                } else if ("id".equals(next)) {
                    aleVar.d(jSONObject.optString("id", null));
                }
            }
        }
        return aleVar;
    }

    private List<akx> g(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("assets");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            boolean z = jSONObject2.getBoolean("required");
            try {
                arrayList.add(this.a.a(jSONObject2));
            } catch (com.yandex.mobile.ads.nativeads.af | JSONException e) {
                if (z) {
                    throw e;
                }
            }
        }
        if (ame.a(arrayList)) {
            throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
        }
        return arrayList;
    }

    public static String a(JSONObject jSONObject, String str) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        String string = jSONObject.getString(str);
        if (TextUtils.isEmpty(string) || "null".equals(string)) {
            throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
        }
        return string;
    }
}
