package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4L, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C4L extends TI<QZ> implements C8H {
    public static String[] A02 = {"iVby5wy6H7l4dzY0Hld0xs9tuHtnGk", "Nr0U5YnFPaRVMsCPPiWFbDdqiRS3TX59", "NmHEOi9mcJk9OQjZmIqLk3AYwOx5ICK3", "j6OxXppfxNxejmkkIb10P2S2ED13bfax", "YxA", "okdCTGqDBxOQkU", "XAA3rxsPdfTGxXL8JCFSxOB2RupP9g", "Mu"};
    public XT A00;
    public boolean A01;

    public C4L(QZ qz, XT xt) {
        super(qz);
        this.A00 = xt;
        this.A01 = false;
    }

    private void A00(int i) {
        if (!this.A01) {
            this.A00.A0D().A37(i);
        }
        String[] strArr = A02;
        if (strArr[0].length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        A02[1] = "k6Oe58jhR2JQ133LIP7LsY5lW6eco9l5";
        this.A01 = true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        boolean z;
        QZ qzA07 = A07();
        int iIntValue = 0;
        if (qzA07 == null) {
            A00(0);
            return;
        }
        View view = qzA07.A0C;
        QY qy = (QY) qzA07.A0E.get();
        int i = 1;
        boolean z2 = view == null;
        if (!z2 && qy != null) {
            C0852Qa c0852QaA0E = QZ.A0E(view, qzA07.A0A, this.A00);
            boolean viewIsNull = c0852QaA0E.A04();
            if (viewIsNull) {
                QZ.A05(qzA07);
            } else {
                qzA07.A00 = 0;
            }
            boolean z3 = qzA07.A00 > qzA07.A09;
            if (qzA07.A05 == null) {
                z = false;
            } else {
                boolean viewIsNull2 = qzA07.A05.A04();
                if (viewIsNull2) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z3) {
                qzA07.A05 = c0852QaA0E;
            } else {
                boolean viewIsNull3 = c0852QaA0E.A04();
                if (!viewIsNull3) {
                    qzA07.A05 = c0852QaA0E;
                }
            }
            String strValueOf = String.valueOf(c0852QaA0E.A01());
            synchronized (qzA07) {
                boolean viewIsNull4 = qzA07.A06.containsKey(strValueOf);
                if (viewIsNull4) {
                    iIntValue = ((Integer) qzA07.A06.get(strValueOf)).intValue();
                }
                qzA07.A06.put(strValueOf, Integer.valueOf(iIntValue + 1));
            }
            if (z3 && !z) {
                this.A01 = true;
                qzA07.A03 = System.currentTimeMillis();
                boolean viewIsNull5 = qzA07.A07;
                if (viewIsNull5) {
                    this.A00.A0D().A38();
                }
                qy.A03();
                boolean viewIsNull6 = BuildConfigApi.isDebug();
                if (viewIsNull6) {
                    boolean viewIsNull7 = AdInternalSettings.isVisibleAnimation();
                    if (viewIsNull7) {
                        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                        alphaAnimation.setDuration(500L);
                        view.startAnimation(alphaAnimation);
                    }
                }
                boolean viewIsNull8 = qzA07.A0F;
                if (!viewIsNull8) {
                    return;
                }
            } else if (!z3 && z) {
                this.A01 = true;
                boolean viewIsNull9 = qzA07.A07;
                if (viewIsNull9) {
                    C0R c0rA0D = this.A00.A0D();
                    C0Q c0qA02 = c0852QaA0E.A02();
                    String resultCode = A02[1];
                    if (resultCode.charAt(31) == 'Y') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A02;
                    strArr[0] = "aqGg3VLISO1RonzxWpaMuFcsA6T1VU";
                    strArr[6] = "xPzVxhTd5JHIqZhWukTWbX9dZKpXQ5";
                    c0rA0D.A2f(c0qA02);
                }
                qy.A00();
            } else {
                qy.A02();
                boolean viewIsNull10 = this.A01;
                if (!viewIsNull10) {
                    boolean viewIsNull11 = qzA07.A07;
                    if (viewIsNull11) {
                        this.A00.A0D().A36(c0852QaA0E.A02());
                    }
                }
                this.A01 = true;
            }
            boolean viewIsNull12 = qzA07.A08;
            if (!viewIsNull12 && qzA07.A04 != null) {
                qzA07.A0B.postDelayed(qzA07.A04, qzA07.A02);
                return;
            }
            return;
        }
        boolean viewIsNull13 = qzA07.A07;
        if (viewIsNull13) {
            if (!z2) {
                i = 2;
            }
            A00(i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C8H
    public final XT A5Y() {
        return this.A00;
    }
}
