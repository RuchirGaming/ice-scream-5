package com.my.target;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class hs extends RecyclerView.ViewHolder {
    private final hq oT;
    private ek oU;

    hs(hq hqVar) {
        super(hqVar.ev());
        this.oT = hqVar;
    }

    void a(ek ekVar, int i) {
        this.oU = ekVar;
        ekVar.a(this.oT, i);
    }

    void eA() {
        ek ekVar = this.oU;
        if (ekVar != null) {
            ekVar.a(this.oT);
        }
        this.oU = null;
    }
}
