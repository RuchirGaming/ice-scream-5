package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.google.common.base.Ascii;
import com.iab.omid.library.inmobi.adsession.video.Position;
import com.iab.omid.library.inmobi.adsession.video.VastProperties;
import com.tapjoy.TJAdUnitConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: NativeVideoAdContainer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class l extends k {
    private static final String x = l.class.getSimpleName();
    public final dm.a w;
    private WeakReference<View> y;
    private final h.a z;

    private void b(es esVar) {
        int videoVolume = esVar.getVideoVolume();
        int lastVolume = esVar.getLastVolume();
        if (videoVolume == lastVolume || lastVolume <= 0) {
            return;
        }
        b(true);
        esVar.setLastVolume(videoVolume);
    }

    private void b(boolean z) {
        k.c cVarH;
        if (getPlacementType() != 0 || l() || (cVarH = h()) == null) {
            return;
        }
        cVarH.a(z);
    }

    l(Context context, byte b, bl blVar, String str, Set<db> set, ez ezVar, long j, boolean z, String str2) {
        super(context, b, blVar, str, set, ezVar, j, z, str2);
        this.z = new h.a() { // from class: com.inmobi.media.l.1
            @Override // com.inmobi.media.h.a
            public final void a() {
                String unused = l.x;
                k.c cVarH = l.this.h();
                if (cVarH != null) {
                    cVarH.a();
                }
            }

            @Override // com.inmobi.media.h.a
            public final void a(Object obj) {
                if (l.this.o() == null) {
                    return;
                }
                bu buVar = (bu) obj;
                String unused = l.x;
                buVar.v.put("didRequestFullScreen", Boolean.TRUE);
                buVar.v.put("isFullScreen", Boolean.TRUE);
                buVar.v.put("shouldAutoPlay", Boolean.TRUE);
                if (buVar.y != null) {
                    buVar.y.v.put("didRequestFullScreen", Boolean.TRUE);
                    buVar.y.v.put("isFullScreen", Boolean.TRUE);
                    buVar.y.v.put("shouldAutoPlay", Boolean.TRUE);
                }
                if (l.this.getPlacementType() == 0) {
                    l.this.getViewableAd().a((byte) 1);
                    buVar.a(Tracker.Events.CREATIVE_FULLSCREEN, l.this.h(buVar));
                }
                k.c cVarH = l.this.h();
                if (cVarH != null) {
                    cVarH.b();
                }
            }

            @Override // com.inmobi.media.h.a
            public final void b(Object obj) {
                String unused = l.x;
                bu buVar = (bu) obj;
                buVar.v.put("didRequestFullScreen", Boolean.FALSE);
                buVar.v.put("isFullScreen", Boolean.FALSE);
                if (buVar.y != null) {
                    buVar.y.v.put("didRequestFullScreen", Boolean.FALSE);
                    buVar.y.v.put("isFullScreen", Boolean.FALSE);
                    buVar.y.y = null;
                }
                buVar.y = null;
                if (l.this.getPlacementType() == 0) {
                    l.this.getViewableAd().a((byte) 2);
                    if (l.this.l != null) {
                        l.this.l.getViewableAd().a(Ascii.DLE);
                    }
                    buVar.a("exitFullscreen", l.this.h(buVar));
                } else {
                    l.this.getViewableAd().a((byte) 3);
                }
                k.c cVarH = l.this.h();
                if (cVarH != null) {
                    cVarH.f();
                }
            }
        };
        this.w = new dm.a() { // from class: com.inmobi.media.l.2
            @Override // com.inmobi.media.dm.a
            public final void a(View view, boolean z2) {
                l.this.a(z2);
                l.a(l.this, view, z2);
            }
        };
        this.a = blVar;
    }

    @Override // com.inmobi.media.k
    public final void a(View view) {
        if (n() || this.j || !(view instanceof es)) {
            return;
        }
        this.i = true;
        bu buVar = (bu) ((es) view).getTag();
        if (((Boolean) buVar.v.get("didImpressionFire")).booleanValue()) {
            return;
        }
        List<bt> list = buVar.u;
        Map<String, String> mapH = h(buVar);
        List arrayList = new ArrayList();
        for (bt btVar : list) {
            if ("VideoImpression".equals(btVar.d)) {
                if (btVar.b.startsWith("http")) {
                    bu.a(btVar, mapH);
                }
                arrayList = (List) btVar.f.get("referencedEvents");
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        buVar.a((String) it.next(), mapH);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            buVar.a("start", mapH);
            buVar.a("Impression", mapH);
        }
        this.a.d.a("Impression", h(buVar));
        buVar.v.put("didImpressionFire", Boolean.TRUE);
        this.h.a((byte) 0);
        if (h() != null) {
            h().d();
        }
    }

    @Override // com.inmobi.media.k
    public final boolean l() {
        return getPlacementType() == 0 && o() != null;
    }

    @Override // com.inmobi.media.k, com.inmobi.media.h
    public dd getViewableAd() {
        VastProperties vastPropertiesCreateVastPropertiesForNonSkippableVideo;
        Context contextM = m();
        if (this.h == null && contextM != null) {
            j();
            this.h = new dl(this, new dg(this));
            if (this.g != null) {
                for (db dbVar : this.g) {
                    try {
                        byte b = dbVar.a;
                        if (b == 1) {
                            dd ddVar = this.h;
                            Map<String, Object> map = dbVar.b;
                            bu buVar = (bu) this.a.c("VIDEO").get(0);
                            StringBuilder sb = new StringBuilder();
                            for (bt btVar : buVar.u) {
                                if ("zMoatVASTIDs".equals(btVar.d)) {
                                    sb.append(btVar.b);
                                }
                            }
                            if (sb.length() > 0) {
                                map.put("zMoatVASTIDs", sb.toString());
                            }
                            this.h = new ds(contextM, ddVar, this, map);
                        } else if (b == 3) {
                            du duVar = (du) dbVar.b.get("omidAdSession");
                            boolean zBooleanValue = ((Boolean) dbVar.b.get("videoAutoPlay")).booleanValue();
                            boolean zBooleanValue2 = ((Boolean) dbVar.b.get("videoSkippable")).booleanValue();
                            int iIntValue = ((Integer) dbVar.b.get("videoSkipOffset")).intValue();
                            if (zBooleanValue2) {
                                vastPropertiesCreateVastPropertiesForNonSkippableVideo = VastProperties.createVastPropertiesForSkippableVideo(iIntValue, zBooleanValue, Position.STANDALONE);
                            } else {
                                vastPropertiesCreateVastPropertiesForNonSkippableVideo = VastProperties.createVastPropertiesForNonSkippableVideo(zBooleanValue, Position.STANDALONE);
                            }
                            VastProperties vastProperties = vastPropertiesCreateVastPropertiesForNonSkippableVideo;
                            if (duVar != null) {
                                this.h = new ea(contextM, this.h, this, duVar, vastProperties);
                            }
                        }
                    } catch (Exception e) {
                        fq.a().a(new gq(e));
                    }
                }
            }
        }
        return this.h;
    }

    @Override // com.inmobi.media.k, com.inmobi.media.h
    public h.a getFullScreenEventsListener() {
        return this.z;
    }

    @Override // com.inmobi.media.k, com.inmobi.media.h
    public View getVideoContainerView() {
        WeakReference<View> weakReference = this.y;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.inmobi.media.k
    final boolean q() {
        return !this.p;
    }

    public final void z() {
        this.h.a((byte) 5);
    }

    private void B() {
        this.h.a(Ascii.SI);
    }

    @Override // com.inmobi.media.k
    public final void t() {
        super.t();
        et etVar = (et) getVideoContainerView();
        if (etVar != null) {
            es videoView = etVar.getVideoView();
            if (getPlacementType() == 0 && !l() && videoView.getVideoVolume() > 0) {
                videoView.setLastVolume(-2);
                b(true);
            }
            videoView.pause();
        }
    }

    private static String C() {
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        int iNextInt = 0;
        while (iNextInt == 0) {
            iNextInt = (secureRandom.nextInt() & Integer.MAX_VALUE) % 10;
        }
        sb.append(iNextInt);
        for (int i = 1; i < 8; i++) {
            sb.append((secureRandom.nextInt() & Integer.MAX_VALUE) % 10);
        }
        return sb.toString();
    }

    private static String a(int i) {
        long j = i;
        return String.format(Locale.US, "%02d:%02d:%02d.%03d", Long.valueOf(TimeUnit.MILLISECONDS.toHours(j)), Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(j))), Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(j))), Long.valueOf(j - (TimeUnit.MILLISECONDS.toSeconds(j) * 1000)));
    }

    @Override // com.inmobi.media.k, com.inmobi.media.h
    public void destroy() {
        et etVar;
        if (this.j) {
            return;
        }
        if (getVideoContainerView() != null && (etVar = (et) getVideoContainerView()) != null) {
            etVar.getVideoView().c();
        }
        super.destroy();
    }

    @Override // com.inmobi.media.k
    protected final void b(bh bhVar) {
        et etVar;
        byte b = bhVar.l;
        if (b != 0) {
            if (b == 1) {
                super.b(bhVar);
                return;
            }
            if (b == 3) {
                try {
                    if ("VIDEO".equals(bhVar.b)) {
                        if (this.t != null) {
                            this.t.e("window.imraid.broadcastEvent('replay');");
                        }
                        if (i() != null) {
                            View viewI = i();
                            bs bsVarB = k.b(viewI);
                            if (bsVarB != null) {
                                bsVarB.a();
                            }
                            ViewGroup viewGroup = (ViewGroup) viewI.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(viewI);
                            }
                        }
                        et etVar2 = (et) getVideoContainerView();
                        if (etVar2 != null) {
                            etVar2.getVideoView().e();
                            etVar2.getVideoView().start();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in replaying video");
                    fq.a().a(new gq(e));
                    return;
                }
            }
            if (b == 4) {
                try {
                    if (getPlacementType() != 0 || (etVar = (et) getVideoContainerView()) == null) {
                        return;
                    }
                    es videoView = etVar.getVideoView();
                    bu buVar = (bu) videoView.getTag();
                    if (videoView.getState() != 1) {
                        try {
                            if (this.j || this.n.get() == null || ((Boolean) buVar.v.get("didRequestFullScreen")).booleanValue()) {
                                return;
                            }
                            buVar.v.put("didRequestFullScreen", Boolean.TRUE);
                            buVar.v.put("seekPosition", Integer.valueOf(videoView.getCurrentPosition()));
                            buVar.v.put("lastMediaVolume", Integer.valueOf(videoView.getVolume()));
                            if (videoView.getMediaPlayer().isPlaying()) {
                                videoView.getMediaPlayer().pause();
                            }
                            videoView.getMediaPlayer().a = 4;
                            buVar.v.put("isFullScreen", Boolean.TRUE);
                            buVar.v.put("seekPosition", Integer.valueOf(videoView.getMediaPlayer().getCurrentPosition()));
                            p();
                            return;
                        } catch (Exception e2) {
                            fq.a().a(new gq(e2));
                            return;
                        }
                        ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in expanding video to fullscreen");
                        fq.a().a(new gq(e));
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in expanding video to fullscreen");
                    fq.a().a(new gq(e3));
                    return;
                }
            }
            if (b != 5) {
                try {
                    if (1 == getPlacementType()) {
                        super.b(bhVar);
                        if ("VIDEO".equals(bhVar.b)) {
                            et etVar3 = (et) getVideoContainerView();
                            if (etVar3 != null) {
                                etVar3.getVideoView().d();
                                es videoView2 = etVar3.getVideoView();
                                if (videoView2.b() && videoView2.a.isPlaying()) {
                                    videoView2.a.pause();
                                    videoView2.a.seekTo(0);
                                    if (videoView2.getTag() != null) {
                                        bu buVar2 = (bu) videoView2.getTag();
                                        buVar2.v.put("didPause", Boolean.TRUE);
                                        buVar2.v.put("seekPosition", 0);
                                        buVar2.v.put("didCompleteQ4", Boolean.TRUE);
                                    }
                                    videoView2.a.a = 4;
                                    videoView2.getPlaybackEventListener().a((byte) 4);
                                }
                                if (videoView2.a != null) {
                                    videoView2.a.b = 4;
                                }
                            }
                            B();
                            return;
                        }
                        return;
                    }
                    k.c cVarH = h();
                    if (cVarH != null) {
                        cVarH.i();
                    }
                    B();
                    return;
                } catch (Exception e4) {
                    fq.a().a(new gq(e4));
                    return;
                }
            }
            try {
                et etVar4 = (et) getVideoContainerView();
                if (etVar4 != null) {
                    bu buVar3 = (bu) etVar4.getVideoView().getTag();
                    buVar3.v.put("shouldAutoPlay", Boolean.TRUE);
                    if (buVar3.y != null) {
                        buVar3.y.v.put("shouldAutoPlay", Boolean.TRUE);
                    }
                    etVar4.getVideoView().start();
                }
            } catch (Exception e5) {
                ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in playing video");
                fq.a().a(new gq(e5));
            }
        }
    }

    public final void a(es esVar) {
        esVar.setIsLockScreen(this.r);
        et etVar = (et) esVar.getParent();
        this.y = new WeakReference<>(etVar);
        er mediaController = etVar.getVideoView().getMediaController();
        if (mediaController != null) {
            mediaController.setVideoAd(this);
        }
    }

    public final void a(bu buVar) {
        if (this.j) {
            return;
        }
        buVar.a("error", h(buVar));
        this.h.a((byte) 17);
    }

    public final void b(bu buVar) {
        if (this.j) {
            return;
        }
        if (getPlacementType() == 0) {
            if (((Integer) buVar.v.get("currentMediaVolume")).intValue() > 0 && ((Integer) buVar.v.get("lastMediaVolume")).intValue() == 0) {
                f(buVar);
            }
            if (((Integer) buVar.v.get("currentMediaVolume")).intValue() == 0 && ((Integer) buVar.v.get("lastMediaVolume")).intValue() > 0) {
                e(buVar);
            }
        }
        if (((Boolean) buVar.v.get("didStartPlaying")).booleanValue()) {
            return;
        }
        buVar.v.put("didStartPlaying", Boolean.TRUE);
        getViewableAd().a((byte) 6);
    }

    public final void c(bu buVar) {
        if (this.j) {
            return;
        }
        c(i());
        buVar.a(Tracker.Events.CREATIVE_PAUSE, h(buVar));
        this.h.a((byte) 7);
    }

    public final void d(bu buVar) {
        if (this.j) {
            return;
        }
        d(i());
        buVar.a(Tracker.Events.CREATIVE_RESUME, h(buVar));
        this.h.a((byte) 8);
    }

    public final void e(bu buVar) {
        if (this.j) {
            return;
        }
        buVar.v.put("lastMediaVolume", 0);
        buVar.a("mute", h(buVar));
        this.h.a(Ascii.CR);
    }

    public final void f(bu buVar) {
        if (this.j) {
            return;
        }
        buVar.v.put("lastMediaVolume", 15);
        buVar.a("unmute", h(buVar));
        this.h.a(Ascii.SO);
    }

    public final void a(bu buVar, byte b) {
        if (this.j) {
            return;
        }
        if (b == 0) {
            buVar.a("firstQuartile", h(buVar));
            this.h.a((byte) 9);
            return;
        }
        if (b == 1) {
            buVar.a("midpoint", h(buVar));
            this.h.a((byte) 10);
        } else if (b == 2) {
            buVar.a("thirdQuartile", h(buVar));
            this.h.a(Ascii.VT);
        } else if (b == 3 && !((Boolean) buVar.v.get("didQ4Fire")).booleanValue()) {
            g(buVar);
        }
    }

    public final void g(bu buVar) {
        buVar.v.put("didQ4Fire", Boolean.TRUE);
        buVar.a("complete", h(buVar));
        this.h.a(Ascii.FF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> h(bu buVar) {
        bj bjVar = (bj) buVar.t;
        HashMap map = new HashMap(4);
        et etVar = (et) this.y.get();
        if (etVar != null) {
            double duration = etVar.getVideoView().getDuration();
            Double.isNaN(duration);
            map.put("$MD", String.valueOf((int) Math.round((duration * 1.0d) / 1000.0d)));
        }
        map.put("[ERRORCODE]", "405");
        map.put("[CONTENTPLAYHEAD]", a(((Integer) buVar.v.get("seekPosition")).intValue()));
        map.put("[CACHEBUSTING]", C());
        map.put("[ASSETURI]", buVar.b().b());
        map.put("$TS", String.valueOf(System.currentTimeMillis()));
        map.put("$LTS", String.valueOf(this.a.d.z));
        if (bjVar != null) {
            map.put("$STS", String.valueOf(bjVar.z));
        }
        if (this.a != null) {
            map.putAll(this.a.a());
        }
        return map;
    }

    static /* synthetic */ void a(l lVar, View view, final boolean z) {
        final bu buVar;
        final es esVar = (es) view.findViewById(Integer.MAX_VALUE);
        if (esVar == null || (buVar = (bu) esVar.getTag()) == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.l.3
            @Override // java.lang.Runnable
            public final void run() {
                buVar.v.put(TJAdUnitConstants.String.VISIBLE, Boolean.valueOf(z));
                if (z && !l.this.k) {
                    buVar.v.put("lastVisibleTimestamp", Long.valueOf(SystemClock.uptimeMillis()));
                    if (esVar.c && esVar.getMediaPlayer() != null) {
                        if (buVar.a()) {
                            esVar.e();
                        } else {
                            esVar.d();
                        }
                    }
                    es esVar2 = esVar;
                    if (esVar2.b != null) {
                        esVar2.b.removeMessages(0);
                    }
                    esVar2.c = false;
                    l.a(l.this, esVar);
                    l.a(l.this, esVar, buVar);
                    if (1 != esVar.getState()) {
                        if (2 == esVar.getState() || 4 == esVar.getState() || (5 == esVar.getState() && buVar.C)) {
                            esVar.start();
                            return;
                        }
                        return;
                    }
                    esVar.getMediaPlayer().b = 3;
                    return;
                }
                l.b(l.this, esVar);
                final es esVar3 = esVar;
                int i = buVar.F;
                if (esVar3.c || 4 == esVar3.getState()) {
                    return;
                }
                if (esVar3.b == null) {
                    esVar3.b = new Handler(Looper.getMainLooper());
                }
                if (i > 0) {
                    esVar3.c = true;
                    esVar3.d();
                    esVar3.b.postDelayed(new Runnable() { // from class: com.inmobi.media.es.8
                        public AnonymousClass8() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            es.this.pause();
                        }
                    }, i * 1000);
                    return;
                }
                esVar3.pause();
            }
        });
    }

    static /* synthetic */ void a(l lVar, es esVar) {
        int videoVolume;
        if (lVar.getPlacementType() != 0 || lVar.l() || (videoVolume = esVar.getVideoVolume()) == esVar.getLastVolume() || !esVar.isPlaying()) {
            return;
        }
        lVar.b(videoVolume <= 0);
        esVar.setLastVolume(videoVolume);
    }

    static /* synthetic */ void a(l lVar, es esVar, bu buVar) {
        if (lVar.getPlacementType() != 0 || lVar.l() || buVar.C || esVar.isPlaying() || esVar.getState() != 5) {
            return;
        }
        lVar.b(esVar);
    }

    static /* synthetic */ void b(l lVar, es esVar) {
        if (lVar.getPlacementType() != 0 || lVar.l() || lVar.k) {
            return;
        }
        lVar.b(esVar);
    }
}
