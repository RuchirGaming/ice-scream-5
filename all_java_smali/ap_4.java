package com.inmobi.media;

import android.text.TextUtils;
import com.inmobi.commons.utils.json.Constructor;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdSet.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ap {
    static final String BUYER_PRICE = "buyerPrice";
    public static final String CTX_HASH_KEY = "ctxHash";
    private static final long INVALID_AD_EXPIRY = -1;
    private static final String KEY_ADS = "ads";
    private static final String KEY_AD_SET_EXPIRY = "expiry";
    private static final String KEY_IMPRESSION_ID = "impressionId";
    private static final String KEY_MACROS = "macros";
    public static final String KEY_REQUEST_ID = "requestId";
    private static final String MACRO_ADV_PRICE = "${advPrice}";
    public static final String MACRO_CTX_HASH = "${ctxhash}";
    private static final String TAG = ap.class.getSimpleName();
    private String mAdType;
    private boolean mCanLoadBeforeShow;
    private JSONObject mMacros;
    private long mPlacementId;
    private String adSetId = "";
    private String requestId = "";
    private boolean isAuctionClosed = true;
    private boolean isPod = false;
    private LinkedList<ai> ads = new LinkedList<>();
    private String adSetAuctionMeta = null;

    public static hq<ap> a() {
        return new hq().a(new hv(KEY_ADS, ap.class), (hu) new hs(new Constructor<List<ai>>() { // from class: com.inmobi.media.ap.1
            @Override // com.inmobi.commons.utils.json.Constructor
            public final /* synthetic */ List<ai> construct() {
                return new LinkedList();
            }
        }, ai.class));
    }

    public static ap a(JSONObject jSONObject, long j, String str, String str2, co coVar) {
        ap apVarA;
        ai next;
        try {
            long millis = -1;
            long jOptLong = jSONObject.optLong(KEY_AD_SET_EXPIRY, -1L);
            if (jOptLong > 0) {
                millis = TimeUnit.SECONDS.toMillis(jOptLong);
            }
            JSONArray jSONArray = jSONObject.getJSONArray(KEY_ADS);
            if (jSONArray.length() != 0 && (apVarA = a().a(jSONObject, ap.class)) != null && !TextUtils.isEmpty(apVarA.adSetId)) {
                apVarA.mPlacementId = j;
                apVarA.requestId = str2;
                apVarA.mAdType = str;
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    Iterator<ai> it = apVarA.ads.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (jSONObject2.optString(KEY_IMPRESSION_ID).equals(next.f())) {
                                try {
                                    am.a(next, jSONArray.getJSONObject(i), str, coVar, millis);
                                } catch (Exception e) {
                                    fq.a().a(new gq(e));
                                }
                            }
                        }
                        next = null;
                        break;
                    }
                    if (next != null) {
                        apVarA.ads.remove(next);
                    }
                }
                boolean zIsEmpty = apVarA.ads.isEmpty();
                if (!zIsEmpty) {
                    apVarA.mCanLoadBeforeShow = apVarA.ads.get(0).l();
                }
                if (zIsEmpty) {
                    return null;
                }
                return apVarA;
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public final LinkedList<ai> b() {
        return this.ads;
    }

    public final boolean c() {
        return this.isAuctionClosed;
    }

    public final boolean d() {
        return this.isPod;
    }

    public final String e() {
        return this.adSetId;
    }

    public final String f() {
        return this.mAdType;
    }

    public final String g() {
        return this.adSetAuctionMeta;
    }

    public final String h() {
        return this.requestId;
    }

    public final long i() {
        return this.mPlacementId;
    }

    public final boolean j() {
        return this.mCanLoadBeforeShow;
    }

    public final ai k() {
        try {
            if (!this.ads.isEmpty()) {
                this.ads.removeFirst();
            }
        } catch (Exception unused) {
        }
        return l();
    }

    public final ai l() {
        try {
            if (this.ads.isEmpty()) {
                return null;
            }
            return this.ads.getFirst();
        } catch (Exception unused) {
            return null;
        }
    }

    private ai a(String str) {
        for (ai aiVar : this.ads) {
            if (str.equals(aiVar.f())) {
                return aiVar;
            }
        }
        return null;
    }

    public final void a(JSONObject jSONObject, ez ezVar) throws Throwable {
        if (this.isAuctionClosed) {
            throw new IllegalStateException("Auction was already closed. Can't process UAS response");
        }
        String string = jSONObject.getString(KEY_REQUEST_ID);
        JSONArray jSONArray = jSONObject.getJSONArray(KEY_ADS);
        if (!this.requestId.equals(string)) {
            throw new IllegalArgumentException("UAS response supplied was of a different requestId");
        }
        int length = jSONArray.length();
        if (length == 0) {
            throw new IllegalArgumentException("UAS response supplied doesn't have any ads");
        }
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            String string2 = jSONObject2.getString(KEY_IMPRESSION_ID);
            this.mMacros = jSONObject2.optJSONObject(KEY_MACROS);
            ai aiVarA = a(string2);
            if (aiVarA != null) {
                aiVarA.a(this.mMacros);
                try {
                    aiVarA = am.a(aiVarA, ezVar);
                } catch (bf unused) {
                }
                if (aiVarA != null) {
                    JSONObject jSONObject3 = this.mMacros;
                    if (jSONObject3 != null) {
                        if (jSONObject3.has(MACRO_ADV_PRICE)) {
                            String string3 = this.mMacros.getString(MACRO_ADV_PRICE);
                            try {
                                if (aiVarA.transaction != null) {
                                    aiVarA.transaction.put(BUYER_PRICE, Double.parseDouble(string3));
                                    aiVarA.mAdContent.put("transaction", aiVarA.transaction);
                                }
                            } catch (Exception e) {
                                fq.a().a(new gq(e));
                            }
                        }
                        if (this.mMacros.has(MACRO_CTX_HASH)) {
                            String string4 = this.mMacros.getString(MACRO_CTX_HASH);
                            try {
                                if (aiVarA.transaction != null) {
                                    aiVarA.transaction.put(CTX_HASH_KEY, string4);
                                    aiVarA.mAdContent.put("transaction", aiVarA.transaction);
                                }
                            } catch (JSONException e2) {
                                fq.a().a(new gq(e2));
                            }
                        }
                    }
                    linkedList.add(aiVarA);
                }
            }
        }
        this.ads.clear();
        this.ads.addAll(linkedList);
        if (this.ads.isEmpty()) {
            throw new IllegalArgumentException("No matching ads to render");
        }
        this.isAuctionClosed = true;
    }

    public final JSONObject m() {
        return this.mMacros;
    }

    public final void a(ez ezVar, cy cyVar) {
        ai aiVarL = l();
        if (aiVarL != null) {
            cx cxVarA = cx.a();
            cxVarA.a.execute(new Runnable() { // from class: com.inmobi.media.cx.1
                final /* synthetic */ ai a;
                final /* synthetic */ ez b;
                final /* synthetic */ cy c;

                public AnonymousClass1() {
                    aiVar = aiVarL;
                    ezVar = ezVar;
                    cyVar = cyVar;
                }

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    cx.a(cx.this, aiVar, ezVar, cyVar);
                }
            });
        }
    }

    public final void a(ai aiVar) {
        try {
            if (l() != null) {
                this.ads.removeFirst();
            }
        } catch (Exception unused) {
        }
        this.ads.addFirst(aiVar);
    }
}
