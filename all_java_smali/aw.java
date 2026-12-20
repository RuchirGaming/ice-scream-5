package com.my.target;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.my.target.ads.Reward;
import com.my.target.common.MyTargetActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class aw extends av {
    private iq ab;
    private WeakReference<er> bA;
    private final cc by;
    private final ArrayList<cx> bz;
    private final cq section;

    public static class a implements er.a {
        private final aw bB;
        private final ap.a bt;
        private final cc by;

        a(aw awVar, cc ccVar, ap.a aVar) {
            this.bB = awVar;
            this.by = ccVar;
            this.bt = aVar;
        }

        @Override // com.my.target.er.a
        public void a(by byVar, float f, float f2, Context context) {
            this.bB.a(f, f2, context);
        }

        @Override // com.my.target.ej.a
        public void a(by byVar, View view) {
            ae.a("Ad shown, banner Id = " + this.by.getId());
            this.bB.a(byVar, view);
        }

        @Override // com.my.target.er.a
        public void a(by byVar, String str, Context context) {
            this.bB.a(byVar, str, context);
        }

        @Override // com.my.target.ej.a
        public void b(by byVar, String str, Context context) {
            hx hxVarED = hx.eD();
            if (TextUtils.isEmpty(str)) {
                hxVarED.a(this.by, context);
            } else {
                hxVarED.c(this.by, str, context);
            }
            this.bt.onClick();
        }

        @Override // com.my.target.er.a
        public void onNoAd(String str) {
            this.bB.dismiss();
        }

        @Override // com.my.target.ej.a
        public void p() {
            this.bB.dismiss();
        }

        @Override // com.my.target.er.a
        public void p(Context context) {
            this.bB.p(context);
        }
    }

    private aw(cc ccVar, cq cqVar, ap.a aVar) {
        super(aVar);
        this.by = ccVar;
        this.section = cqVar;
        ArrayList<cx> arrayList = new ArrayList<>();
        this.bz = arrayList;
        arrayList.addAll(ccVar.getStatHolder().cA());
    }

    static aw a(cc ccVar, cq cqVar, ap.a aVar) {
        return new aw(ccVar, cqVar, aVar);
    }

    private void b(ViewGroup viewGroup) {
        er erVarZ = "mraid".equals(this.by.getType()) ? ei.z(viewGroup.getContext()) : ee.x(viewGroup.getContext());
        this.bA = new WeakReference<>(erVarZ);
        erVarZ.a(new a(this, this.by, this.bt));
        erVarZ.a(this.section, this.by);
        viewGroup.addView(erVarZ.cZ(), new FrameLayout.LayoutParams(-1, -1));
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
        this.ab = iq.a(this.by.getViewability(), this.by.getStatHolder());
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
        return this.by.isAllowBackButton();
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        super.onActivityCreate(myTargetActivity, intent, frameLayout);
        b(frameLayout);
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        er erVar;
        super.onActivityDestroy();
        WeakReference<er> weakReference = this.bA;
        if (weakReference != null && (erVar = weakReference.get()) != null) {
            erVar.destroy();
        }
        this.bA = null;
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.fk();
            this.ab = null;
        }
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
        er erVar;
        super.onActivityPause();
        WeakReference<er> weakReference = this.bA;
        if (weakReference != null && (erVar = weakReference.get()) != null) {
            erVar.pause();
        }
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.fk();
        }
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
        er erVar;
        super.onActivityResume();
        WeakReference<er> weakReference = this.bA;
        if (weakReference == null || (erVar = weakReference.get()) == null) {
            return;
        }
        erVar.resume();
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.m(erVar.cZ());
        }
    }

    void p(Context context) {
        if (this.bv) {
            return;
        }
        this.bv = true;
        this.bt.onVideoCompleted();
        im.a(this.by.getStatHolder().K("reward"), context);
        ap.b bVarAm = am();
        if (bVarAm != null) {
            bVarAm.onReward(Reward.getDefault());
        }
    }
}
