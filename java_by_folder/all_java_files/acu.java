package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.instream.player.content.VideoPlayerListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acu implements VideoPlayerListener {
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper());
    private final Set<VideoPlayerListener> c = new HashSet();

    public final void a(VideoPlayerListener videoPlayerListener) {
        synchronized (this.a) {
            this.c.add(videoPlayerListener);
        }
    }

    public final void a() {
        this.b.removeCallbacksAndMessages(null);
    }

    @Override // com.yandex.mobile.ads.instream.player.content.VideoPlayerListener
    public final void onVideoPrepared() {
        final Set<VideoPlayerListener> setB = b();
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acu.1
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = setB.iterator();
                while (it.hasNext()) {
                    ((VideoPlayerListener) it.next()).onVideoPrepared();
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.instream.player.content.VideoPlayerListener
    public final void onVideoCompleted() {
        final Set<VideoPlayerListener> setB = b();
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acu.2
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = setB.iterator();
                while (it.hasNext()) {
                    ((VideoPlayerListener) it.next()).onVideoCompleted();
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.instream.player.content.VideoPlayerListener
    public final void onVideoResumed() {
        final Set<VideoPlayerListener> setB = b();
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acu.3
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = setB.iterator();
                while (it.hasNext()) {
                    ((VideoPlayerListener) it.next()).onVideoResumed();
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.instream.player.content.VideoPlayerListener
    public final void onVideoPaused() {
        final Set<VideoPlayerListener> setB = b();
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acu.4
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = setB.iterator();
                while (it.hasNext()) {
                    ((VideoPlayerListener) it.next()).onVideoPaused();
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.instream.player.content.VideoPlayerListener
    public final void onVideoError() {
        final Set<VideoPlayerListener> setB = b();
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acu.5
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = setB.iterator();
                while (it.hasNext()) {
                    ((VideoPlayerListener) it.next()).onVideoError();
                }
            }
        });
    }

    private Set<VideoPlayerListener> b() {
        HashSet hashSet;
        synchronized (this.a) {
            hashSet = new HashSet(this.c);
        }
        return hashSet;
    }
}
