package com.my.target;

import android.content.Context;
import com.my.target.common.models.AudioData;
import com.my.target.instreamads.InstreamAudioAd;
import com.my.target.instreamads.InstreamAudioAdPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class au {
    private final com.my.target.a adConfig;
    private cr<AudioData> bd;
    private cf<AudioData> be;
    private List<cf<AudioData>> bg;
    private float bh;
    private int bi;
    private int bj;
    private final InstreamAudioAd bn;
    private final cp bo;
    private final ai bp;
    private InstreamAudioAd.InstreamAudioAdBanner bq;
    private List<InstreamAudioAd.InstreamAdCompanionBanner> br;
    private final hx clickHandler;
    private int loadingTimeoutSeconds;
    private float[] midpoints = new float[0];

    class a implements ai.b {
        private a() {
        }

        @Override // com.my.target.ai.b
        public void a(float f, float f2, cf cfVar) {
            InstreamAudioAd.InstreamAudioAdListener listener;
            if (au.this.bd == null || au.this.be != cfVar || au.this.bq == null || (listener = au.this.bn.getListener()) == null) {
                return;
            }
            listener.onBannerTimeLeftChange(f, f2, au.this.bn);
        }

        @Override // com.my.target.ai.b
        public void a(String str, cf cfVar) {
            if (au.this.bd == null || au.this.be != cfVar) {
                return;
            }
            InstreamAudioAd.InstreamAudioAdListener listener = au.this.bn.getListener();
            if (listener != null) {
                listener.onError(str, au.this.bn);
            }
            au.this.ak();
        }

        @Override // com.my.target.ai.b
        public void b(cf cfVar) {
            if (au.this.bd == null || au.this.be != cfVar || au.this.bq == null) {
                return;
            }
            ae.a("Ad shown, banner Id = " + cfVar.getId());
            InstreamAudioAd.InstreamAudioAdListener listener = au.this.bn.getListener();
            if (listener != null) {
                listener.onBannerStart(au.this.bn, au.this.bq);
            }
        }

        @Override // com.my.target.ai.b
        public void c(cf cfVar) {
            InstreamAudioAd.InstreamAudioAdListener listener;
            if (au.this.bd == null || au.this.be != cfVar || au.this.bq == null || (listener = au.this.bn.getListener()) == null) {
                return;
            }
            listener.onBannerComplete(au.this.bn, au.this.bq);
        }

        @Override // com.my.target.ai.b
        public void d(cf cfVar) {
            if (au.this.bd == null || au.this.be != cfVar || au.this.bq == null) {
                return;
            }
            InstreamAudioAd.InstreamAudioAdListener listener = au.this.bn.getListener();
            if (listener != null) {
                listener.onBannerComplete(au.this.bn, au.this.bq);
            }
            au.this.ak();
        }
    }

    private au(InstreamAudioAd instreamAudioAd, cp cpVar, com.my.target.a aVar) {
        this.bn = instreamAudioAd;
        this.bo = cpVar;
        this.adConfig = aVar;
        ai aiVarQ = ai.q();
        this.bp = aiVarQ;
        aiVarQ.a(new a());
        this.clickHandler = hx.eD();
    }

    public static au a(InstreamAudioAd instreamAudioAd, cp cpVar, com.my.target.a aVar) {
        return new au(instreamAudioAd, cpVar, aVar);
    }

    private bz a(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        String str;
        cf<AudioData> cfVar;
        if (this.br == null || this.bq == null || (cfVar = this.be) == null) {
            str = "can't find companion banner: no playing banner";
        } else {
            ArrayList<bz> companionBanners = cfVar.getCompanionBanners();
            int iIndexOf = this.br.indexOf(instreamAdCompanionBanner);
            if (iIndexOf >= 0 && iIndexOf < companionBanners.size()) {
                return companionBanners.get(iIndexOf);
            }
            str = "can't find companion banner: provided instreamAdCompanionBanner not found in current playing banner";
        }
        ae.a(str);
        return null;
    }

    private void a(bp bpVar, final cr<AudioData> crVar) {
        Context context = this.bp.getContext();
        if (context == null) {
            ae.a("can't load doAfter service: context is null");
            return;
        }
        ae.a("loading doAfter service: " + bpVar.getUrl());
        i.a(bpVar, this.adConfig, this.loadingTimeoutSeconds).a(new i.b() { // from class: com.my.target.au.1
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cp cpVar, String str) {
                au.this.a((cr<AudioData>) crVar, cpVar, str);
            }
        }).a(context);
    }

    private void a(cf cfVar, String str) {
        if (cfVar == null) {
            ae.a("can't send stat: banner is null");
            return;
        }
        Context context = this.bp.getContext();
        if (context == null) {
            ae.a("can't send stat: context is null");
        } else {
            im.a(cfVar.getStatHolder().K(str), context);
        }
    }

    private void a(cr<AudioData> crVar) {
        if (crVar == this.bd) {
            if ("midroll".equals(crVar.getName())) {
                this.bd.t(this.bj);
            }
            this.bd = null;
            this.be = null;
            this.bq = null;
            this.bi = -1;
            InstreamAudioAd.InstreamAudioAdListener listener = this.bn.getListener();
            if (listener != null) {
                listener.onComplete(crVar.getName(), this.bn);
            }
        }
    }

    private void a(cr<AudioData> crVar, float f) {
        ArrayList arrayList = new ArrayList();
        Iterator it = crVar.ca().iterator();
        while (it.hasNext()) {
            cf cfVar = (cf) it.next();
            if (cfVar.getPoint() == f) {
                arrayList.add(cfVar);
            }
        }
        int size = arrayList.size();
        if (size > 0 && this.bi < size - 1) {
            this.bg = arrayList;
            ak();
            return;
        }
        ArrayList<bp> arrayListJ = crVar.j(f);
        if (arrayListJ.size() > 0) {
            a(arrayListJ, crVar, f);
            return;
        }
        ae.a("There is no one midpoint service for point: " + f);
        b(crVar, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(cr<AudioData> crVar, cp cpVar, String str) {
        if (cpVar != null) {
            cr<AudioData> crVarW = cpVar.w(crVar.getName());
            if (crVarW != null) {
                crVar.b(crVarW);
            }
            if (crVar == this.bd) {
                this.bg = crVar.ca();
                ak();
                return;
            }
            return;
        }
        if (str != null) {
            ae.a("loading doAfter service failed: " + str);
        }
        if (crVar == this.bd) {
            b(crVar, this.bh);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(cr<AudioData> crVar, cp cpVar, String str, float f) {
        if (cpVar != null) {
            cr<AudioData> crVarW = cpVar.w(crVar.getName());
            if (crVarW != null) {
                crVar.b(crVarW);
            }
            if (crVar == this.bd && f == this.bh) {
                a(crVar, f);
                return;
            }
            return;
        }
        if (str != null) {
            ae.a("loading midpoint services failed: " + str);
        }
        if (crVar == this.bd && f == this.bh) {
            b(crVar, f);
        }
    }

    private void a(ArrayList<bp> arrayList, final cr<AudioData> crVar, final float f) {
        Context context = this.bp.getContext();
        if (context == null) {
            ae.a("can't load midpoint services: context is null");
            return;
        }
        ae.a("loading midpoint services for point: " + f);
        i.a(arrayList, this.adConfig, this.loadingTimeoutSeconds).a(new i.b() { // from class: com.my.target.au.2
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cp cpVar, String str) {
                au.this.a((cr<AudioData>) crVar, cpVar, str, f);
            }
        }).a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ak() {
        List<cf<AudioData>> list;
        if (this.bd == null) {
            return;
        }
        if (this.bj == 0 || (list = this.bg) == null) {
            b(this.bd, this.bh);
            return;
        }
        int i = this.bi + 1;
        if (i >= list.size()) {
            b(this.bd, this.bh);
            return;
        }
        this.bi = i;
        cf<AudioData> cfVar = this.bg.get(i);
        if ("statistics".equals(cfVar.getType())) {
            a(cfVar, "playbackStarted");
            ak();
            return;
        }
        int i2 = this.bj;
        if (i2 > 0) {
            this.bj = i2 - 1;
        }
        this.be = cfVar;
        this.bq = InstreamAudioAd.InstreamAudioAdBanner.newBanner(cfVar);
        this.br = new ArrayList(this.bq.companionBanners);
        this.bp.a(cfVar);
    }

    private void b(cr<AudioData> crVar, float f) {
        bp bpVarCc = crVar.cc();
        if (bpVarCc == null) {
            a(crVar);
            return;
        }
        if (!"midroll".equals(crVar.getName())) {
            a(bpVarCc, crVar);
            return;
        }
        bpVarCc.t(true);
        bpVarCc.setPoint(f);
        ArrayList<bp> arrayList = new ArrayList<>();
        arrayList.add(bpVarCc);
        ae.a("using doAfter service for point: " + f);
        a(arrayList, crVar, f);
    }

    public void a(float[] fArr) {
        this.midpoints = fArr;
    }

    public void destroy() {
        this.bp.destroy();
    }

    public void e(int i) {
        this.loadingTimeoutSeconds = i;
    }

    public InstreamAudioAd.InstreamAudioAdBanner getCurrentBanner() {
        return this.bq;
    }

    public InstreamAudioAdPlayer getPlayer() {
        return this.bp.getPlayer();
    }

    public float getVolume() {
        return this.bp.getVolume();
    }

    public void handleCompanionClick(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context context = this.bp.getContext();
        if (context == null) {
            ae.a("can't handle click: context is null");
            return;
        }
        bz bzVarA = a(instreamAdCompanionBanner);
        if (bzVarA == null) {
            ae.a("can't handle click: companion banner not found");
        } else {
            this.clickHandler.a(bzVarA, context);
        }
    }

    public void handleCompanionClick(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner, Context context) {
        bz bzVarA = a(instreamAdCompanionBanner);
        if (bzVarA == null) {
            ae.a("can't handle click: companion banner not found");
        } else {
            this.clickHandler.a(bzVarA, context);
        }
    }

    public void handleCompanionShow(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context context = this.bp.getContext();
        if (context == null) {
            ae.a("can't handle show: context is null");
            return;
        }
        bz bzVarA = a(instreamAdCompanionBanner);
        if (bzVarA == null) {
            ae.a("can't handle show: companion banner not found");
        } else {
            im.a(bzVarA.getStatHolder().K("playbackStarted"), context);
        }
    }

    public void pause() {
        if (this.bd != null) {
            this.bp.pause();
        }
    }

    public void resume() {
        if (this.bd != null) {
            this.bp.resume();
        }
    }

    public void setPlayer(InstreamAudioAdPlayer instreamAudioAdPlayer) {
        this.bp.setPlayer(instreamAudioAdPlayer);
    }

    public void setVolume(float f) {
        this.bp.setVolume(f);
    }

    public void skip() {
        a(this.be, "closedByUser");
        stop();
    }

    public void skipBanner() {
        a(this.be, "closedByUser");
        this.bp.stop();
        ak();
    }

    public void start(String str) {
        stop();
        cr<AudioData> crVarW = this.bo.w(str);
        this.bd = crVarW;
        if (crVarW == null) {
            ae.a("no section with name " + str);
            return;
        }
        this.bp.setConnectionTimeout(crVarW.bY());
        this.bj = this.bd.bZ();
        this.bi = -1;
        this.bg = this.bd.ca();
        ak();
    }

    public void startMidroll(float f) {
        stop();
        boolean z = false;
        for (float f2 : this.midpoints) {
            if (Float.compare(f2, f) == 0) {
                z = true;
                break;
            }
        }
        if (!z) {
            ae.a("attempt to start wrong midpoint, use one of InstreamAd.getMidPoints()");
            return;
        }
        cr<AudioData> crVarW = this.bo.w("midroll");
        this.bd = crVarW;
        if (crVarW != null) {
            this.bp.setConnectionTimeout(crVarW.bY());
            this.bj = this.bd.bZ();
            this.bi = -1;
            this.bh = f;
            a(this.bd, f);
        }
    }

    public void stop() {
        if (this.bd != null) {
            this.bp.stop();
            a(this.bd);
        }
    }
}
