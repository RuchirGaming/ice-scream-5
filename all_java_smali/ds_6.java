package com.inmobi.media;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.sdk.AppLovinEventTypes;
import com.moat.analytics.mobile.inm.MoatAdEvent;
import com.moat.analytics.mobile.inm.MoatAdEventType;
import com.moat.analytics.mobile.inm.ReactiveVideoTracker;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MoatTrackedNativeVideoAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ds extends dc {
    private static final String d = ds.class.getSimpleName();
    private final WeakReference<Context> e;
    private ReactiveVideoTracker f;
    private Map<String, Object> g;
    private dd h;
    private boolean i;

    public ds(Context context, dd ddVar, l lVar, Map<String, Object> map) {
        super(lVar);
        this.i = false;
        this.e = new WeakReference<>(context);
        this.h = ddVar;
        this.g = map;
        this.f = (ReactiveVideoTracker) map.get("moatTracker");
    }

    @Override // com.inmobi.media.dd
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        return this.h.a(view, viewGroup, z);
    }

    @Override // com.inmobi.media.dd
    public final View b() {
        return this.h.b();
    }

    @Override // com.inmobi.media.dd
    public final void a(View... viewArr) {
        try {
            try {
                Application applicationD = gu.d();
                ez.k kVar = this.c.viewability;
                if (applicationD != null && (this.a instanceof l) && kVar.moatEnabled && ((Boolean) this.g.get("enabled")).booleanValue() && this.f == null) {
                    ReactiveVideoTracker reactiveVideoTrackerA = dp.a(applicationD, (String) this.g.get("partnerCode"));
                    this.f = reactiveVideoTrackerA;
                    this.g.put("moatTracker", reactiveVideoTrackerA);
                    this.i = true;
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.h.a(viewArr);
        }
    }

    @Override // com.inmobi.media.dd
    public final void a(byte b) {
        try {
            try {
                if (this.f != null) {
                    this.f.hashCode();
                    switch (b) {
                        case 1:
                            this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_ENTER_FULLSCREEN));
                            break;
                        case 2:
                            this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_EXIT_FULLSCREEN));
                            break;
                        case 3:
                            this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_STOPPED));
                            break;
                        case 5:
                        case 16:
                            et etVar = (et) this.a.getVideoContainerView();
                            if (etVar != null && this.f != null) {
                                es videoView = etVar.getVideoView();
                                if (this.i) {
                                    ReactiveVideoTracker reactiveVideoTracker = this.f;
                                    HashMap<String, String> mapA = r.b.a(AppLovinEventTypes.USER_COMPLETED_LEVEL, "slicer", (JSONArray) this.g.get("clientLevels"), (JSONArray) this.g.get("clientSlicers"), (JSONObject) this.g.get("zMoatExtras"));
                                    mapA.put("zMoatVASTIDs", (String) this.g.get("zMoatVASTIDs"));
                                    reactiveVideoTracker.trackVideoAd(mapA, Integer.valueOf(videoView.getDuration()), etVar);
                                    this.i = false;
                                } else {
                                    this.f.changeTargetView(etVar);
                                }
                            }
                            break;
                        case 6:
                            et etVar2 = (et) this.a.getVideoContainerView();
                            if (etVar2 != null) {
                                this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_START, Integer.valueOf(etVar2.getVideoView().getMediaPlayer().getCurrentPosition())));
                            }
                            break;
                        case 7:
                            this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_PAUSED));
                            break;
                        case 8:
                            this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_PLAYING));
                            break;
                        case 9:
                            this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_FIRST_QUARTILE));
                            break;
                        case 10:
                            this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_MID_POINT));
                            break;
                        case 11:
                            this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_THIRD_QUARTILE));
                            break;
                        case 12:
                            this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_COMPLETE));
                            break;
                        case 13:
                            this.f.setPlayerVolume(MoatAdEvent.VOLUME_MUTED);
                            break;
                        case 14:
                            this.f.setPlayerVolume(MoatAdEvent.VOLUME_UNMUTED);
                            break;
                        case 15:
                            this.f.dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_SKIPPED));
                            break;
                    }
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.h.a(b);
        }
    }

    @Override // com.inmobi.media.dd
    public final void a(Context context, byte b) {
        this.h.a(context, b);
    }

    @Override // com.inmobi.media.dd
    public final void e() {
        this.f = null;
        this.e.clear();
        super.e();
        this.h.e();
    }

    @Override // com.inmobi.media.dd
    public final void d() {
        try {
            try {
                if (!((l) this.a).l() && this.f != null) {
                    this.f.stopTracking();
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.h.d();
        }
    }
}
