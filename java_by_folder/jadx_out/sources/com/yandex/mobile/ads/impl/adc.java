package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VideoAdError;
import com.yandex.mobile.ads.video.models.vmap.AdBreak;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adc {
    private final adb a;

    public interface a {
        void a(List<com.yandex.mobile.ads.instream.model.b> list);
    }

    public adc(ada adaVar) {
        this.a = new adb(adaVar);
    }

    public final void a(Context context, List<AdBreak> list, a aVar) {
        b bVar = new b(list.size(), aVar, (byte) 0);
        Iterator<AdBreak> it = list.iterator();
        while (it.hasNext()) {
            this.a.a(context, it.next(), bVar);
        }
    }

    private static final class b implements RequestListener<com.yandex.mobile.ads.instream.model.b> {
        private final AtomicInteger a;
        private final a b;
        private final List<com.yandex.mobile.ads.instream.model.b> c;

        /* synthetic */ b(int i, a aVar, byte b) {
            this(i, aVar);
        }

        @Override // com.yandex.mobile.ads.video.RequestListener
        public final /* synthetic */ void onSuccess(com.yandex.mobile.ads.instream.model.b bVar) {
            this.c.add(bVar);
            a();
        }

        private b(int i, a aVar) {
            this.a = new AtomicInteger(i);
            this.b = aVar;
            this.c = new ArrayList();
        }

        @Override // com.yandex.mobile.ads.video.RequestListener
        public final void onFailure(VideoAdError videoAdError) {
            a();
        }

        private void a() {
            if (this.a.decrementAndGet() == 0) {
                this.b.a(this.c);
            }
        }
    }
}
