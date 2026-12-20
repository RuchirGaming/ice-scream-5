package com.fyber.inneractive.sdk.d;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.t;
import com.fyber.inneractive.sdk.config.v;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c implements IAConfigManager.OnConfigurationReadyAndValidListener, com.fyber.inneractive.sdk.e.a.InterfaceC0090a, com.fyber.inneractive.sdk.h.k.a {
    protected a a;
    protected InneractiveAdRequest b;
    public com.fyber.inneractive.sdk.h.k c;
    com.fyber.inneractive.sdk.e.a d;
    public com.fyber.inneractive.sdk.config.a.s e;
    private long g = 0;
    private final Runnable f = new Runnable() { // from class: com.fyber.inneractive.sdk.d.c.1
        @Override // java.lang.Runnable
        public final void run() {
            c.a(c.this);
        }
    };

    public interface a {
        void a(InneractiveAdRequest inneractiveAdRequest, g gVar);

        void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.j.e eVar, InneractiveInfrastructureError inneractiveInfrastructureError);
    }

    public final void a(InneractiveAdRequest inneractiveAdRequest, a aVar) {
        this.b = inneractiveAdRequest;
        this.a = aVar;
        if (IAConfigManager.j()) {
            c();
        } else {
            IAConfigManager.addListener(this);
            IAConfigManager.i();
        }
    }

    private void b(boolean z) {
        IAConfigManager.removeListener(this);
        com.fyber.inneractive.sdk.h.k kVar = this.c;
        if (kVar != null) {
            kVar.e = true;
            kVar.c = null;
            kVar.f.c = true;
            this.c = null;
        }
        com.fyber.inneractive.sdk.e.a aVar = this.d;
        if (aVar != null && z) {
            aVar.e();
            this.d = null;
        }
        this.b = null;
    }

    public final void a(boolean z) {
        b(z);
        d();
        this.a = null;
    }

    @Override // com.fyber.inneractive.sdk.config.IAConfigManager.OnConfigurationReadyAndValidListener
    public final void onConfigurationReadyAndValid(IAConfigManager iAConfigManager, boolean z, Exception exc) {
        IAConfigManager.removeListener(this);
        if (z) {
            c();
        } else {
            a(this.b, b(), InneractiveErrorCode.SDK_NOT_INITIALIZED_OR_CONFIG_ERROR);
        }
    }

    @Override // com.fyber.inneractive.sdk.h.k.a
    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.j.e eVar, InneractiveErrorCode inneractiveErrorCode) {
        d();
        if (IAlog.a <= 3) {
            Thread.dumpStack();
        }
        IAlog.a("%sgot onAdRequestFailed! with: %s", IAlog.a(this), inneractiveErrorCode);
        if (this.a != null) {
            InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(inneractiveErrorCode);
            if (eVar != null && eVar.l != null) {
                inneractiveInfrastructureError.setCause(new Exception(eVar.l + ": " + eVar.m));
            }
            this.a.a(inneractiveAdRequest, eVar, inneractiveInfrastructureError);
        }
    }

    @Override // com.fyber.inneractive.sdk.e.a.InterfaceC0090a
    public final void a() {
        a aVar;
        d();
        IAlog.a("%sgot onAdLoaded!", IAlog.a(this));
        com.fyber.inneractive.sdk.e.a aVar2 = this.d;
        if (aVar2 == null || (aVar = this.a) == null) {
            return;
        }
        aVar.a(this.b, aVar2.f());
    }

    @Override // com.fyber.inneractive.sdk.e.a.InterfaceC0090a
    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        d();
        IAlog.a("%sgot onFailedLoading! with: %s", IAlog.a(this), inneractiveInfrastructureError);
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(this.b, b(), inneractiveInfrastructureError);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:50:0x011a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0166  */
    /* JADX WARN: Code duplicated, block: B:61:0x016b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0183  */
    /* JADX WARN: Code duplicated, block: B:73:0x019b  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    private void c() {
        v vVar;
        boolean z;
        UnitDisplayType unitDisplayType;
        boolean z2;
        InneractiveAdRequest inneractiveAdRequest;
        long millis;
        InneractiveAdRequest inneractiveAdRequest2;
        com.fyber.inneractive.sdk.config.k kVarF;
        int iA;
        com.fyber.inneractive.sdk.config.s sVarB;
        a aVar;
        if (!InneractiveAdManager.wasInitialized() && (aVar = this.a) != null) {
            aVar.a(this.b, b(), new InneractiveInfrastructureError(InneractiveErrorCode.SDK_NOT_INITIALIZED));
        }
        com.fyber.inneractive.sdk.config.s sVarB2 = com.fyber.inneractive.sdk.config.a.b(this.b.getSpotId());
        com.fyber.inneractive.sdk.j.e eVarB = b();
        if (sVarB2 != null && !sVarB2.c) {
            a(false, eVarB);
            this.a.a(this.b, b(), new InneractiveInfrastructureError(InneractiveErrorCode.SPOT_DISABLED));
            return;
        }
        if (sVarB2 != null && sVarB2.iterator().hasNext()) {
            t tVarA = sVarB2.a();
            if (!(tVarA.c != null || ((vVar = tVarA.f) != null && (vVar.j == UnitDisplayType.INTERSTITIAL || vVar.j == UnitDisplayType.REWARDED)))) {
                this.a.a(this.b, b(), new InneractiveInfrastructureError(InneractiveErrorCode.UNSUPPORTED_SPOT));
                return;
            }
            com.fyber.inneractive.sdk.config.a.s sVarA = com.fyber.inneractive.sdk.config.a.s.a();
            this.e = sVarA;
            sVarA.a(this.b.getSpotId());
            InneractiveAdRequest inneractiveAdRequest3 = this.b;
            com.fyber.inneractive.sdk.h.k kVar = new com.fyber.inneractive.sdk.h.k(inneractiveAdRequest3, inneractiveAdRequest3.d, this.e, this);
            this.c = kVar;
            kVar.e = false;
            IAlog.b("IARemoteAdFetcher: requestAd called", new Object[0]);
            if (TextUtils.isEmpty(kVar.a.getSpotId())) {
                IAlog.e("appID is null or empty. Please provide a valid appID and re-try.", new Object[0]);
            } else {
                if (!com.fyber.inneractive.sdk.util.l.c("android.permission.INTERNET")) {
                    IAlog.e("INTERNET permission is missing. Please add it to the Manifest and re-try, otherwise ads will not be requested and displayed! ", new Object[0]);
                } else {
                    if (!com.fyber.inneractive.sdk.util.l.c("android.permission.ACCESS_NETWORK_STATE")) {
                        IAlog.e("It is recommended to add ACCESS_NETWORK_STATE permission to the Manifest for better targetting", new Object[0]);
                    }
                    if (!com.fyber.inneractive.sdk.util.l.c("android.permission.READ_PHONE_STATE")) {
                        IAlog.d("It is recomended to add the READ_PHONE_STATE permission to the manifest for better targetting", new Object[0]);
                    }
                    z = true;
                }
                unitDisplayType = null;
                if (!z) {
                    kVar.a(InneractiveErrorCode.INVALID_INPUT, null);
                    z2 = false;
                } else {
                    IAlog.a(IAlog.b, "%s %s", "AD_REQUEST", kVar.f.k());
                    IAConfigManager.h().a(kVar.f);
                    z2 = true;
                }
                if (z2) {
                    d();
                    inneractiveAdRequest = this.b;
                    if ((inneractiveAdRequest instanceof s) || inneractiveAdRequest.e <= 0) {
                        millis = 0;
                    } else {
                        IAConfigManager.f();
                        millis = TimeUnit.SECONDS.toMillis(3L);
                        if (inneractiveAdRequest.e <= millis) {
                            IAlog.d("************************************************************************************************************************", new Object[0]);
                            IAlog.d("*** Requested timeout was set to: %d millis which is less than the minimum of %d millis", Long.valueOf(inneractiveAdRequest.e), Long.valueOf(millis));
                            IAlog.d("*** You need to set the timeout to be more than the minimum.", new Object[0]);
                            IAlog.d("************************************************************************************************************************", new Object[0]);
                        } else {
                            millis = inneractiveAdRequest.e;
                        }
                    }
                    if (millis <= 0) {
                        inneractiveAdRequest2 = this.b;
                        if (inneractiveAdRequest2 != null && (sVarB = com.fyber.inneractive.sdk.config.a.b(inneractiveAdRequest2.getSpotId())) != null) {
                            for (t tVar : sVarB) {
                                if (tVar.c != null) {
                                    unitDisplayType = tVar.c.b;
                                }
                            }
                        }
                        kVarF = IAConfigManager.f();
                        if (unitDisplayType == UnitDisplayType.BANNER) {
                            iA = kVarF.a.a.a("in_flight_banner_timeout_sec", 10, 3);
                        } else {
                            iA = kVarF.a.a.a("in_flight_interstitial_timeout_sec", 25, 3);
                        }
                        millis = TimeUnit.SECONDS.toMillis(iA);
                    }
                    com.fyber.inneractive.sdk.util.m.a().postDelayed(this.f, millis);
                    this.g = System.currentTimeMillis();
                    IAlog.b("%sstart in flight timeout", IAlog.a(this));
                    return;
                }
                return;
            }
            z = false;
            unitDisplayType = null;
            if (!z) {
                kVar.a(InneractiveErrorCode.INVALID_INPUT, null);
                z2 = false;
            } else {
                IAlog.a(IAlog.b, "%s %s", "AD_REQUEST", kVar.f.k());
                IAConfigManager.h().a(kVar.f);
                z2 = true;
            }
            if (z2) {
                d();
                inneractiveAdRequest = this.b;
                if (inneractiveAdRequest instanceof s) {
                    millis = 0;
                } else {
                    millis = 0;
                }
                if (millis <= 0) {
                    inneractiveAdRequest2 = this.b;
                    if (inneractiveAdRequest2 != null) {
                        while (r0.hasNext()) {
                            if (tVar.c != null) {
                                unitDisplayType = tVar.c.b;
                            }
                        }
                    }
                    kVarF = IAConfigManager.f();
                    if (unitDisplayType == UnitDisplayType.BANNER) {
                        iA = kVarF.a.a.a("in_flight_banner_timeout_sec", 10, 3);
                    } else {
                        iA = kVarF.a.a.a("in_flight_interstitial_timeout_sec", 25, 3);
                    }
                    millis = TimeUnit.SECONDS.toMillis(iA);
                }
                com.fyber.inneractive.sdk.util.m.a().postDelayed(this.f, millis);
                this.g = System.currentTimeMillis();
                IAlog.b("%sstart in flight timeout", IAlog.a(this));
                return;
            }
            return;
        }
        if (sVarB2 == null) {
            a(true, eVarB);
            IAConfigManager.i();
        }
        IAlog.d("************************************************************************************************************************", new Object[0]);
        IAlog.d("*** Requested spot id '%s' doesn't exist within this application config - application Id: '%s'", this.b.getSpotId(), IAConfigManager.n.d);
        IAlog.d("*** Are you sure that you are using the correct application and spot ids, as defined for this application in the Inneractive console?", new Object[0]);
        IAlog.d("************************************************************************************************************************", new Object[0]);
        this.a.a(this.b, eVarB, new InneractiveInfrastructureError(InneractiveErrorCode.ERROR_CONFIGURATION_NO_SUCH_SPOT));
    }

    public final com.fyber.inneractive.sdk.j.e b() {
        com.fyber.inneractive.sdk.e.a aVar = this.d;
        if (aVar == null || aVar.f() == null) {
            return null;
        }
        return this.d.f().e();
    }

    private void d() {
        if (this.g > 0) {
            IAlog.b("%scancel in flight timeout after %d millis", IAlog.a(this), Long.valueOf(System.currentTimeMillis() - this.g));
            com.fyber.inneractive.sdk.util.m.a().removeCallbacks(this.f);
            this.g = 0L;
        }
    }

    private void a(boolean z, com.fyber.inneractive.sdk.j.e eVar) {
        String str;
        String spotId = this.b.getSpotId();
        String strA = IAConfigManager.n().a("KEY_MISSMATCH_STATS_SPOTS", "");
        if (strA.contains(String.format("-%s-", spotId))) {
            return;
        }
        com.fyber.inneractive.sdk.h.n.a aVar = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.l.MISSMATCH_SPOTID, this.b, eVar);
        if (z) {
            str = String.format("There is no %s spot ID in current app config", spotId);
        } else {
            str = String.format("spot ID %s is not active in current app config", spotId);
        }
        aVar.a(new com.fyber.inneractive.sdk.h.n.b().a(IronSourceConstants.EVENTS_ERROR_REASON, str));
        aVar.b(null);
        IAConfigManager.n().b("KEY_MISSMATCH_STATS_SPOTS", String.format("%s -%s-", strA, spotId));
    }

    @Override // com.fyber.inneractive.sdk.h.k.a
    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.j.e eVar) {
        IAlog.a("%sonAdDataAvailable: got response data: %s", IAlog.a(this), eVar);
        com.fyber.inneractive.sdk.j.a aVarA = com.fyber.inneractive.sdk.j.a.a(eVar.i);
        com.fyber.inneractive.sdk.e.a aVarB = com.fyber.inneractive.sdk.c.c.a.a.b(aVarA);
        this.d = aVarB;
        if (aVarB == null) {
            IAlog.d("%sonAdDataAvailable: Cannot find content handler for ad type: %s", IAlog.a(this), aVarA);
            a aVar = this.a;
            if (aVar != null) {
                aVar.a(inneractiveAdRequest, eVar, new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR));
                return;
            }
            return;
        }
        IAlog.a("%sonAdDataAvailable: found response loader: %s", IAlog.a(this), this.d);
        this.d.a(this.b, eVar, this.e, this);
    }

    static /* synthetic */ void a(c cVar) {
        IAlog.b("%sin flight timeout reached after %d millis", IAlog.a(cVar), Long.valueOf(System.currentTimeMillis() - cVar.g));
        cVar.a(cVar.b, cVar.b(), InneractiveErrorCode.IN_FLIGHT_TIMEOUT);
        cVar.b(true);
    }
}
