package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Qd {
    Qd() {
    }

    Y a(Handler handler, Pd pd) {
        return new Y(handler, pd);
    }

    Ee a(Context context, Y y) {
        return new Ee(context, y);
    }

    Rc a(Ee ee, Context context, Gy gy) {
        return new Rc(ee, context, gy);
    }

    Xt a(Context context, Rc rc, Ij ij, Handler handler) {
        return new Xt(context, rc, ij, handler);
    }

    Bc a(Rc rc, Ij ij, Hy hy) {
        return new Bc(rc, ij, hy);
    }

    Jc a(Context context, Ee ee, Rc rc, Handler handler, Xt xt) {
        return new Jc(context, ee, rc, handler, xt);
    }
}
