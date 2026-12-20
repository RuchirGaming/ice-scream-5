package com.my.target;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ep implements eq, hu.a {
    private final hu gO;
    private final eq.a gP;
    private final boolean[] gQ;
    private final List<by> gR = new ArrayList();
    private final List<cb> gS;

    private ep(hu huVar, List<cb> list, eq.a aVar) {
        this.gO = huVar;
        this.gP = aVar;
        this.gS = new ArrayList(list);
        this.gQ = new boolean[list.size()];
        huVar.setListener(this);
    }

    public static eq a(hu huVar, List<cb> list, eq.a aVar) {
        return new ep(huVar, list, aVar);
    }

    @Override // com.my.target.ek.a
    public void a(by byVar, boolean z, int i) {
        if (!this.gO.H(i)) {
            this.gO.I(i);
        } else if (z) {
            this.gP.c(byVar);
        }
    }

    @Override // com.my.target.hu.a
    public void a(int[] iArr) {
        for (int i : iArr) {
            if (i >= 0) {
                boolean[] zArr = this.gQ;
                if (i < zArr.length && !zArr[i]) {
                    zArr[i] = true;
                    this.gP.d(this.gS.get(i));
                }
            }
        }
    }

    @Override // com.my.target.ek.a
    public void b(by byVar) {
        if (this.gR.contains(byVar)) {
            return;
        }
        this.gP.e(byVar);
        this.gR.add(byVar);
    }
}
