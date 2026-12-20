package com.my.target;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hv extends FrameLayout implements hd.a, ht.a, hu {
    private final hd oW;
    private final LinearLayoutManager oX;
    private final hc oY;
    private hu.a oZ;

    public hv(Context context) {
        super(context);
        this.oW = new hd(context);
        ht htVar = new ht(context);
        htVar.a(this);
        this.oW.setLayoutManager(htVar);
        this.oX = htVar;
        hc hcVar = new hc(17);
        this.oY = hcVar;
        hcVar.attachToRecyclerView(this.oW);
        this.oW.setHasFixedSize(true);
        this.oW.setMoveStopListener(this);
        addView(this.oW, new FrameLayout.LayoutParams(-1, -1));
    }

    private void eC() {
        int[] iArr;
        if (this.oZ != null) {
            int iFindFirstVisibleItemPosition = this.oX.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = this.oX.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0) {
                return;
            }
            if (h(this.oX.findViewByPosition(iFindFirstVisibleItemPosition))) {
                iFindFirstVisibleItemPosition++;
            }
            if (h(this.oX.findViewByPosition(iFindLastVisibleItemPosition))) {
                iFindLastVisibleItemPosition--;
            }
            if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                iArr = new int[]{iFindFirstVisibleItemPosition};
            } else {
                int i = (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 1;
                int[] iArr2 = new int[i];
                for (int i2 = 0; i2 < i; i2++) {
                    iArr2[i2] = iFindFirstVisibleItemPosition;
                    iFindFirstVisibleItemPosition++;
                }
                iArr = iArr2;
            }
            this.oZ.a(iArr);
        }
    }

    private boolean h(View view) {
        return iq.l(view) < 50.0d;
    }

    @Override // com.my.target.hu
    public boolean H(int i) {
        return i >= this.oX.findFirstCompletelyVisibleItemPosition() && i <= this.oX.findLastCompletelyVisibleItemPosition();
    }

    @Override // com.my.target.hu
    public void I(int i) {
        this.oY.smoothScrollToPosition(i);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    @Override // com.my.target.ht.a
    public void eB() {
        hc hcVar;
        int i;
        int iFindFirstCompletelyVisibleItemPosition = this.oX.findFirstCompletelyVisibleItemPosition();
        View viewFindViewByPosition = iFindFirstCompletelyVisibleItemPosition >= 0 ? this.oX.findViewByPosition(iFindFirstCompletelyVisibleItemPosition) : null;
        if (this.oW.getChildCount() == 0 || viewFindViewByPosition == null) {
            hcVar = this.oY;
            i = GravityCompat.START;
        } else {
            double width = getWidth();
            double width2 = viewFindViewByPosition.getWidth();
            Double.isNaN(width2);
            if (width > width2 * 1.7d) {
                hcVar = this.oY;
                i = GravityCompat.START;
            } else {
                hcVar = this.oY;
                i = 17;
            }
        }
        hcVar.setGravity(i);
        eC();
    }

    @Override // com.my.target.hd.a
    public void ep() {
        eC();
    }

    public void setAdapter(hp hpVar) {
        this.oW.setAdapter(hpVar);
    }

    @Override // com.my.target.hu
    public void setListener(hu.a aVar) {
        this.oZ = aVar;
    }
}
