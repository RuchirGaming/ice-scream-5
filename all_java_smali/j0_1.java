package com.adcolony.sdk;

import android.webkit.WebView;
import com.google.common.base.Ascii;
import com.iab.omid.library.adcolony.adsession.AdEvents;
import com.iab.omid.library.adcolony.adsession.AdSession;
import com.iab.omid.library.adcolony.adsession.AdSessionConfiguration;
import com.iab.omid.library.adcolony.adsession.AdSessionContext;
import com.iab.omid.library.adcolony.adsession.CreativeType;
import com.iab.omid.library.adcolony.adsession.ImpressionType;
import com.iab.omid.library.adcolony.adsession.Owner;
import com.iab.omid.library.adcolony.adsession.VerificationScriptResource;
import com.iab.omid.library.adcolony.adsession.media.InteractionType;
import com.iab.omid.library.adcolony.adsession.media.MediaEvents;
import com.iab.omid.library.adcolony.adsession.media.Position;
import com.iab.omid.library.adcolony.adsession.media.VastProperties;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class j0 {
    private AdSession a;
    private AdEvents b;
    private MediaEvents c;
    private int e;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private String n;
    private String o;
    private List<VerificationScriptResource> d = new ArrayList();
    private String f = "";

    class a implements Runnable {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectB = x.b();
            JSONObject jSONObjectB2 = x.b();
            x.b(jSONObjectB2, "session_type", j0.this.e);
            x.a(jSONObjectB2, TapjoyConstants.TJC_SESSION_ID, j0.this.f);
            x.a(jSONObjectB2, "event", this.a);
            x.a(jSONObjectB, "type", "iab_hook");
            x.a(jSONObjectB, TJAdUnitConstants.String.MESSAGE, jSONObjectB2.toString());
            new c0("CustomMessage.controller_send", 0, jSONObjectB).d();
        }
    }

    class b implements AdColonyCustomMessageListener {

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ float c;

            a(String str, String str2, float f) {
                this.a = str;
                this.b = str2;
                this.c = f;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.equals(j0.this.o)) {
                    j0.this.a(this.b, this.c);
                    return;
                }
                AdColonyAdView adColonyAdView = com.adcolony.sdk.a.c().b().b().get(this.a);
                j0 omidManager = adColonyAdView != null ? adColonyAdView.getOmidManager() : null;
                if (omidManager != null) {
                    omidManager.a(this.b, this.c);
                }
            }
        }

        b() {
        }

        @Override // com.adcolony.sdk.AdColonyCustomMessageListener
        public void onAdColonyCustomMessage(AdColonyCustomMessage adColonyCustomMessage) {
            JSONObject jSONObjectB = x.b(adColonyCustomMessage.getMessage());
            String strI = x.i(jSONObjectB, "event_type");
            float fFloatValue = BigDecimal.valueOf(x.d(jSONObjectB, IronSourceConstants.EVENTS_DURATION)).floatValue();
            boolean zC = x.c(jSONObjectB, "replay");
            boolean zEquals = x.i(jSONObjectB, "skip_type").equals("dec");
            String strI2 = x.i(jSONObjectB, "asi");
            if (strI.equals(Tracker.Events.CREATIVE_SKIP) && zEquals) {
                j0.this.k = true;
                return;
            }
            if (zC && (strI.equals("start") || strI.equals("first_quartile") || strI.equals("midpoint") || strI.equals("third_quartile") || strI.equals("complete"))) {
                return;
            }
            s0.a(new a(strI2, strI, fFloatValue));
        }
    }

    j0(JSONObject jSONObject, String str) {
        this.e = -1;
        this.n = "";
        this.o = "";
        this.e = a(jSONObject);
        this.j = x.c(jSONObject, "skippable");
        this.l = x.e(jSONObject, "skip_offset");
        this.m = x.e(jSONObject, "video_duration");
        JSONArray jSONArrayB = x.b(jSONObject, "js_resources");
        JSONArray jSONArrayB2 = x.b(jSONObject, "verification_params");
        JSONArray jSONArrayB3 = x.b(jSONObject, "vendor_keys");
        this.o = str;
        for (int i = 0; i < jSONArrayB.length(); i++) {
            try {
                String strD = x.d(jSONArrayB2, i);
                String strD2 = x.d(jSONArrayB3, i);
                URL url = new URL(x.d(jSONArrayB, i));
                this.d.add((strD.equals("") || strD2.equals("")) ? !strD2.equals("") ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithParameters(strD2, url, strD));
            } catch (MalformedURLException unused) {
                new z.a().a("Invalid js resource url passed to Omid").a(z.j);
            }
        }
        try {
            this.n = com.adcolony.sdk.a.c().m().a(x.i(jSONObject, "filepath"), true).toString();
        } catch (IOException unused2) {
            new z.a().a("Error loading IAB JS Client").a(z.j);
        }
    }

    private void e() {
        AdColony.addCustomMessageListener(new b(), "viewability_ad_event");
    }

    int d() {
        return this.e;
    }

    void f() {
        this.h = true;
    }

    void b() {
        AdColony.removeCustomMessageListener("viewability_ad_event");
        this.a.finish();
        b("end_session");
        this.a = null;
    }

    AdSession c() {
        return this.a;
    }

    private int a(JSONObject jSONObject) {
        if (this.e == -1) {
            int iE = x.e(jSONObject, "ad_unit_type");
            String strI = x.i(jSONObject, "ad_type");
            if (iE == 0) {
                return 0;
            }
            if (iE == 1) {
                if (strI.equals("video")) {
                    return 0;
                }
                if (strI.equals("display")) {
                    return 1;
                }
                if (strI.equals("banner_display") || strI.equals("interstitial_display")) {
                    return 2;
                }
            }
        }
        return this.e;
    }

    private void b(String str) {
        try {
            s0.b.execute(new a(str));
        } catch (RejectedExecutionException e) {
            new z.a().a("ADCOmidManager.sendIabCustomMessage failed with error: " + e.toString()).a(z.j);
        }
    }

    void a(c cVar) {
        VastProperties vastPropertiesCreateVastPropertiesForNonSkippableMedia;
        if (this.i || this.e < 0 || this.a == null) {
            return;
        }
        b(cVar);
        e();
        this.c = this.e != 0 ? null : MediaEvents.createMediaEvents(this.a);
        this.a.start();
        this.b = AdEvents.createAdEvents(this.a);
        b("start_session");
        if (this.c != null) {
            Position position = Position.PREROLL;
            if (this.j) {
                vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForSkippableMedia(this.l, true, position);
            } else {
                vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(true, position);
            }
            this.b.loaded(vastPropertiesCreateVastPropertiesForNonSkippableMedia);
        } else {
            this.b.loaded();
        }
        this.i = true;
    }

    private void b(c cVar) {
        b("register_ad_view");
        u0 value = com.adcolony.sdk.a.c().A().get(Integer.valueOf(cVar.k()));
        if (value == null && !cVar.n().isEmpty()) {
            value = cVar.n().entrySet().iterator().next().getValue();
        }
        AdSession adSession = this.a;
        if (adSession != null && value != null) {
            adSession.registerAdView(value);
            value.e();
        } else if (adSession != null) {
            adSession.registerAdView(cVar);
            cVar.a(this.a);
            b("register_obstructions");
        }
    }

    void a() throws IllegalArgumentException {
        a((WebView) null);
    }

    void a(WebView webView) throws IllegalArgumentException {
        String str;
        List<VerificationScriptResource> list;
        if (this.e < 0 || (str = this.n) == null || str.equals("") || (list = this.d) == null) {
            return;
        }
        if (!list.isEmpty() || d() == 2) {
            i iVarC = com.adcolony.sdk.a.c();
            Owner owner = Owner.NATIVE;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            int iD = d();
            if (iD == 0) {
                AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.VIDEO, impressionType, owner, owner, false), AdSessionContext.createNativeAdSessionContext(iVarC.s(), this.n, this.d, null, null));
                this.a = adSessionCreateAdSession;
                this.f = adSessionCreateAdSession.getAdSessionId();
                b("inject_javascript");
                return;
            }
            if (iD == 1) {
                AdSession adSessionCreateAdSession2 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, impressionType, owner, null, false), AdSessionContext.createNativeAdSessionContext(iVarC.s(), this.n, this.d, null, null));
                this.a = adSessionCreateAdSession2;
                this.f = adSessionCreateAdSession2.getAdSessionId();
                b("inject_javascript");
                return;
            }
            if (iD != 2) {
                return;
            }
            AdSession adSessionCreateAdSession3 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, impressionType, owner, null, false), AdSessionContext.createHtmlAdSessionContext(iVarC.s(), webView, "", null));
            this.a = adSessionCreateAdSession3;
            this.f = adSessionCreateAdSession3.getAdSessionId();
        }
    }

    void a(String str) {
        a(str, 0.0f);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    void a(String str, float f) {
        if (!com.adcolony.sdk.a.d() || this.a == null) {
            return;
        }
        if (this.c != null || str.equals("start") || str.equals(Tracker.Events.CREATIVE_SKIP) || str.equals("continue") || str.equals("cancel")) {
            byte b2 = -1;
            try {
                switch (str.hashCode()) {
                    case -1941887438:
                        if (str.equals("first_quartile")) {
                            b2 = 1;
                        }
                        break;
                    case -1710060637:
                        if (str.equals("buffer_start")) {
                            b2 = Ascii.FF;
                        }
                        break;
                    case -1638835128:
                        if (str.equals("midpoint")) {
                            b2 = 2;
                        }
                        break;
                    case -1367724422:
                        if (str.equals("cancel")) {
                            b2 = 7;
                        }
                        break;
                    case -934426579:
                        if (str.equals(Tracker.Events.CREATIVE_RESUME)) {
                            b2 = Ascii.VT;
                        }
                        break;
                    case -651914917:
                        if (str.equals("third_quartile")) {
                            b2 = 3;
                        }
                        break;
                    case -599445191:
                        if (str.equals("complete")) {
                            b2 = 4;
                        }
                        break;
                    case -567202649:
                        if (str.equals("continue")) {
                            b2 = 5;
                        }
                        break;
                    case -342650039:
                        if (str.equals("sound_mute")) {
                            b2 = 8;
                        }
                        break;
                    case 3532159:
                        if (str.equals(Tracker.Events.CREATIVE_SKIP)) {
                            b2 = 6;
                        }
                        break;
                    case 106440182:
                        if (str.equals(Tracker.Events.CREATIVE_PAUSE)) {
                            b2 = 10;
                        }
                        break;
                    case 109757538:
                        if (str.equals("start")) {
                            b2 = 0;
                        }
                        break;
                    case 583742045:
                        if (str.equals("in_video_engagement")) {
                            b2 = Ascii.SO;
                        }
                        break;
                    case 823102269:
                        if (str.equals("html5_interaction")) {
                            b2 = Ascii.SI;
                        }
                        break;
                    case 1648173410:
                        if (str.equals("sound_unmute")) {
                            b2 = 9;
                        }
                        break;
                    case 1906584668:
                        if (str.equals("buffer_end")) {
                            b2 = Ascii.CR;
                        }
                        break;
                }
                switch (b2) {
                    case 0:
                        this.b.impressionOccurred();
                        MediaEvents mediaEvents = this.c;
                        if (mediaEvents != null) {
                            if (f <= 0.0f) {
                                f = this.m;
                            }
                            mediaEvents.start(f, 1.0f);
                        }
                        b(str);
                        break;
                    case 1:
                        this.c.firstQuartile();
                        b(str);
                        break;
                    case 2:
                        this.c.midpoint();
                        b(str);
                        break;
                    case 3:
                        this.c.thirdQuartile();
                        b(str);
                        break;
                    case 4:
                        this.k = true;
                        this.c.complete();
                        b(str);
                        break;
                    case 5:
                        b(str);
                        b();
                        break;
                    case 6:
                    case 7:
                        MediaEvents mediaEvents2 = this.c;
                        if (mediaEvents2 != null) {
                            mediaEvents2.skipped();
                        }
                        b(str);
                        b();
                        break;
                    case 8:
                        this.c.volumeChange(0.0f);
                        b(str);
                        break;
                    case 9:
                        this.c.volumeChange(1.0f);
                        b(str);
                        break;
                    case 10:
                        if (!this.g && !this.h && !this.k) {
                            this.c.pause();
                            b(str);
                            this.g = true;
                            this.h = false;
                            break;
                        }
                        break;
                    case 11:
                        if (this.g && !this.k) {
                            this.c.resume();
                            b(str);
                            this.g = false;
                            break;
                        }
                        break;
                    case 12:
                        this.c.bufferStart();
                        b(str);
                        break;
                    case 13:
                        this.c.bufferFinish();
                        b(str);
                        break;
                    case 14:
                    case 15:
                        this.c.adUserInteraction(InteractionType.CLICK);
                        b(str);
                        if (this.h && !this.g && !this.k) {
                            this.c.pause();
                            b(Tracker.Events.CREATIVE_PAUSE);
                            this.g = true;
                            this.h = false;
                            break;
                        }
                        break;
                    default:
                        break;
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                new z.a().a("Recording IAB event for ").a(str).a(" caused " + e.getClass()).a(z.h);
            }
        }
    }
}
