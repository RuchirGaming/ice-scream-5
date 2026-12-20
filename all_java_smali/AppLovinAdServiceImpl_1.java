package com.applovin.impl.sdk;

import android.graphics.PointF;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.text.TextUtils;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AppLovinAdServiceImpl implements AppLovinAdService {
    private final k a;
    private final r b;
    private final Map<com.applovin.impl.sdk.a.d, b> d;
    private final Handler c = new Handler(Looper.getMainLooper());
    private final Object e = new Object();

    private class a implements AppLovinAdLoadListener {
        private final b b;

        private a(b bVar) {
            this.b = bVar;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            HashSet hashSet;
            AppLovinAdBase appLovinAdBase = (AppLovinAdBase) appLovinAd;
            com.applovin.impl.sdk.a.d adZone = appLovinAdBase.getAdZone();
            if (!(appLovinAd instanceof com.applovin.impl.sdk.a.h)) {
                AppLovinAdServiceImpl.this.a.X().a(appLovinAdBase);
                appLovinAd = new com.applovin.impl.sdk.a.h(adZone, AppLovinAdServiceImpl.this.a);
            }
            synchronized (this.b.a) {
                hashSet = new HashSet(this.b.c);
                this.b.c.clear();
                this.b.b = false;
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                AppLovinAdServiceImpl.this.a(appLovinAd, (AppLovinAdLoadListener) it.next());
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i) {
            HashSet hashSet;
            synchronized (this.b.a) {
                hashSet = new HashSet(this.b.c);
                this.b.c.clear();
                this.b.b = false;
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                AppLovinAdServiceImpl.this.a(i, (AppLovinAdLoadListener) it.next());
            }
        }
    }

    private static class b {
        final Object a;
        boolean b;
        final Collection<AppLovinAdLoadListener> c;

        private b() {
            this.a = new Object();
            this.c = new HashSet();
        }

        public String toString() {
            return "AdLoadState{, isWaitingForAd=" + this.b + ", pendingAdListeners=" + this.c + '}';
        }
    }

    AppLovinAdServiceImpl(k kVar) {
        this.a = kVar;
        this.b = kVar.z();
        HashMap map = new HashMap(5);
        this.d = map;
        map.put(com.applovin.impl.sdk.a.d.g(), new b());
        this.d.put(com.applovin.impl.sdk.a.d.h(), new b());
        this.d.put(com.applovin.impl.sdk.a.d.i(), new b());
        this.d.put(com.applovin.impl.sdk.a.d.j(), new b());
        this.d.put(com.applovin.impl.sdk.a.d.k(), new b());
    }

    private b a(com.applovin.impl.sdk.a.d dVar) {
        b bVar;
        synchronized (this.e) {
            bVar = this.d.get(dVar);
            if (bVar == null) {
                bVar = new b();
                this.d.put(dVar, bVar);
            }
        }
        return bVar;
    }

    private String a(String str, long j, int i, String str2, boolean z) {
        try {
            if (!StringUtils.isValidString(str)) {
                return null;
            }
            if (i < 0 || i > 100) {
                i = 0;
            }
            return Uri.parse(str).buildUpon().appendQueryParameter("et_s", Long.toString(j)).appendQueryParameter("pv", Integer.toString(i)).appendQueryParameter("vid_ts", str2).appendQueryParameter("uvs", Boolean.toString(z)).build().toString();
        } catch (Throwable th) {
            this.b.b("AppLovinAdService", "Unknown error parsing the video end url: " + str, th);
            return null;
        }
    }

    private String a(String str, long j, long j2, boolean z, int i) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("et_ms", Long.toString(j)).appendQueryParameter("vs_ms", Long.toString(j2));
        if (i != f.a) {
            builderAppendQueryParameter.appendQueryParameter("musw_ch", Boolean.toString(z));
            builderAppendQueryParameter.appendQueryParameter("musw_st", Boolean.toString(f.a(i)));
        }
        return builderAppendQueryParameter.build().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i, final AppLovinAdLoadListener appLovinAdLoadListener) {
        this.c.post(new Runnable() { // from class: com.applovin.impl.sdk.AppLovinAdServiceImpl.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    appLovinAdLoadListener.failedToReceiveAd(i);
                } catch (Throwable th) {
                    r.c("AppLovinAdService", "Unable to notify listener about ad load failure", th);
                }
            }
        });
    }

    private void a(Uri uri, com.applovin.impl.sdk.a.g gVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.b bVar) {
        if (appLovinAdView == null) {
            this.b.e("AppLovinAdService", "Unable to launch click - adView has been prematurely destroyed");
            return;
        }
        if (Utils.openUri(appLovinAdView.getContext(), uri, this.a)) {
            com.applovin.impl.sdk.utils.i.c(bVar.g(), gVar, appLovinAdView);
        }
        bVar.o();
    }

    private void a(com.applovin.impl.sdk.a.d dVar, com.applovin.impl.sdk.network.i iVar, a aVar) {
        AppLovinAdBase appLovinAdBaseB = this.a.X().b(dVar);
        if (appLovinAdBaseB == null) {
            a(new com.applovin.impl.sdk.e.j(dVar, iVar, aVar, this.a));
            return;
        }
        this.b.b("AppLovinAdService", "Using pre-loaded ad: " + appLovinAdBaseB + " for " + dVar);
        this.a.Z().a(appLovinAdBaseB, true, false);
        aVar.adReceived(appLovinAdBaseB);
    }

    private void a(com.applovin.impl.sdk.a.d dVar, com.applovin.impl.sdk.network.i iVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (dVar == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        if (appLovinAdLoadListener == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        this.a.z().b("AppLovinAdService", "Loading next ad of zone {" + dVar + "}...");
        b bVarA = a(dVar);
        synchronized (bVarA.a) {
            bVarA.c.add(appLovinAdLoadListener);
            if (bVarA.b) {
                this.b.b("AppLovinAdService", "Already waiting on an ad load...");
            } else {
                bVarA.b = true;
                a(dVar, iVar, new a(bVarA));
            }
        }
    }

    private void a(com.applovin.impl.sdk.d.a aVar) {
        if (!StringUtils.isValidString(aVar.a())) {
            this.b.d("AppLovinAdService", "Requested a postback dispatch for a null URL; nothing to do...");
        } else {
            this.a.S().a(com.applovin.impl.sdk.network.g.o().c(Utils.replaceCommonMacros(aVar.a())).d(StringUtils.isValidString(aVar.b()) ? Utils.replaceCommonMacros(aVar.b()) : null).b(aVar.c()).a(false).c(aVar.d()).a());
        }
    }

    private void a(com.applovin.impl.sdk.e.a aVar) {
        if (!this.a.d()) {
            r.h("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        this.a.a();
        this.a.Q().a(aVar, com.applovin.impl.sdk.e.o.a.MAIN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final AppLovinAd appLovinAd, final AppLovinAdLoadListener appLovinAdLoadListener) {
        this.c.post(new Runnable() { // from class: com.applovin.impl.sdk.AppLovinAdServiceImpl.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    appLovinAdLoadListener.adReceived(appLovinAd);
                } catch (Throwable th) {
                    r.c("AppLovinAdService", "Unable to notify listener about a newly loaded ad", th);
                }
            }
        });
    }

    private void a(List<com.applovin.impl.sdk.d.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<com.applovin.impl.sdk.d.a> it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public AppLovinAd dequeueAd(com.applovin.impl.sdk.a.d dVar) {
        AppLovinAdBase appLovinAdBaseC = this.a.X().c(dVar);
        this.b.b("AppLovinAdService", "Dequeued ad: " + appLovinAdBaseC + " for zone: " + dVar + "...");
        return appLovinAdBaseC;
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public String getBidToken() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        String strA = this.a.T().a();
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        return strA;
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public boolean hasPreloadedAd(AppLovinAdSize appLovinAdSize) {
        return this.a.X().a(com.applovin.impl.sdk.a.d.a(appLovinAdSize, AppLovinAdType.REGULAR));
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public boolean hasPreloadedAdForZoneId(String str) {
        if (TextUtils.isEmpty(str)) {
            r.i("AppLovinAdService", "Unable to check if ad is preloaded - invalid zone id");
            return false;
        }
        return this.a.X().a(com.applovin.impl.sdk.a.d.a(str));
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAd(AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        a(com.applovin.impl.sdk.a.d.a(appLovinAdSize, AppLovinAdType.REGULAR), (com.applovin.impl.sdk.network.i) null, appLovinAdLoadListener);
    }

    public void loadNextAd(String str, AppLovinAdSize appLovinAdSize, com.applovin.impl.sdk.network.i iVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        this.b.b("AppLovinAdService", "Loading next ad of zone {" + str + "} with size " + appLovinAdSize);
        a(com.applovin.impl.sdk.a.d.a(appLovinAdSize, AppLovinAdType.REGULAR, str), iVar, appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForAdToken(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        com.applovin.impl.sdk.e.a pVar;
        String strTrim = str != null ? str.trim() : null;
        if (TextUtils.isEmpty(strTrim)) {
            r.i("AppLovinAdService", "Invalid ad token specified");
            a(-8, appLovinAdLoadListener);
            return;
        }
        com.applovin.impl.sdk.a.c cVar = new com.applovin.impl.sdk.a.c(strTrim, this.a);
        if (cVar.b() != com.applovin.impl.sdk.a.c.a.REGULAR) {
            if (cVar.b() == com.applovin.impl.sdk.a.c.a.AD_RESPONSE_JSON) {
                JSONObject jSONObjectD = cVar.d();
                if (jSONObjectD != null) {
                    com.applovin.impl.sdk.utils.g.h(jSONObjectD, this.a);
                    com.applovin.impl.sdk.utils.g.d(jSONObjectD, this.a);
                    com.applovin.impl.sdk.utils.g.c(jSONObjectD, this.a);
                    com.applovin.impl.sdk.utils.g.e(jSONObjectD, this.a);
                    if (JsonUtils.getJSONArray(jSONObjectD, "ads", new JSONArray()).length() <= 0) {
                        this.b.e("AppLovinAdService", "No ad returned from the server for token: " + cVar);
                        appLovinAdLoadListener.failedToReceiveAd(204);
                        return;
                    }
                    this.b.b("AppLovinAdService", "Rendering ad for token: " + cVar);
                    com.applovin.impl.sdk.a.d zone = Utils.getZone(jSONObjectD, this.a);
                    com.applovin.impl.sdk.a.f.a aVar = new com.applovin.impl.sdk.a.f.a(zone, appLovinAdLoadListener, this.a);
                    aVar.a(true);
                    pVar = new com.applovin.impl.sdk.e.p(jSONObjectD, zone, com.applovin.impl.sdk.a.b.DECODED_AD_TOKEN_JSON, aVar, this.a);
                } else {
                    this.b.e("AppLovinAdService", "Unable to retrieve ad response JSON from token: " + cVar);
                }
            } else {
                r.i("AppLovinAdService", "Invalid ad token specified: " + cVar);
            }
            appLovinAdLoadListener.failedToReceiveAd(-8);
            return;
        }
        this.b.b("AppLovinAdService", "Loading next ad for token: " + cVar);
        pVar = new com.applovin.impl.sdk.e.k(cVar, appLovinAdLoadListener, this.a);
        a(pVar);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForZoneId(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No zone id specified");
        }
        this.b.b("AppLovinAdService", "Loading next ad of zone {" + str + "}");
        a(com.applovin.impl.sdk.a.d.a(str), (com.applovin.impl.sdk.network.i) null, appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForZoneIds(List<String> list, AppLovinAdLoadListener appLovinAdLoadListener) {
        List<String> listRemoveTrimmedEmptyStrings = CollectionUtils.removeTrimmedEmptyStrings(list);
        if (listRemoveTrimmedEmptyStrings == null || listRemoveTrimmedEmptyStrings.isEmpty()) {
            r.i("AppLovinAdService", "No zones were provided");
            a(-7, appLovinAdLoadListener);
            return;
        }
        this.b.b("AppLovinAdService", "Loading next ad for zones: " + listRemoveTrimmedEmptyStrings);
        a(new com.applovin.impl.sdk.e.i(listRemoveTrimmedEmptyStrings, appLovinAdLoadListener, this.a));
    }

    public void loadNextIncentivizedAd(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        this.b.b("AppLovinAdService", "Loading next incentivized ad of zone {" + str + "}");
        a(com.applovin.impl.sdk.a.d.b(str), (com.applovin.impl.sdk.network.i) null, appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void preloadAd(AppLovinAdSize appLovinAdSize) {
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void preloadAdForZoneId(String str) {
    }

    public String toString() {
        return "AppLovinAdService{adLoadStates=" + this.d + '}';
    }

    public void trackAndLaunchClick(com.applovin.impl.sdk.a.g gVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.b bVar, Uri uri, PointF pointF, boolean z) {
        if (gVar == null) {
            this.b.e("AppLovinAdService", "Unable to track ad view click. No ad specified");
            return;
        }
        this.b.b("AppLovinAdService", "Tracking click on an ad...");
        a(gVar.a(pointF, z));
        a(uri, gVar, appLovinAdView, bVar);
    }

    public void trackAndLaunchVideoClick(com.applovin.impl.sdk.a.g gVar, AppLovinAdView appLovinAdView, Uri uri, PointF pointF) {
        if (gVar == null) {
            this.b.e("AppLovinAdService", "Unable to track video click. No ad specified");
            return;
        }
        this.b.b("AppLovinAdService", "Tracking VIDEO click on an ad...");
        a(gVar.a(pointF));
        Utils.openUri(appLovinAdView.getContext(), uri, this.a);
    }

    public void trackAppKilled(com.applovin.impl.sdk.a.g gVar) {
        if (gVar == null) {
            this.b.e("AppLovinAdService", "Unable to track app killed. No ad specified");
            return;
        }
        this.b.b("AppLovinAdService", "Tracking app killed during ad...");
        List<com.applovin.impl.sdk.d.a> listAs = gVar.as();
        if (listAs != null && !listAs.isEmpty()) {
            for (com.applovin.impl.sdk.d.a aVar : listAs) {
                a(new com.applovin.impl.sdk.d.a(aVar.a(), aVar.b()));
            }
            return;
        }
        this.b.d("AppLovinAdService", "Unable to track app killed during AD #" + gVar.getAdIdNumber() + ". Missing app killed tracking URL.");
    }

    public void trackFullScreenAdClosed(com.applovin.impl.sdk.a.g gVar, long j, long j2, boolean z, int i) {
        r rVar = this.b;
        if (gVar == null) {
            rVar.e("AppLovinAdService", "Unable to track ad closed. No ad specified.");
            return;
        }
        rVar.b("AppLovinAdService", "Tracking ad closed...");
        List<com.applovin.impl.sdk.d.a> listAr = gVar.ar();
        if (listAr == null || listAr.isEmpty()) {
            this.b.d("AppLovinAdService", "Unable to track ad closed for AD #" + gVar.getAdIdNumber() + ". Missing ad close tracking URL." + gVar.getAdIdNumber());
            return;
        }
        for (com.applovin.impl.sdk.d.a aVar : listAr) {
            String strA = a(aVar.a(), j, j2, z, i);
            String strA2 = a(aVar.b(), j, j2, z, i);
            if (StringUtils.isValidString(strA)) {
                a(new com.applovin.impl.sdk.d.a(strA, strA2));
            } else {
                this.b.e("AppLovinAdService", "Failed to parse url: " + aVar.a());
            }
        }
    }

    public void trackImpression(com.applovin.impl.sdk.a.g gVar) {
        if (gVar == null) {
            this.b.e("AppLovinAdService", "Unable to track impression click. No ad specified");
            return;
        }
        this.b.b("AppLovinAdService", "Tracking impression on ad...");
        a(gVar.at());
        this.a.Z().a(gVar);
    }

    public void trackVideoEnd(com.applovin.impl.sdk.a.g gVar, long j, int i, boolean z) {
        r rVar = this.b;
        if (gVar == null) {
            rVar.e("AppLovinAdService", "Unable to track video end. No ad specified");
            return;
        }
        rVar.b("AppLovinAdService", "Tracking video end on ad...");
        List<com.applovin.impl.sdk.d.a> listAq = gVar.aq();
        if (listAq == null || listAq.isEmpty()) {
            this.b.d("AppLovinAdService", "Unable to submit persistent postback for AD #" + gVar.getAdIdNumber() + ". Missing video end tracking URL.");
            return;
        }
        String string = Long.toString(System.currentTimeMillis());
        for (com.applovin.impl.sdk.d.a aVar : listAq) {
            if (StringUtils.isValidString(aVar.a())) {
                String strA = a(aVar.a(), j, i, string, z);
                String strA2 = a(aVar.b(), j, i, string, z);
                if (strA != null) {
                    a(new com.applovin.impl.sdk.d.a(strA, strA2));
                } else {
                    this.b.e("AppLovinAdService", "Failed to parse url: " + aVar.a());
                }
            } else {
                this.b.d("AppLovinAdService", "Requested a postback dispatch for an empty video end URL; nothing to do...");
            }
        }
    }
}
