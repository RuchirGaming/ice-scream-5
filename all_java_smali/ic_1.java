package com.tapjoy.internal;

import android.graphics.PointF;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ic {
    public static final bd<ic> d = new bd<ic>() { // from class: com.tapjoy.internal.ic.1
        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ ic a(bi biVar) {
            return new ic(biVar);
        }
    };
    public z a;
    public PointF b;
    public ArrayList<ib> c = new ArrayList<>();

    public ic(bi biVar) {
        this.a = z.UNSPECIFIED;
        biVar.h();
        while (biVar.j()) {
            String strL = biVar.l();
            if (!TJAdUnitConstants.String.BUTTONS.equals(strL)) {
                if ("window_aspect_ratio".equals(strL)) {
                    if (biVar.a()) {
                        PointF pointF = new PointF();
                        biVar.h();
                        while (biVar.j()) {
                            String strL2 = biVar.l();
                            if ("width".equals(strL2)) {
                                pointF.x = (float) biVar.p();
                            } else if ("height".equals(strL2)) {
                                pointF.y = (float) biVar.p();
                            } else {
                                biVar.s();
                            }
                        }
                        biVar.i();
                        if (pointF.x != 0.0f && pointF.y != 0.0f) {
                            this.b = pointF;
                        }
                    } else {
                        biVar.s();
                    }
                } else if ("orientation".equals(strL)) {
                    String strM = biVar.m();
                    if ("landscape".equals(strM)) {
                        this.a = z.LANDSCAPE;
                    } else if ("portrait".equals(strM)) {
                        this.a = z.PORTRAIT;
                    }
                } else {
                    biVar.s();
                }
            } else {
                if (biVar.k() == bn.BEGIN_ARRAY) {
                    biVar.a(this.c, ib.n);
                } else {
                    biVar.s();
                }
            }
        }
        biVar.i();
    }
}
