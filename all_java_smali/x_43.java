package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.AdRequest;
import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.impl.eb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class x implements aa {
    private final Context b;
    private final NativeAdLoaderConfiguration c;
    private c e;
    private NativeAdLoader.OnLoadListener f;
    private NativeAdUnitLoadListener g;
    private final Object a = new Object();
    private final List<z> d = new ArrayList();

    x(Context context, NativeAdLoaderConfiguration nativeAdLoaderConfiguration) {
        this.b = context;
        this.c = nativeAdLoaderConfiguration;
    }

    @Override // com.yandex.mobile.ads.nativeads.aa
    public final void a(z zVar) {
        synchronized (this.a) {
            this.d.remove(zVar);
        }
    }

    final void a(NativeAdLoader.OnLoadListener onLoadListener) {
        synchronized (this.a) {
            this.f = onLoadListener;
            Iterator<z> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().a(onLoadListener);
            }
        }
    }

    final void a(NativeAdLoader.OnImageAdLoadListener onImageAdLoadListener) {
        synchronized (this.a) {
            this.f = onImageAdLoadListener;
            Iterator<z> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().a(onImageAdLoadListener);
            }
        }
    }

    public final void a(NativeAdUnitLoadListener nativeAdUnitLoadListener) {
        synchronized (this.a) {
            this.g = nativeAdUnitLoadListener;
            Iterator<z> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().a(nativeAdUnitLoadListener);
            }
        }
    }

    final void a(eb<alf> ebVar, com.yandex.mobile.ads.impl.ak akVar, com.yandex.mobile.ads.impl.al alVar, AdRequest adRequest) {
        synchronized (this.a) {
            z zVar = new z(this.b, this.c, this);
            this.d.add(zVar);
            zVar.a(this.g);
            zVar.a(this.e);
            zVar.a(ebVar, akVar, alVar, adRequest);
        }
    }

    final void b(eb<alf> ebVar, com.yandex.mobile.ads.impl.ak akVar, com.yandex.mobile.ads.impl.al alVar, AdRequest adRequest) {
        synchronized (this.a) {
            z zVar = new z(this.b, this.c, this);
            this.d.add(zVar);
            zVar.a(this.f);
            zVar.a(this.e);
            zVar.a(ebVar, akVar, alVar, adRequest);
        }
    }

    final void a() {
        synchronized (this.a) {
            Iterator<z> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.d.clear();
        }
    }
}
