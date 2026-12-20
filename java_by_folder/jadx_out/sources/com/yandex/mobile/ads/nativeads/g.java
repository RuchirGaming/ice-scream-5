package com.yandex.mobile.ads.nativeads;

import android.view.View;
import com.yandex.mobile.ads.impl.ajh;
import com.yandex.mobile.ads.impl.ajj;
import com.yandex.mobile.ads.impl.akx;
import com.yandex.mobile.ads.impl.alb;
import com.yandex.mobile.ads.impl.alg;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class g {
    static final g a = new g() { // from class: com.yandex.mobile.ads.nativeads.g.1
        @Override // com.yandex.mobile.ads.nativeads.g
        public final View.OnClickListener a(akx akxVar, alb albVar, a aVar, am amVar, com.yandex.mobile.ads.impl.be beVar) {
            return new ajh(akxVar, aVar, amVar, albVar, beVar);
        }
    };
    static final g b = new g() { // from class: com.yandex.mobile.ads.nativeads.g.2
        @Override // com.yandex.mobile.ads.nativeads.g
        public final View.OnClickListener a(akx akxVar, alb albVar, a aVar, am amVar, com.yandex.mobile.ads.impl.be beVar) {
            if ("call_to_action".equals(akxVar.a())) {
                return new ajh(akxVar, aVar, amVar, albVar, beVar);
            }
            return new ajj(amVar.d().d());
        }
    };

    public abstract View.OnClickListener a(akx akxVar, alb albVar, a aVar, am amVar, com.yandex.mobile.ads.impl.be beVar);

    static g a() {
        return a;
    }

    static g a(alg algVar) {
        if (algVar != null && "button_click_only".equals(algVar.a())) {
            return b;
        }
        return a;
    }
}
