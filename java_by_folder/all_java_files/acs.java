package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acs implements InstreamAdPlayerListener {
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper());
    private final Map<MediaFile, Set<InstreamAdPlayerListener>> c = new HashMap();

    public final void a(InstreamAdPlayerListener instreamAdPlayerListener, MediaFile mediaFile) {
        synchronized (this.a) {
            Set<InstreamAdPlayerListener> hashSet = this.c.get(mediaFile);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                this.c.put(mediaFile, hashSet);
            }
            hashSet.add(instreamAdPlayerListener);
        }
    }

    public final void b(InstreamAdPlayerListener instreamAdPlayerListener, MediaFile mediaFile) {
        synchronized (this.a) {
            Set<InstreamAdPlayerListener> set = this.c.get(mediaFile);
            if (set != null) {
                Iterator<InstreamAdPlayerListener> it = set.iterator();
                while (it.hasNext()) {
                    if (instreamAdPlayerListener.equals(it.next())) {
                        it.remove();
                    }
                }
            }
        }
    }

    public final void a() {
        this.b.removeCallbacksAndMessages(null);
    }

    @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
    public final void onAdPrepared(final MediaFile mediaFile) {
        final Set<InstreamAdPlayerListener> setA = a(mediaFile);
        if (setA != null) {
            this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acs.1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = setA.iterator();
                    while (it.hasNext()) {
                        ((InstreamAdPlayerListener) it.next()).onAdPrepared(mediaFile);
                    }
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
    public final void onAdStarted(final MediaFile mediaFile) {
        final Set<InstreamAdPlayerListener> setA = a(mediaFile);
        if (setA != null) {
            this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acs.2
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = setA.iterator();
                    while (it.hasNext()) {
                        ((InstreamAdPlayerListener) it.next()).onAdStarted(mediaFile);
                    }
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
    public final void onAdPaused(final MediaFile mediaFile) {
        final Set<InstreamAdPlayerListener> setA = a(mediaFile);
        if (setA != null) {
            this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acs.3
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = setA.iterator();
                    while (it.hasNext()) {
                        ((InstreamAdPlayerListener) it.next()).onAdPaused(mediaFile);
                    }
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
    public final void onAdResumed(final MediaFile mediaFile) {
        final Set<InstreamAdPlayerListener> setA = a(mediaFile);
        if (setA != null) {
            this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acs.4
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = setA.iterator();
                    while (it.hasNext()) {
                        ((InstreamAdPlayerListener) it.next()).onAdResumed(mediaFile);
                    }
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
    public final void onAdCompleted(final MediaFile mediaFile) {
        final Set<InstreamAdPlayerListener> setA = a(mediaFile);
        if (setA != null) {
            this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acs.5
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = setA.iterator();
                    while (it.hasNext()) {
                        ((InstreamAdPlayerListener) it.next()).onAdCompleted(mediaFile);
                    }
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
    public final void onAdStopped(final MediaFile mediaFile) {
        final Set<InstreamAdPlayerListener> setA = a(mediaFile);
        if (setA != null) {
            this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acs.6
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = setA.iterator();
                    while (it.hasNext()) {
                        ((InstreamAdPlayerListener) it.next()).onAdStopped(mediaFile);
                    }
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
    public final void onError(final MediaFile mediaFile) {
        final Set<InstreamAdPlayerListener> setA = a(mediaFile);
        if (setA != null) {
            this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acs.7
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = setA.iterator();
                    while (it.hasNext()) {
                        ((InstreamAdPlayerListener) it.next()).onError(mediaFile);
                    }
                }
            });
        }
    }

    private Set<InstreamAdPlayerListener> a(MediaFile mediaFile) {
        HashSet hashSet;
        synchronized (this.a) {
            Set<InstreamAdPlayerListener> set = this.c.get(mediaFile);
            hashSet = set != null ? new HashSet(set) : null;
        }
        return hashSet;
    }
}
