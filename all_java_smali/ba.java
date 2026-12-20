package com.my.target;

import android.content.Context;
import com.my.target.ads.Reward;
import com.my.target.common.MyTargetPrivacy;
import com.my.target.mediation.MediationAdapter;
import com.my.target.mediation.MediationInterstitialAdAdapter;
import com.my.target.mediation.MyTargetInterstitialAdAdapter;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ba extends az<MediationInterstitialAdAdapter> implements ap {
    private final com.my.target.a adConfig;
    final ap.a bt;
    private ap.b bx;

    class a implements MediationInterstitialAdAdapter.MediationInterstitialAdListener {
        private final cm bU;

        a(cm cmVar) {
            this.bU = cmVar;
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onClick(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            if (ba.this.bL != mediationInterstitialAdAdapter) {
                return;
            }
            Context context = ba.this.getContext();
            if (context != null) {
                im.a(this.bU.getStatHolder().K(TJAdUnitConstants.String.CLICK), context);
            }
            ba.this.bt.onClick();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onDismiss(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            if (ba.this.bL != mediationInterstitialAdAdapter) {
                return;
            }
            ba.this.bt.onDismiss();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onDisplay(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            if (ba.this.bL != mediationInterstitialAdAdapter) {
                return;
            }
            Context context = ba.this.getContext();
            if (context != null) {
                im.a(this.bU.getStatHolder().K("playbackStarted"), context);
            }
            ba.this.bt.onDisplay();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onLoad(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            if (ba.this.bL != mediationInterstitialAdAdapter) {
                return;
            }
            ae.a("MediationInterstitialAdEngine: data from " + this.bU.getName() + " ad network loaded successfully");
            ba.this.a(this.bU, true);
            ba.this.bt.onLoad();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onNoAd(String str, MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            if (ba.this.bL != mediationInterstitialAdAdapter) {
                return;
            }
            ae.a("MediationInterstitialAdEngine: no data from " + this.bU.getName() + " ad network");
            ba.this.a(this.bU, false);
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onVideoCompleted(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            if (ba.this.bL != mediationInterstitialAdAdapter) {
                return;
            }
            ba.this.bt.onVideoCompleted();
            Context context = ba.this.getContext();
            if (context != null) {
                im.a(this.bU.getStatHolder().K("reward"), context);
            }
            ap.b bVarAm = ba.this.am();
            if (bVarAm != null) {
                bVarAm.onReward(Reward.getDefault());
            }
        }
    }

    private ba(cl clVar, com.my.target.a aVar, ap.a aVar2) {
        super(clVar);
        this.adConfig = aVar;
        this.bt = aVar2;
    }

    public static ba a(cl clVar, com.my.target.a aVar, ap.a aVar2) {
        return new ba(clVar, aVar, aVar2);
    }

    @Override // com.my.target.ap
    public void a(ap.b bVar) {
        this.bx = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.my.target.az
    public void a(MediationInterstitialAdAdapter mediationInterstitialAdAdapter, cm cmVar, Context context) {
        az.a aVarA = az.a.a(cmVar.getPlacementId(), cmVar.getPayload(), cmVar.bN(), this.adConfig.getCustomParams().getAge(), this.adConfig.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), this.adConfig.isTrackingLocationEnabled(), this.adConfig.isTrackingEnvironmentEnabled());
        if (mediationInterstitialAdAdapter instanceof MyTargetInterstitialAdAdapter) {
            cn cnVarBP = cmVar.bP();
            if (cnVarBP instanceof cq) {
                ((MyTargetInterstitialAdAdapter) mediationInterstitialAdAdapter).setSection((cq) cnVarBP);
            }
        }
        try {
            mediationInterstitialAdAdapter.load(aVarA, new a(cmVar), context);
        } catch (Throwable th) {
            ae.b("MediationInterstitialAdEngine error: " + th.toString());
        }
    }

    @Override // com.my.target.az
    boolean a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationInterstitialAdAdapter;
    }

    public ap.b am() {
        return this.bx;
    }

    @Override // com.my.target.az
    void ap() {
        this.bt.onNoAd("No data for available ad networks");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.my.target.az
    /* JADX INFO: renamed from: ar, reason: merged with bridge method [inline-methods] */
    public MediationInterstitialAdAdapter ao() {
        return new MyTargetInterstitialAdAdapter();
    }

    @Override // com.my.target.ap
    public void destroy() {
        if (this.bL == 0) {
            ae.b("MediationInterstitialAdEngine error: can't destroy ad, adapter is not set");
            return;
        }
        try {
            ((MediationInterstitialAdAdapter) this.bL).destroy();
        } catch (Throwable th) {
            ae.b("MediationInterstitialAdEngine error: " + th.toString());
        }
        this.bL = null;
    }

    @Override // com.my.target.ap
    public void dismiss() {
        if (this.bL == 0) {
            ae.b("MediationInterstitialAdEngine error: can't dismiss ad, adapter is not set");
            return;
        }
        try {
            ((MediationInterstitialAdAdapter) this.bL).dismiss();
        } catch (Throwable th) {
            ae.b("MediationInterstitialAdEngine error: " + th.toString());
        }
    }

    @Override // com.my.target.ap
    public void o(Context context) {
        if (this.bL == 0) {
            ae.b("MediationInterstitialAdEngine error: can't show ad, adapter is not set");
            return;
        }
        try {
            ((MediationInterstitialAdAdapter) this.bL).show(context);
        } catch (Throwable th) {
            ae.b("MediationInterstitialAdEngine error: " + th.toString());
        }
    }
}
