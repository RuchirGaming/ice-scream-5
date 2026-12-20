package com.yandex.mobile.ads.impl;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class hj {

    public interface a {
        void a();

        void a(String str);
    }

    hj() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements com.yandex.metrica.p.Ucc {
        private final a a;
        private final hn b = new hn();

        b(a aVar) {
            this.a = aVar;
        }

        @Override // com.yandex.metrica.p.Ucc
        public final void onError(String str) {
            this.a.a();
        }

        @Override // com.yandex.metrica.p.Ucc
        public final void onResult(JSONObject jSONObject) {
            this.a.a(jSONObject != null ? cm.a(jSONObject.toString()) : null);
        }
    }
}
