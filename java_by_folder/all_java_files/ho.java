package com.my.target;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ho {
    private final SparseIntArray oN = new SparseIntArray();
    public static final int nD = ez();
    public static final int nE = ez();
    public static final int nF = ez();
    public static final int nG = ez();
    public static final int nH = ez();
    public static final int nI = ez();
    public static final int nJ = ez();
    public static final int nK = ez();
    public static final int nL = ez();
    public static final int nM = ez();
    public static final int nN = ez();
    public static final int nO = ez();
    public static final int nP = ez();
    public static final int nQ = ez();
    public static final int nR = ez();
    public static final int nS = ez();
    public static final int nT = ez();
    public static final int nU = ez();
    public static final int nV = ez();
    public static final int nW = ez();
    public static final int nX = ez();
    public static final int nY = ez();
    public static final int nZ = ez();
    public static final int oa = ez();
    public static final int ob = ez();
    public static final int oc = ez();
    public static final int od = ez();
    public static final int oe = ez();
    public static final int of = ez();
    public static final int og = ez();
    public static final int oh = ez();
    public static final int oi = ez();
    public static final int oj = ez();
    public static final int ok = ez();
    public static final int ol = ez();
    public static final int om = ez();
    public static final int on = ez();
    public static final int oo = ez();
    public static final int op = ez();
    public static final int oq = ez();
    public static final int or = ez();
    public static final int os = ez();
    public static final int ot = ez();
    public static final int ou = ez();
    public static final int ov = ez();
    public static final int ow = ez();
    public static final int ox = ez();
    public static final int oy = ez();
    public static final int oz = ez();
    public static final int oA = ez();
    public static final int oB = ez();
    public static final int oC = ez();
    public static final int oD = ez();
    public static final int oE = ez();
    public static final int oF = ez();
    public static final int oG = ez();
    public static final int oH = ez();
    public static final int oI = ez();
    public static final int oJ = ez();
    public static final int oK = ez();
    public static final int oL = ez();
    private static int oM = 0;

    private ho(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        io ioVarAe = io.ae(context);
        if (windowManager == null) {
            c(ioVarAe);
            return;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealMetrics(displayMetrics);
        } else {
            defaultDisplay.getMetrics(displayMetrics);
        }
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        float fMin = Math.min(i / f, i2 / f);
        if (fMin >= 720.0f) {
            b(ioVarAe);
        } else if (fMin >= 600.0f) {
            a(ioVarAe);
        } else {
            c(ioVarAe);
        }
    }

    public static ho V(Context context) {
        return new ho(context);
    }

    private void a(io ioVar) {
        this.oN.put(nD, ioVar.L(200));
        this.oN.put(nE, ioVar.L(1));
        this.oN.put(nF, ioVar.L(4));
        this.oN.put(nG, 1);
        this.oN.put(nH, 24);
        this.oN.put(nI, ioVar.L(32));
        this.oN.put(nJ, ioVar.L(6));
        this.oN.put(nK, ioVar.L(2));
        this.oN.put(nL, ioVar.L(72));
        this.oN.put(nM, ioVar.L(64));
        this.oN.put(nN, ioVar.L(6));
        this.oN.put(nO, ioVar.L(64));
        this.oN.put(nP, ioVar.L(36));
        this.oN.put(nQ, ioVar.L(8));
        this.oN.put(nR, ioVar.L(64));
        this.oN.put(nS, ioVar.L(64));
        this.oN.put(nT, ioVar.L(40));
        this.oN.put(nU, ioVar.L(56));
        this.oN.put(nV, 36);
        this.oN.put(nW, 3);
        this.oN.put(nX, 32);
        this.oN.put(nY, 4);
        this.oN.put(nZ, 10);
        this.oN.put(oa, 1);
        this.oN.put(ob, 48);
        this.oN.put(oc, 1);
        this.oN.put(od, ioVar.L(6));
        this.oN.put(oe, ioVar.L(2));
        this.oN.put(of, 2);
        this.oN.put(og, ioVar.L(3));
        this.oN.put(oi, 10);
        this.oN.put(oh, 1);
        this.oN.put(oj, ioVar.L(10));
        this.oN.put(ok, 2);
        this.oN.put(ol, 2);
        this.oN.put(or, ioVar.L(48));
        this.oN.put(om, ioVar.L(72));
        this.oN.put(on, ioVar.L(96));
        this.oN.put(oo, ioVar.L(16));
        this.oN.put(op, ioVar.L(8));
        this.oN.put(oq, ioVar.L(100));
        this.oN.put(os, 1);
        this.oN.put(oC, 2);
        this.oN.put(oD, 1);
        this.oN.put(ov, 24);
        this.oN.put(ow, 4);
        this.oN.put(ox, 8);
        this.oN.put(oy, 24);
        this.oN.put(oz, ioVar.L(256));
        this.oN.put(oA, 28);
        this.oN.put(oB, 36);
        this.oN.put(ot, 24);
        this.oN.put(ou, 26);
        this.oN.put(oH, 28);
        this.oN.put(oI, 22);
        this.oN.put(oJ, 22);
        this.oN.put(oE, ioVar.L(16));
        this.oN.put(oF, ioVar.L(48));
        this.oN.put(oG, ioVar.L(8));
        this.oN.put(oK, ioVar.L(200));
        this.oN.put(oL, ioVar.L(10));
    }

    private void b(io ioVar) {
        this.oN.put(nD, ioVar.L(200));
        this.oN.put(nE, ioVar.L(1));
        this.oN.put(nF, ioVar.L(4));
        this.oN.put(nG, 1);
        this.oN.put(nH, 24);
        this.oN.put(nI, ioVar.L(32));
        this.oN.put(nJ, ioVar.L(6));
        this.oN.put(nK, ioVar.L(2));
        this.oN.put(nL, ioVar.L(72));
        this.oN.put(nM, ioVar.L(64));
        this.oN.put(nN, ioVar.L(12));
        this.oN.put(nO, ioVar.L(88));
        this.oN.put(nP, ioVar.L(48));
        this.oN.put(nQ, ioVar.L(8));
        this.oN.put(nR, ioVar.L(64));
        this.oN.put(nS, ioVar.L(64));
        this.oN.put(nT, ioVar.L(40));
        this.oN.put(nU, ioVar.L(56));
        this.oN.put(nV, 40);
        this.oN.put(nW, 3);
        this.oN.put(nX, 32);
        this.oN.put(nY, 4);
        this.oN.put(nZ, 10);
        this.oN.put(oa, 1);
        this.oN.put(ob, 48);
        this.oN.put(oc, 1);
        this.oN.put(od, ioVar.L(6));
        this.oN.put(oe, ioVar.L(2));
        this.oN.put(of, 2);
        this.oN.put(og, ioVar.L(3));
        this.oN.put(oi, 16);
        this.oN.put(oh, 1);
        this.oN.put(oj, ioVar.L(10));
        this.oN.put(ok, 2);
        this.oN.put(ol, 2);
        this.oN.put(or, ioVar.L(64));
        this.oN.put(om, ioVar.L(84));
        this.oN.put(on, ioVar.L(128));
        this.oN.put(oo, ioVar.L(16));
        this.oN.put(op, ioVar.L(8));
        this.oN.put(oq, ioVar.L(100));
        this.oN.put(os, 1);
        this.oN.put(oC, 4);
        this.oN.put(oD, 1);
        this.oN.put(ot, 36);
        this.oN.put(ov, 24);
        this.oN.put(ow, 4);
        this.oN.put(ox, 8);
        this.oN.put(oy, 24);
        this.oN.put(oz, ioVar.L(256));
        this.oN.put(oA, 28);
        this.oN.put(oB, 48);
        this.oN.put(ou, 32);
        this.oN.put(oH, 28);
        this.oN.put(oI, 24);
        this.oN.put(oJ, 30);
        this.oN.put(oE, ioVar.L(16));
        this.oN.put(oF, ioVar.L(48));
        this.oN.put(oG, ioVar.L(8));
        this.oN.put(oK, ioVar.L(300));
        this.oN.put(oL, ioVar.L(10));
    }

    private void c(io ioVar) {
        this.oN.put(nD, ioVar.L(200));
        this.oN.put(nE, ioVar.L(1));
        this.oN.put(nF, ioVar.L(4));
        this.oN.put(nG, 1);
        this.oN.put(nH, 18);
        this.oN.put(nI, ioVar.L(16));
        this.oN.put(nJ, ioVar.L(6));
        this.oN.put(nK, ioVar.L(2));
        this.oN.put(nL, ioVar.L(64));
        this.oN.put(nM, ioVar.L(48));
        this.oN.put(nN, ioVar.L(6));
        this.oN.put(nO, ioVar.L(44));
        this.oN.put(nP, ioVar.L(24));
        this.oN.put(nQ, ioVar.L(8));
        this.oN.put(nR, ioVar.L(40));
        this.oN.put(nS, ioVar.L(16));
        this.oN.put(nT, ioVar.L(20));
        this.oN.put(nU, ioVar.L(28));
        this.oN.put(nV, 22);
        this.oN.put(nW, 2);
        this.oN.put(nX, 16);
        this.oN.put(nY, 3);
        this.oN.put(nZ, 10);
        this.oN.put(oa, 1);
        this.oN.put(ob, 24);
        this.oN.put(oc, 1);
        this.oN.put(od, ioVar.L(6));
        this.oN.put(oe, ioVar.L(2));
        this.oN.put(of, 1);
        this.oN.put(og, ioVar.L(3));
        this.oN.put(oi, 12);
        this.oN.put(oh, 1);
        this.oN.put(oj, ioVar.L(10));
        this.oN.put(ok, 2);
        this.oN.put(ol, 2);
        this.oN.put(om, ioVar.L(42));
        this.oN.put(on, ioVar.L(64));
        this.oN.put(oo, ioVar.L(12));
        this.oN.put(op, ioVar.L(2));
        this.oN.put(oq, ioVar.L(100));
        this.oN.put(or, ioVar.L(34));
        this.oN.put(os, 2);
        this.oN.put(oC, 3);
        this.oN.put(oD, 1);
        this.oN.put(ot, 18);
        this.oN.put(ov, 12);
        this.oN.put(ow, 2);
        this.oN.put(ox, 8);
        this.oN.put(oy, 12);
        this.oN.put(oz, ioVar.L(128));
        this.oN.put(oA, 14);
        this.oN.put(oB, 26);
        this.oN.put(ou, 18);
        this.oN.put(oH, 20);
        this.oN.put(oI, 16);
        this.oN.put(oJ, 20);
        this.oN.put(oE, ioVar.L(4));
        this.oN.put(oF, ioVar.L(8));
        this.oN.put(oG, ioVar.L(2));
        this.oN.put(oK, ioVar.L(100));
        this.oN.put(oL, ioVar.L(10));
    }

    private static int ez() {
        int i = oM;
        oM = i + 1;
        return i;
    }

    public int G(int i) {
        return this.oN.get(i);
    }
}
