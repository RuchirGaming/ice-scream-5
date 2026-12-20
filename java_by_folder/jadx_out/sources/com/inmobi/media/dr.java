package com.inmobi.media;

import android.app.Application;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.moat.analytics.mobile.inm.NativeDisplayTracker;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MoatTrackedNativeV2DisplayAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dr extends dc {
    private final String d;
    private final WeakReference<Context> e;
    private NativeDisplayTracker f;
    private Map<String, Object> g;
    private dd h;

    public dr(Context context, dd ddVar, k kVar, Map<String, Object> map) {
        super(kVar);
        this.d = dr.class.getSimpleName();
        this.e = new WeakReference<>(context);
        this.h = ddVar;
        this.g = map;
    }

    @Override // com.inmobi.media.dd
    public final View c() {
        return this.h.c();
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
    public final dd.a a() {
        return this.h.a();
    }

    @Override // com.inmobi.media.dd
    public final void a(View... viewArr) {
        try {
            try {
                View viewB = this.h.b();
                if (viewB != null) {
                    Application applicationD = gu.d();
                    if (this.c.viewability.moatEnabled && applicationD != null && ((Boolean) this.g.get("enabled")).booleanValue()) {
                        if (this.f == null) {
                            String str = (String) this.g.get("partnerCode");
                            HashMap<String, String> mapA = r.b.a("moatClientLevel", "moatClientSlicer", (JSONArray) this.g.get("clientLevels"), (JSONArray) this.g.get("clientSlicers"), (JSONObject) this.g.get("zMoatExtras"));
                            mapA.put("zMoatIID", (String) this.g.get("zMoatIID"));
                            this.f = dp.a(applicationD, str, viewB, mapA);
                        }
                        viewB.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.media.dr.1
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                dr.this.f.reportUserInteractionEvent(NativeDisplayTracker.MoatUserInteractionType.TOUCH);
                                String unused = dr.this.d;
                                dr.this.f.hashCode();
                                return true;
                            }
                        });
                        this.f.startTracking();
                        this.g.get("zMoatIID");
                    }
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.h.a(viewArr);
        }
    }

    @Override // com.inmobi.media.dd
    public final void d() {
        try {
            try {
                if (this.f != null) {
                    this.f.stopTracking();
                    this.g.get("zMoatIID");
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.h.d();
        }
    }

    @Override // com.inmobi.media.dd
    public final void a(byte b) {
        try {
            if (4 == b) {
                try {
                    this.f.reportUserInteractionEvent(NativeDisplayTracker.MoatUserInteractionType.CLICK);
                    this.f.hashCode();
                } catch (Exception e) {
                    fq.a().a(new gq(e));
                }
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
}
