package com.my.target;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.my.target.ads.Reward;
import com.my.target.common.MyTargetActivity;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ay extends av {
    private iq ab;
    private ce bF;
    private WeakReference<ej> bG;
    private final ArrayList<cx> bz;
    private final cq section;
    private final boolean useExoPlayer;

    public static class a implements en.b, eo.b, er.a {
        private final ay bH;

        a(ay ayVar) {
            this.bH = ayVar;
        }

        @Override // com.my.target.en.b, com.my.target.eo.b
        public void U() {
            this.bH.U();
        }

        @Override // com.my.target.er.a
        public void a(by byVar, float f, float f2, Context context) {
            this.bH.a(f, f2, context);
        }

        @Override // com.my.target.ej.a
        public void a(by byVar, View view) {
            this.bH.a(byVar, view);
        }

        @Override // com.my.target.er.a
        public void a(by byVar, String str, Context context) {
            this.bH.a(byVar, str, context);
        }

        @Override // com.my.target.ej.a
        public void b(by byVar, String str, Context context) {
            if (byVar != null) {
                this.bH.b(byVar, str, context);
            }
        }

        @Override // com.my.target.er.a
        public void onNoAd(String str) {
        }

        @Override // com.my.target.ej.a
        public void p() {
            this.bH.p();
        }

        @Override // com.my.target.er.a
        public void p(Context context) {
        }

        @Override // com.my.target.en.b, com.my.target.eo.b
        public void r(Context context) {
            this.bH.r(context);
        }
    }

    private ay(ce ceVar, cq cqVar, boolean z, ap.a aVar) {
        super(aVar);
        this.bF = ceVar;
        this.section = cqVar;
        this.useExoPlayer = z;
        ArrayList<cx> arrayList = new ArrayList<>();
        this.bz = arrayList;
        arrayList.addAll(ceVar.getStatHolder().cA());
    }

    public static ay a(ce ceVar, cq cqVar, boolean z, ap.a aVar) {
        return new ay(ceVar, cqVar, z, aVar);
    }

    private void a(ca caVar, ViewGroup viewGroup) {
        ej ejVarAn = an();
        if (ejVarAn != null) {
            ejVarAn.destroy();
        }
        if (caVar instanceof cc) {
            viewGroup.removeAllViews();
            b(caVar, viewGroup);
        } else if (caVar instanceof cd) {
            viewGroup.removeAllViews();
            a((cd) caVar, viewGroup);
        } else if (caVar instanceof ce) {
            viewGroup.removeAllViews();
            a((ce) caVar, viewGroup);
        }
    }

    private void a(cd cdVar, ViewGroup viewGroup) {
        ef efVarY = ef.y(viewGroup.getContext());
        this.bG = new WeakReference<>(efVarY);
        efVarY.a(new a(this));
        efVarY.a(cdVar);
        viewGroup.addView(efVarY.cZ(), new FrameLayout.LayoutParams(-1, -1));
    }

    private void a(ce ceVar, ViewGroup viewGroup) {
        ej ejVarA;
        if (ceVar.getStyle() != 2) {
            ejVarA = en.a(ceVar, this.useExoPlayer, new a(this), viewGroup.getContext());
        } else {
            he heVarA = he.a(ceVar.getPromoStyleSettings(), viewGroup.getContext());
            heVarA.L(this.useExoPlayer);
            eo eoVarA = eo.a(heVarA, ceVar, new a(this));
            eoVarA.start();
            ejVarA = eoVarA;
        }
        this.bG = new WeakReference<>(ejVarA);
        viewGroup.addView(ejVarA.cZ(), new FrameLayout.LayoutParams(-1, -1));
        this.bF = ceVar;
    }

    private void b(ca caVar, ViewGroup viewGroup) {
        er erVarZ = "mraid".equals(caVar.getType()) ? ei.z(viewGroup.getContext()) : ee.x(viewGroup.getContext());
        this.bG = new WeakReference<>(erVarZ);
        erVarZ.a(new a(this));
        erVarZ.a(this.section, (cc) caVar);
        viewGroup.addView(erVarZ.cZ(), new FrameLayout.LayoutParams(-1, -1));
    }

    void U() {
        ej ejVarAn = an();
        if (ejVarAn instanceof en) {
            ((en) ejVarAn).dy();
        }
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

    void a(by byVar, View view) {
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.fk();
        }
        this.ab = iq.a(byVar.getViewability(), byVar.getStatHolder());
        if (this.bu) {
            this.ab.m(view);
        }
        ae.a("Ad shown, banner Id = " + byVar.getId());
        im.a(byVar.getStatHolder().K("playbackStarted"), view.getContext());
    }

    void a(by byVar, String str, Context context) {
        im.a(byVar.getStatHolder().K(str), context);
    }

    @Override // com.my.target.av
    protected boolean al() {
        return this.bF.isAllowBackButton();
    }

    ej an() {
        WeakReference<ej> weakReference = this.bG;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    void b(by byVar, String str, Context context) {
        if (an() == null) {
            return;
        }
        hx hxVarED = hx.eD();
        if (TextUtils.isEmpty(str)) {
            hxVarED.a(byVar, context);
        } else {
            hxVarED.c(byVar, str, context);
        }
        boolean z = byVar instanceof cb;
        if (z) {
            im.a(this.bF.getStatHolder().K(TJAdUnitConstants.String.CLICK), context);
        }
        this.bt.onClick();
        if ((z || (byVar instanceof ce)) && this.bF.isCloseOnClick()) {
            dismiss();
        }
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        super.onActivityCreate(myTargetActivity, intent, frameLayout);
        a(this.bF, (ViewGroup) frameLayout);
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        super.onActivityDestroy();
        WeakReference<ej> weakReference = this.bG;
        if (weakReference != null) {
            ej ejVar = weakReference.get();
            if (ejVar != null) {
                View viewCZ = ejVar.cZ();
                ViewParent parent = viewCZ.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(viewCZ);
                }
                ejVar.destroy();
            }
            this.bG.clear();
            this.bG = null;
        }
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.fk();
            this.ab = null;
        }
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
        super.onActivityPause();
        ej ejVarAn = an();
        if (ejVarAn != null) {
            ejVarAn.pause();
        }
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.fk();
        }
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
        super.onActivityResume();
        ej ejVarAn = an();
        if (ejVarAn != null) {
            ejVarAn.resume();
            iq iqVar = this.ab;
            if (iqVar != null) {
                iqVar.m(ejVarAn.cZ());
            }
        }
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityStop() {
        super.onActivityStop();
        ej ejVarAn = an();
        if (ejVarAn != null) {
            ejVarAn.stop();
        }
    }

    void p() {
        dismiss();
    }

    void r(Context context) {
        this.bt.onVideoCompleted();
        if (!this.bv) {
            this.bv = true;
            im.a(this.bF.getStatHolder().K("reward"), context);
            ap.b bVarAm = am();
            if (bVarAm != null) {
                bVarAm.onReward(Reward.getDefault());
            }
        }
        ca endCard = this.bF.getEndCard();
        ej ejVarAn = an();
        ViewParent parent = ejVarAn != null ? ejVarAn.cZ().getParent() : null;
        if (endCard == null || !(parent instanceof ViewGroup)) {
            return;
        }
        a(endCard, (ViewGroup) parent);
    }
}
