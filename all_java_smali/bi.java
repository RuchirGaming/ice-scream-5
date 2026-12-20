package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.my.target.ads.MyTargetView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bi implements as {
    private final iq ab;
    private final ArrayList<cx> bz;
    private as.a ce;
    private final Context context;
    private final ck ct;
    private final et.a cu = new b();
    private et cv;
    private boolean cw;
    private final ag cx;
    private final MyTargetView myTargetView;

    class a implements ag.b {
        a() {
        }

        @Override // com.my.target.ag.b
        public void i(Context context) {
            bi.this.aB();
        }
    }

    class b implements et.a {
        b() {
        }

        @Override // com.my.target.et.a
        public void a(by byVar) {
            bi.this.ab.fk();
            bi.this.ab.a(new iq.b() { // from class: com.my.target.bi.b.1
                @Override // com.my.target.iq.b
                public void aa() {
                    ae.a("Ad shown, banner Id = " + bi.this.ct.getId());
                    if (bi.this.ce != null) {
                        bi.this.ce.aa();
                    }
                }
            });
            if (bi.this.cw) {
                bi.this.ab.m(bi.this.myTargetView);
            }
            im.a(byVar.getStatHolder().K("playbackStarted"), bi.this.myTargetView.getContext());
        }

        @Override // com.my.target.et.a
        public void a(by byVar, String str) {
            if (bi.this.ce != null) {
                bi.this.ce.onClick();
            }
            hx hxVarED = hx.eD();
            if (TextUtils.isEmpty(str)) {
                hxVarED.a(byVar, bi.this.myTargetView.getContext());
            } else {
                hxVarED.c(byVar, str, bi.this.myTargetView.getContext());
            }
        }
    }

    static class c implements es.c {
        private final bi cA;

        public c(bi biVar) {
            this.cA = biVar;
        }

        @Override // com.my.target.es.c
        public void a(float f, float f2, ck ckVar, Context context) {
            this.cA.a(f, f2, context);
        }

        @Override // com.my.target.es.c
        public void a(String str, ck ckVar, Context context) {
            this.cA.a(str, ckVar, context);
        }

        @Override // com.my.target.es.c
        public void ah() {
            this.cA.ah();
        }

        @Override // com.my.target.es.c
        public void ai() {
            this.cA.ai();
        }

        @Override // com.my.target.es.c
        public void onLoad() {
            this.cA.onLoad();
        }

        @Override // com.my.target.es.c
        public void onNoAd(String str) {
            this.cA.onNoAd(str);
        }
    }

    private bi(MyTargetView myTargetView, ck ckVar) {
        this.myTargetView = myTargetView;
        this.ct = ckVar;
        this.context = myTargetView.getContext();
        ArrayList<cx> arrayList = new ArrayList<>();
        this.bz = arrayList;
        arrayList.addAll(ckVar.getStatHolder().cA());
        this.ab = iq.a(ckVar.getViewability(), ckVar.getStatHolder());
        this.cx = ag.a(ckVar.getAdChoices());
    }

    public static bi a(MyTargetView myTargetView, ck ckVar) {
        return new bi(myTargetView, ckVar);
    }

    private void a(fv fvVar) {
        if (this.cv != null) {
            MyTargetView.AdSize size = this.myTargetView.getSize();
            this.cv.dK().f(size.getWidthPixels(), size.getHeightPixels());
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        fvVar.setLayoutParams(layoutParams);
        this.myTargetView.removeAllViews();
        this.myTargetView.addView(fvVar);
        if (this.ct.getAdChoices() == null) {
            return;
        }
        this.cx.a(fvVar.getAdChoicesView(), new a());
    }

    private void aC() {
        es esVarE;
        et etVar = this.cv;
        if (etVar instanceof es) {
            esVarE = (es) etVar;
        } else {
            if (etVar != null) {
                etVar.a((et.a) null);
                this.cv.destroy();
            }
            esVarE = es.e(this.myTargetView);
            esVarE.a(this.cu);
            this.cv = esVarE;
            a(esVarE.dK());
        }
        esVarE.a(new c(this));
        esVarE.a(this.ct);
    }

    private void aD() {
        eu euVarA;
        et etVar = this.cv;
        if (etVar instanceof ev) {
            euVarA = (eu) etVar;
        } else {
            if (etVar != null) {
                etVar.a((et.a) null);
                this.cv.destroy();
            }
            euVarA = ev.A(this.context);
            euVarA.a(this.cu);
            this.cv = euVarA;
            a(euVarA.dK());
        }
        euVarA.a(new eu.a() { // from class: com.my.target.bi.1
            @Override // com.my.target.eu.a
            public void onLoad() {
                if (bi.this.ce != null) {
                    bi.this.ce.onLoad();
                }
            }

            @Override // com.my.target.eu.a
            public void onNoAd(String str) {
                if (bi.this.ce != null) {
                    bi.this.ce.onNoAd(str);
                }
            }
        });
        euVarA.a(this.ct);
    }

    void a(float f, float f2, Context context) {
        if (this.bz.isEmpty()) {
            return;
        }
        float f3 = f2 - f;
        ArrayList arrayList = new ArrayList();
        Iterator<cx> it = this.bz.iterator();
        while (it.hasNext()) {
            cx next = it.next();
            float fCu = next.cu();
            if (fCu < 0.0f && next.cv() >= 0.0f) {
                fCu = (f2 / 100.0f) * next.cv();
            }
            if (fCu >= 0.0f && fCu <= f3) {
                arrayList.add(next);
                it.remove();
            }
        }
        im.a(arrayList, context);
    }

    @Override // com.my.target.as
    public void a(MyTargetView.AdSize adSize) {
        et etVar = this.cv;
        if (etVar != null) {
            etVar.dK().f(adSize.getWidthPixels(), adSize.getHeightPixels());
        }
    }

    @Override // com.my.target.as
    public void a(as.a aVar) {
        this.ce = aVar;
    }

    void a(String str, ck ckVar, Context context) {
        im.a(ckVar.getStatHolder().K(str), context);
    }

    void aB() {
        im.a(this.ct.getStatHolder().K("closedByUser"), this.context);
        as.a aVar = this.ce;
        if (aVar == null) {
            return;
        }
        aVar.aj();
    }

    @Override // com.my.target.as
    public String ad() {
        return "myTarget";
    }

    @Override // com.my.target.as
    public float ae() {
        return 0.0f;
    }

    void ah() {
        as.a aVar = this.ce;
        if (aVar != null) {
            aVar.ah();
        }
    }

    void ai() {
        as.a aVar = this.ce;
        if (aVar != null) {
            aVar.ai();
        }
    }

    @Override // com.my.target.as
    public void destroy() {
        et etVar = this.cv;
        if (etVar != null) {
            etVar.destroy();
            this.cv = null;
        }
        this.ab.fk();
        this.cx.unregister();
    }

    void onLoad() {
        as.a aVar = this.ce;
        if (aVar != null) {
            aVar.onLoad();
        }
    }

    void onNoAd(String str) {
        as.a aVar = this.ce;
        if (aVar != null) {
            aVar.onNoAd(str);
        }
    }

    @Override // com.my.target.as
    public void pause() {
        et etVar = this.cv;
        if (etVar != null) {
            etVar.pause();
        }
        this.cw = false;
        this.ab.fk();
    }

    @Override // com.my.target.as
    public void prepare() {
        if ("mraid".equals(this.ct.getType())) {
            aC();
        } else {
            aD();
        }
    }

    @Override // com.my.target.as
    public void resume() {
        et etVar = this.cv;
        if (etVar != null) {
            etVar.resume();
        }
        this.cw = true;
        this.ab.m(this.myTargetView);
    }

    @Override // com.my.target.as
    public void start() {
        this.cw = true;
        et etVar = this.cv;
        if (etVar != null) {
            etVar.start();
        }
    }

    @Override // com.my.target.as
    public void stop() {
        et etVar = this.cv;
        if (etVar != null) {
            etVar.stop();
        }
    }
}
