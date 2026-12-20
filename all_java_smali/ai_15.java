package com.inmobi.media;

import android.text.TextUtils;
import com.inmobi.ads.AdMetaInfo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Ad.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ai {
    private static final boolean DEFAULT_ALLOW_AUTO_REDIRECTION = false;
    private static final long INVALID_AD_EXPIRY = -1;
    private static final String TAG = ai.class.getSimpleName();
    private static final String WIN_BEACON = "win_beacon";
    private String adAuctionMeta;
    private boolean allowAutoRedirection;
    private boolean applyBitmap;
    JSONArray assetUrls;
    private boolean canLoadBeforeShow;
    String impressionId;
    JSONObject mAdContent;
    String mAdType;
    float mBid;
    long mExpiryDurationInMillis;
    long mInsertionTimestampInMillis;
    boolean mIsPreloadWebView;
    private String mWebVast;
    String markupType;
    private String pubContent;
    private JSONArray trackers;
    JSONObject transaction;

    public ai() {
        this.markupType = "unknown";
        this.mWebVast = "";
        this.adAuctionMeta = null;
        this.impressionId = "";
        this.canLoadBeforeShow = true;
        this.pubContent = "";
        this.applyBitmap = false;
        this.trackers = null;
        this.allowAutoRedirection = false;
        this.mInsertionTimestampInMillis = System.currentTimeMillis();
    }

    ai(ai aiVar, JSONArray jSONArray) {
        this.markupType = "unknown";
        this.mWebVast = "";
        this.adAuctionMeta = null;
        this.impressionId = "";
        this.canLoadBeforeShow = true;
        this.pubContent = "";
        this.applyBitmap = false;
        this.trackers = null;
        this.allowAutoRedirection = false;
        hq.a(aiVar, this);
        this.assetUrls = jSONArray;
    }

    public final String a() {
        return this.mAdType;
    }

    public final JSONObject b() {
        return this.mAdContent;
    }

    public String c() {
        return this.mWebVast;
    }

    public boolean d() {
        return this.mIsPreloadWebView;
    }

    public boolean e() {
        return this.allowAutoRedirection;
    }

    public final String f() {
        return this.impressionId;
    }

    public AdMetaInfo g() {
        return new AdMetaInfo(u(), this.transaction);
    }

    private long w() {
        long j = this.mExpiryDurationInMillis;
        if (j == -1) {
            return -1L;
        }
        return this.mInsertionTimestampInMillis + j;
    }

    public boolean a(long j) {
        long jW;
        if (w() == -1) {
            jW = (this.mInsertionTimestampInMillis + TimeUnit.SECONDS.toMillis(j)) - System.currentTimeMillis();
        } else {
            jW = w() - System.currentTimeMillis();
        }
        return jW < 0;
    }

    public final Set<bb> h() {
        HashSet hashSet = new HashSet();
        try {
            if (this.assetUrls != null) {
                for (int i = 0; i < this.assetUrls.length(); i++) {
                    JSONObject jSONObject = new JSONObject(this.assetUrls.getString(i));
                    byte b = (byte) jSONObject.getInt("type");
                    String strOptString = jSONObject.optString("url");
                    if (!TextUtils.isEmpty(strOptString)) {
                        hashSet.add(new bb(b, strOptString));
                    }
                }
            }
            return hashSet;
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return hashSet;
        }
    }

    public final String i() {
        return this.markupType;
    }

    public void a(String str) {
        this.mWebVast = str;
    }

    public float j() {
        return this.mBid;
    }

    public String k() {
        return this.pubContent;
    }

    public void b(String str) throws JSONException {
        if ("inmobiJson".equals(i())) {
            this.mAdContent.put("pubContent", new JSONObject(str));
        } else {
            this.mAdContent.put("pubContent", str);
        }
        this.pubContent = str;
    }

    public boolean l() {
        return this.canLoadBeforeShow;
    }

    public JSONObject m() {
        return this.transaction;
    }

    final void a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.pubContent = this.pubContent.replace(next, jSONObject.getString(next));
            }
        }
        b(this.pubContent);
    }

    public JSONArray n() {
        return this.mAdContent.optJSONArray("trackingEvents");
    }

    public String o() {
        return this.mAdContent.optString("baseEventUrl", null);
    }

    public Long p() {
        try {
            if (this.mAdContent.has("asPlcId")) {
                return Long.valueOf(this.mAdContent.getLong("asPlcId"));
            }
            return null;
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return null;
        }
    }

    public long q() {
        return this.mAdContent.optLong("lineItemId", Long.MIN_VALUE);
    }

    public String r() {
        return this.adAuctionMeta;
    }

    public boolean s() {
        return this.applyBitmap;
    }

    public static Map<String, String> b(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("rewards")) {
            return null;
        }
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rewards");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.getString(next));
            }
        }
        return map;
    }

    public Map<String, String> t() {
        try {
            return b(this.mAdContent.getJSONObject("pubContent"));
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return null;
        }
    }

    public String u() {
        return this.mAdContent.optString("creativeId");
    }

    public List<String> v() {
        JSONArray jSONArrayOptJSONArray;
        if (this.trackers == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < this.trackers.length(); i++) {
            try {
                JSONObject jSONObject = this.trackers.getJSONObject(i);
                if (WIN_BEACON.equals(jSONObject.optString("type")) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("url")) != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        linkedList.add(jSONArrayOptJSONArray.getString(i2));
                    }
                }
            } catch (JSONException unused) {
                return null;
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return linkedList;
    }
}
