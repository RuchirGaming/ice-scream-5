package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.google.common.base.Ascii;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: UnifiedAdManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class ah extends r.a {
    public static final String a = "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ";
    public static final String b = "Ad show is already called. Please wait for the the ad to be shown.";
    public static final String c = "preload() and load() cannot be called on the same instance, please use a different instance.";
    public static final String d = "Please make an ad request first in order to start loading the ad.";
    public static final String e = "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ";
    private static final String k = ah.class.getSimpleName();
    PublisherCallbacks h;
    AdMetaInfo j;
    byte f = 0;
    Boolean g = null;
    final Handler i = new Handler(Looper.getMainLooper());

    public abstract r m();

    ah() {
    }

    void c(final r rVar, final InMobiAdRequestStatus inMobiAdRequestStatus) {
        this.f = (byte) 3;
        this.i.post(new Runnable() { // from class: com.inmobi.media.ah.1
            @Override // java.lang.Runnable
            public final void run() {
                r rVar2 = rVar;
                if (rVar2 != null) {
                    rVar2.f((byte) 1);
                }
                if (ah.this.h != null) {
                    ah.this.h.onAdLoadFailed(inMobiAdRequestStatus);
                }
            }
        });
    }

    @Override // com.inmobi.media.r.a
    public void a(AdMetaInfo adMetaInfo) {
        this.f = (byte) 7;
    }

    @Override // com.inmobi.media.r.a
    public void a(final InMobiAdRequestStatus inMobiAdRequestStatus) {
        this.f = (byte) 3;
        this.i.post(new Runnable() { // from class: com.inmobi.media.ah.3
            @Override // java.lang.Runnable
            public final void run() {
                if (ah.this.h != null) {
                    ah.this.h.onAdFetchFailed(inMobiAdRequestStatus);
                }
            }
        });
    }

    @Override // com.inmobi.media.r.a
    public final void b() {
        byte b2 = this.f;
        if (b2 == 4 || b2 == 5) {
            return;
        }
        this.i.post(new Runnable() { // from class: com.inmobi.media.ah.4
            @Override // java.lang.Runnable
            public final void run() {
                if (ah.this.h != null) {
                    ah.this.h.onAdWillDisplay();
                }
            }
        });
        this.f = (byte) 4;
    }

    @Override // com.inmobi.media.r.a
    public void c(final AdMetaInfo adMetaInfo) {
        if (this.f != 5) {
            this.j = adMetaInfo;
            this.i.post(new Runnable() { // from class: com.inmobi.media.ah.5
                @Override // java.lang.Runnable
                public final void run() {
                    if (ah.this.h != null) {
                        ah.this.h.onAdDisplayed(adMetaInfo);
                    }
                }
            });
            this.f = (byte) 5;
        }
    }

    @Override // com.inmobi.media.r.a
    public void a(r rVar, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (c(inMobiAdRequestStatus) && rVar != null) {
            rVar.b(inMobiAdRequestStatus);
        } else {
            c(rVar, inMobiAdRequestStatus);
        }
    }

    boolean c(InMobiAdRequestStatus inMobiAdRequestStatus) {
        return inMobiAdRequestStatus == null || InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR == inMobiAdRequestStatus.getStatusCode() || InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE == inMobiAdRequestStatus.getStatusCode();
    }

    @Override // com.inmobi.media.r.a
    public void a(final Map<Object, Object> map) {
        this.i.post(new Runnable() { // from class: com.inmobi.media.ah.6
            @Override // java.lang.Runnable
            public final void run() {
                if (ah.this.h != null) {
                    ah.this.h.onAdClicked(map);
                }
            }
        });
    }

    public void b(PublisherCallbacks publisherCallbacks) {
        r rVarM = m();
        if (rVarM != null) {
            this.h = publisherCallbacks;
            rVarM.z();
        }
    }

    @Override // com.inmobi.media.r.a
    public final void a(r rVar, boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (z) {
            rVar.S();
        } else {
            rVar.D();
        }
        b(rVar, z, inMobiAdRequestStatus);
    }

    void b(r rVar, boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (z) {
            return;
        }
        c(rVar, inMobiAdRequestStatus);
    }

    public String C() {
        AdMetaInfo adMetaInfo = this.j;
        return adMetaInfo == null ? "" : adMetaInfo.getCreativeID();
    }

    public void a(byte[] bArr, PublisherCallbacks publisherCallbacks) {
        Boolean bool = this.g;
        if (bool != null && bool.booleanValue()) {
            ha.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            return;
        }
        this.g = Boolean.FALSE;
        this.f = (byte) 1;
        r rVarM = m();
        if (rVarM != null) {
            this.h = publisherCallbacks;
            rVarM.a(bArr);
        }
    }

    public JSONObject D() {
        AdMetaInfo adMetaInfo = this.j;
        return adMetaInfo == null ? new JSONObject() : adMetaInfo.getBidInfo();
    }

    @Override // com.inmobi.media.r.a
    public void b(AdMetaInfo adMetaInfo) {
        this.j = adMetaInfo;
        r rVarM = m();
        if (rVarM != null) {
            rVarM.f((byte) 1);
        }
    }

    @Override // com.inmobi.media.r.a
    public void b(r rVar, InMobiAdRequestStatus inMobiAdRequestStatus) {
        c(rVar, inMobiAdRequestStatus);
    }

    @Override // com.inmobi.media.r.a
    public void d() {
        this.i.post(new Runnable() { // from class: com.inmobi.media.ah.7
            @Override // java.lang.Runnable
            public final void run() {
                if (ah.this.h != null) {
                    ah.this.h.onUserLeftApplication();
                }
            }
        });
    }

    @Override // com.inmobi.media.r.a
    public void b(final Map<Object, Object> map) {
        this.i.post(new Runnable() { // from class: com.inmobi.media.ah.8
            @Override // java.lang.Runnable
            public final void run() {
                if (ah.this.h != null) {
                    ah.this.h.onRewardsUnlocked(map);
                }
            }
        });
    }

    @Override // com.inmobi.media.r.a
    public void a(final byte[] bArr) {
        this.i.post(new Runnable() { // from class: com.inmobi.media.ah.9
            @Override // java.lang.Runnable
            public final void run() {
                if (ah.this.h != null) {
                    ah.this.h.onRequestPayloadCreated(bArr);
                }
            }
        });
    }

    @Override // com.inmobi.media.r.a
    public void b(final InMobiAdRequestStatus inMobiAdRequestStatus) {
        this.i.post(new Runnable() { // from class: com.inmobi.media.ah.10
            @Override // java.lang.Runnable
            public final void run() {
                if (ah.this.h != null) {
                    ah.this.h.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
                }
            }
        });
    }

    boolean a(String str, String str2, PublisherCallbacks publisherCallbacks) {
        r rVarM = m();
        PublisherCallbacks publisherCallbacks2 = this.h;
        if (publisherCallbacks2 != null && publisherCallbacks != null && publisherCallbacks2.getType() != publisherCallbacks.getType()) {
            ha.a((byte) 1, k, c);
            if (rVarM != null) {
                rVarM.b((byte) 54);
            }
            return false;
        }
        byte b2 = this.f;
        if (b2 != 1) {
            if (b2 == 5) {
                ha.a((byte) 1, str, a.concat(String.valueOf(str2)));
                c(m(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                if (rVarM != null) {
                    rVarM.a(Ascii.SI);
                }
                return false;
            }
            if (b2 != 8) {
                return true;
            }
        }
        ha.a((byte) 1, str, e.concat(String.valueOf(str2)));
        if (rVarM != null) {
            rVarM.b((byte) 53);
        }
        return false;
    }

    boolean a(String str, String str2) throws IllegalStateException {
        r rVarM = m();
        byte b2 = this.f;
        if (b2 != 1) {
            if (b2 == 5) {
                ha.a((byte) 1, str, a.concat(String.valueOf(str2)));
                if (rVarM != null) {
                    rVarM.a(Ascii.SI);
                }
                c(rVarM, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                return false;
            }
            if (b2 == 7) {
                return true;
            }
            if (b2 != 8) {
                throw new IllegalStateException(d);
            }
        }
        ha.a((byte) 1, str, e.concat(String.valueOf(str2)));
        return false;
    }

    @Override // com.inmobi.media.r.a
    public void c() {
        this.i.post(new Runnable() { // from class: com.inmobi.media.ah.2
            @Override // java.lang.Runnable
            public final void run() {
                if (ah.this.h != null) {
                    ah.this.h.onAdDismissed();
                }
            }
        });
    }
}
