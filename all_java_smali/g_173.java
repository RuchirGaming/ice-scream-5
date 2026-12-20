package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class g {

    static final class a implements f {
        private final com.yandex.mobile.ads.impl.a a;

        @Override // com.yandex.mobile.ads.impl.f
        public final void a(Context context, View view) {
        }

        a(com.yandex.mobile.ads.impl.a aVar) {
            this.a = aVar;
        }

        @Override // com.yandex.mobile.ads.impl.f
        public final void a() {
            if (fc.a((ag) this.a)) {
                return;
            }
            this.a.y();
        }

        @Override // com.yandex.mobile.ads.impl.f
        public final void b() {
            if (fc.a((ag) this.a)) {
                return;
            }
            this.a.z();
        }

        @Override // com.yandex.mobile.ads.impl.f
        public final void a(int i) {
            this.a.b(i);
        }
    }

    static final class b implements f {
        @Override // com.yandex.mobile.ads.impl.f
        public final void a() {
        }

        @Override // com.yandex.mobile.ads.impl.f
        public final void a(int i) {
        }

        @Override // com.yandex.mobile.ads.impl.f
        public final void b() {
        }

        b() {
        }

        @Override // com.yandex.mobile.ads.impl.f
        public final void a(Context context, View view) {
            view.setVisibility(0);
            view.setMinimumHeight(fo.a(context, 50.0f));
        }
    }
}
