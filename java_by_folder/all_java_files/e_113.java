package com.applovin.impl.sdk.e;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class e extends c {
    private final com.applovin.impl.a.a c;

    public e(com.applovin.impl.a.a aVar, com.applovin.impl.sdk.k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheVastAd", aVar, kVar, appLovinAdLoadListener);
        this.c = aVar;
    }

    private void j() {
        String str;
        String str2;
        String str3;
        if (b()) {
            return;
        }
        if (this.c.aQ()) {
            com.applovin.impl.a.b bVarN = this.c.n();
            if (bVarN != null) {
                com.applovin.impl.a.e eVarB = bVarN.b();
                if (eVarB != null) {
                    Uri uriB = eVarB.b();
                    String string = uriB != null ? uriB.toString() : "";
                    String strC = eVarB.c();
                    if (!URLUtil.isValidUrl(string) && !StringUtils.isValidString(strC)) {
                        c("Companion ad does not have any resources attached. Skipping...");
                        return;
                    }
                    if (eVarB.a() == com.applovin.impl.a.e.a.STATIC) {
                        a("Caching static companion ad at " + string + "...");
                        Uri uriB2 = b(string, Collections.emptyList(), false);
                        if (uriB2 != null) {
                            eVarB.a(uriB2);
                            this.c.a(true);
                            return;
                        }
                        str2 = "Failed to cache static companion ad";
                    } else {
                        if (eVarB.a() == com.applovin.impl.a.e.a.HTML) {
                            if (StringUtils.isValidString(string)) {
                                a("Begin caching HTML companion ad. Fetching from " + string + "...");
                                strC = f(string);
                                if (StringUtils.isValidString(strC)) {
                                    str3 = "HTML fetched. Caching HTML now...";
                                } else {
                                    str2 = "Unable to load companion ad resources from " + string;
                                }
                            } else {
                                str3 = "Caching provided HTML for companion ad. No fetch required. HTML: " + strC;
                            }
                            a(str3);
                            eVarB.a(a(strC, Collections.emptyList(), this.c));
                            this.c.a(true);
                            return;
                        }
                        if (eVarB.a() != com.applovin.impl.a.e.a.IFRAME) {
                            return;
                        } else {
                            str = "Skip caching of iFrame resource...";
                        }
                    }
                } else {
                    str2 = "Failed to retrieve non-video resources from companion ad. Skipping...";
                }
                d(str2);
                return;
            }
            str = "No companion ad provided. Skipping...";
        } else {
            str = "Companion ad caching disabled. Skipping...";
        }
        a(str);
    }

    private void k() {
        com.applovin.impl.a.k kVarM;
        Uri uriB;
        if (b()) {
            return;
        }
        if (!this.c.aR()) {
            a("Video caching disabled. Skipping...");
            return;
        }
        if (this.c.l() == null || (kVarM = this.c.m()) == null || (uriB = kVarM.b()) == null) {
            return;
        }
        Uri uriA = a(uriB.toString(), Collections.emptyList(), false);
        if (uriA == null) {
            d("Failed to cache video file: " + kVarM);
            return;
        }
        a("Video file successfully cached into: " + uriA);
        kVarM.a(uriA);
    }

    private void l() {
        String strAO;
        String str;
        if (b()) {
            return;
        }
        if (this.c.aP() != null) {
            a("Begin caching HTML template. Fetching from " + this.c.aP() + "...");
            strAO = a(this.c.aP().toString(), this.c.J());
        } else {
            strAO = this.c.aO();
        }
        if (StringUtils.isValidString(strAO)) {
            com.applovin.impl.a.a aVar = this.c;
            aVar.a(a(strAO, aVar.J(), this.c));
            str = "Finish caching HTML template " + this.c.aO() + " for ad #" + this.c.getAdIdNumber();
        } else {
            str = "Unable to load HTML template";
        }
        a(str);
    }

    @Override // com.applovin.impl.sdk.e.c, java.lang.Runnable
    public void run() {
        super.run();
        if (this.c.f()) {
            a("Begin caching for VAST streaming ad #" + this.a.getAdIdNumber() + "...");
            c();
            if (this.c.g()) {
                i();
            }
            if (this.c.e() == com.applovin.impl.a.a.b.COMPANION_AD) {
                j();
                l();
            } else {
                k();
            }
            if (!this.c.g()) {
                i();
            }
            if (this.c.e() == com.applovin.impl.a.a.b.COMPANION_AD) {
                k();
            } else {
                j();
                l();
            }
        } else {
            a("Begin caching for VAST ad #" + this.a.getAdIdNumber() + "...");
            c();
            j();
            k();
            l();
            i();
        }
        a("Finished caching VAST ad #" + this.c.getAdIdNumber());
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c.getCreatedAtMillis();
        com.applovin.impl.sdk.d.d.a(this.c, this.b);
        com.applovin.impl.sdk.d.d.a(jCurrentTimeMillis, this.c, this.b);
        a(this.c);
        this.c.c();
        a();
    }
}
