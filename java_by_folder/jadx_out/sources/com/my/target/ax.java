package com.my.target;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.my.target.common.MyTargetActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ax extends av {
    private iq ab;
    private final cd bC;
    private WeakReference<ef> bD;

    static class a implements ej.a {
        private final ax bE;

        a(ax axVar) {
            this.bE = axVar;
        }

        @Override // com.my.target.ej.a
        public void a(by byVar, View view) {
            ae.a("Ad shown, banner Id = " + byVar.getId());
            this.bE.a(byVar, view);
        }

        @Override // com.my.target.ej.a
        public void b(by byVar, String str, Context context) {
            this.bE.q(context);
        }

        @Override // com.my.target.ej.a
        public void p() {
            this.bE.p();
        }
    }

    private ax(cd cdVar, ap.a aVar) {
        super(aVar);
        this.bC = cdVar;
    }

    static ax a(cd cdVar, ap.a aVar) {
        return new ax(cdVar, aVar);
    }

    private void b(ViewGroup viewGroup) {
        ef efVarY = ef.y(viewGroup.getContext());
        this.bD = new WeakReference<>(efVarY);
        efVarY.a(new a(this));
        efVarY.a(this.bC);
        viewGroup.addView(efVarY.cZ(), new FrameLayout.LayoutParams(-1, -1));
    }

    void a(by byVar, View view) {
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.fk();
        }
        this.ab = iq.a(this.bC.getViewability(), this.bC.getStatHolder());
        if (this.bu) {
            this.ab.m(view);
        }
        ae.a("Ad shown, banner Id = " + byVar.getId());
        im.a(byVar.getStatHolder().K("playbackStarted"), view.getContext());
    }

    @Override // com.my.target.av
    protected boolean al() {
        return this.bC.isAllowBackButton();
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        super.onActivityCreate(myTargetActivity, intent, frameLayout);
        b(frameLayout);
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        super.onActivityDestroy();
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.fk();
            this.ab = null;
        }
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
        super.onActivityPause();
        iq iqVar = this.ab;
        if (iqVar != null) {
            iqVar.fk();
        }
    }

    @Override // com.my.target.av, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
        ef efVar;
        iq iqVar;
        super.onActivityResume();
        WeakReference<ef> weakReference = this.bD;
        if (weakReference == null || (efVar = weakReference.get()) == null || (iqVar = this.ab) == null) {
            return;
        }
        iqVar.m(efVar.cZ());
    }

    void p() {
        dismiss();
    }

    void q(Context context) {
        hx.eD().a(this.bC, context);
        this.bt.onClick();
        dismiss();
    }
}
