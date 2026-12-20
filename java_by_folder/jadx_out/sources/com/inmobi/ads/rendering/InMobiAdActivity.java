package com.inmobi.ads.rendering;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.audio.WavUtil;
import com.inmobi.media.bl;
import com.inmobi.media.bu;
import com.inmobi.media.cc;
import com.inmobi.media.dd;
import com.inmobi.media.es;
import com.inmobi.media.et;
import com.inmobi.media.ez;
import com.inmobi.media.fa;
import com.inmobi.media.fq;
import com.inmobi.media.gq;
import com.inmobi.media.gu;
import com.inmobi.media.gx;
import com.inmobi.media.h;
import com.inmobi.media.ha;
import com.inmobi.media.hj;
import com.inmobi.media.k;
import com.inmobi.media.l;
import com.inmobi.media.n;
import com.inmobi.media.p;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class InMobiAdActivity extends Activity {
    private static n i;
    private static p j;
    private h k;
    private n l;
    private cc m;
    private cc n;
    private es o;
    private int p;
    private int q;
    private static final String g = InMobiAdActivity.class.getSimpleName();
    private static SparseArray<h> h = new SparseArray<>();
    public static Map<Integer, a> b = new HashMap();
    public static Map<Integer, Intent> c = new HashMap();
    public static Integer d = 0;
    public static Map<Integer, Object> e = new HashMap();
    public static Integer f = 0;
    public boolean a = false;
    private boolean r = false;
    private boolean s = false;

    public interface a {
    }

    static /* synthetic */ boolean c(InMobiAdActivity inMobiAdActivity) {
        inMobiAdActivity.a = true;
        return true;
    }

    public static int a(h hVar) {
        int iHashCode = hVar.hashCode();
        h.put(iHashCode, hVar);
        return iHashCode;
    }

    public static void a(Object obj) {
        h.remove(obj.hashCode());
    }

    public static void a(n nVar) {
        i = nVar;
    }

    public static void a(p pVar) {
        j = pVar;
    }

    @Override // android.app.Activity
    protected void onResume() {
        es esVar;
        super.onResume();
        if (this.a) {
            return;
        }
        int i2 = this.p;
        try {
            if (100 == i2) {
                n nVar = this.l;
                if (nVar != null && nVar.getFullScreenEventsListener() != null) {
                    if (!this.r) {
                        this.r = true;
                        this.l.getFullScreenEventsListener().a(this.l);
                    }
                }
            } else if (this.q == 200 && 102 == i2) {
                h hVar = this.k;
                if (hVar != null && hVar.getFullScreenEventsListener() != null) {
                    if (!this.r) {
                        this.r = true;
                        this.k.getFullScreenEventsListener().a(null);
                    }
                }
            } else if (201 == this.q) {
                if ((this.k instanceof l) && (esVar = this.o) != null) {
                    final bu buVar = (bu) esVar.getTag();
                    if (buVar != null && this.s) {
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.inmobi.ads.rendering.InMobiAdActivity.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (InMobiAdActivity.this.k != null) {
                                    if (InMobiAdActivity.this.k.getPlacementType() == 1 && ((Boolean) buVar.v.get("didCompleteQ4")).booleanValue()) {
                                        return;
                                    }
                                    InMobiAdActivity.this.o.start();
                                }
                            }
                        }, 50L);
                    }
                    if (this.k.getFullScreenEventsListener() != null) {
                        try {
                            if (!this.r) {
                                this.r = true;
                                this.k.getFullScreenEventsListener().a(buVar);
                            }
                        } catch (Exception e2) {
                            fq.a().a(new gq(e2));
                        }
                    }
                } else {
                    h hVar2 = this.k;
                    if (hVar2 instanceof k) {
                        try {
                            if (!this.r) {
                                this.r = true;
                                hVar2.getFullScreenEventsListener().a(null);
                            }
                        } catch (Exception e3) {
                            fq.a().a(new gq(e3));
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        this.s = false;
    }

    @Override // android.app.Activity
    protected void onStart() {
        h hVar;
        super.onStart();
        if (this.a || 102 != this.p || (hVar = this.k) == null) {
            return;
        }
        dd viewableAd = hVar.getViewableAd();
        int i2 = this.q;
        if (200 == i2) {
            if (1 == this.k.getPlacementType()) {
                try {
                    viewableAd.a(this.m, this.n);
                    return;
                } catch (Exception unused) {
                    if (this.k.getFullScreenEventsListener() != null) {
                        this.k.getFullScreenEventsListener().a();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (201 == i2) {
            try {
                ez adConfig = this.k.getAdConfig();
                if (viewableAd.b() != null) {
                    if (this.k instanceof l) {
                        bu buVar = (bu) this.o.getTag();
                        if (buVar != null) {
                            ez.k kVar = adConfig.viewability;
                            int iIntValue = kVar.video.impressionMinTimeViewed;
                            if (buVar.G.containsKey("time")) {
                                iIntValue = ((Integer) buVar.G.get("time")).intValue();
                            }
                            kVar.video.impressionMinTimeViewed = iIntValue;
                            viewableAd.a(new View[0]);
                            return;
                        }
                        return;
                    }
                    if (this.k instanceof k) {
                        try {
                            viewableAd.a(new View[0]);
                        } catch (Exception unused2) {
                            if (this.k.getFullScreenEventsListener() != null) {
                                this.k.getFullScreenEventsListener().a();
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                if (this.k.getFullScreenEventsListener() != null) {
                    this.k.getFullScreenEventsListener().a();
                }
                fq.a().a(new gq(e2));
            }
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        b();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        int intExtra;
        String[] stringArrayExtra;
        ez adConfig;
        super.onCreate(bundle);
        if (!gu.a()) {
            finish();
            ha.a((byte) 2, "InMobi", "Session not found, AdActivity will be closed");
            return;
        }
        this.r = false;
        if (Build.VERSION.SDK_INT >= 29) {
            hj.a(this);
        }
        int intExtra2 = getIntent().getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
        this.p = intExtra2;
        if (intExtra2 != 100) {
            if (intExtra2 == 102) {
                b();
                return;
            }
            if (intExtra2 == 103) {
                int intExtra3 = getIntent().getIntExtra("id", -1);
                if (intExtra3 != -1) {
                    startActivityForResult(c.get(Integer.valueOf(intExtra3)), intExtra3);
                    return;
                }
                return;
            }
            if (intExtra2 != 104 || (intExtra = getIntent().getIntExtra("id", -1)) == -1 || (stringArrayExtra = getIntent().getStringArrayExtra("permissions")) == null || stringArrayExtra.length <= 0 || Build.VERSION.SDK_INT < 23) {
                return;
            }
            gx.b();
            requestPermissions(stringArrayExtra, intExtra);
            return;
        }
        String stringExtra = getIntent().getStringExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL");
        long longExtra = getIntent().getLongExtra("placementId", Long.MIN_VALUE);
        boolean booleanExtra = getIntent().getBooleanExtra("allowAutoRedirection", false);
        String stringExtra2 = getIntent().getStringExtra("impressionId");
        String stringExtra3 = getIntent().getStringExtra("creativeId");
        p listener = n.a;
        n nVar = i;
        if (nVar != null) {
            listener = nVar.getListener();
            adConfig = i.getAdConfig();
        } else {
            adConfig = (ez) fa.a("ads", gu.f());
            p pVar = j;
            if (pVar != null) {
                listener = pVar;
            }
        }
        try {
            n nVar2 = new n(this, (byte) 1, null, stringExtra2);
            this.l = nVar2;
            nVar2.setPlacementId(longExtra);
            this.l.setCreativeId(stringExtra3);
            this.l.setAllowAutoRedirection(booleanExtra);
            this.l.setShouldFireRenderBeacon(false);
            this.l.setIsInAppBrowser(true);
            this.l.a(listener, adConfig, false, false);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            layoutParams.addRule(2, 65533);
            relativeLayout.setBackgroundColor(-1);
            relativeLayout.addView(this.l, layoutParams);
            float f2 = hj.a().c;
            LinearLayout linearLayout = new LinearLayout(this);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (48.0f * f2));
            linearLayout.setOrientation(0);
            linearLayout.setId(65533);
            linearLayout.setWeightSum(100.0f);
            linearLayout.setBackgroundResource(R.drawable.bottom_bar);
            linearLayout.setBackgroundColor(-7829368);
            layoutParams2.addRule(12);
            relativeLayout.addView(linearLayout, layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
            layoutParams3.weight = 25.0f;
            cc ccVar = new cc(this, f2, (byte) 2);
            ccVar.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.ads.rendering.InMobiAdActivity.2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.setBackgroundColor(-7829368);
                        InMobiAdActivity.c(InMobiAdActivity.this);
                        InMobiAdActivity.this.finish();
                        return true;
                    }
                    if (motionEvent.getAction() == 0) {
                        view.setBackgroundColor(-16711681);
                    }
                    return true;
                }
            });
            linearLayout.addView(ccVar, layoutParams3);
            cc ccVar2 = new cc(this, f2, (byte) 3);
            ccVar2.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.ads.rendering.InMobiAdActivity.3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.setBackgroundColor(-7829368);
                        InMobiAdActivity.this.l.reload();
                        return true;
                    }
                    if (motionEvent.getAction() == 0) {
                        view.setBackgroundColor(-16711681);
                    }
                    return true;
                }
            });
            linearLayout.addView(ccVar2, layoutParams3);
            cc ccVar3 = new cc(this, f2, (byte) 4);
            ccVar3.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.ads.rendering.InMobiAdActivity.4
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.setBackgroundColor(-7829368);
                        if (InMobiAdActivity.this.l.canGoBack()) {
                            InMobiAdActivity.this.l.goBack();
                        } else {
                            InMobiAdActivity.c(InMobiAdActivity.this);
                            InMobiAdActivity.this.finish();
                        }
                        return true;
                    }
                    if (motionEvent.getAction() == 0) {
                        view.setBackgroundColor(-16711681);
                    }
                    return true;
                }
            });
            linearLayout.addView(ccVar3, layoutParams3);
            cc ccVar4 = new cc(this, f2, (byte) 6);
            ccVar4.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.ads.rendering.InMobiAdActivity.5
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.setBackgroundColor(-7829368);
                        if (InMobiAdActivity.this.l.canGoForward()) {
                            InMobiAdActivity.this.l.goForward();
                        }
                        return true;
                    }
                    if (motionEvent.getAction() == 0) {
                        view.setBackgroundColor(-16711681);
                    }
                    return true;
                }
            });
            linearLayout.addView(ccVar4, layoutParams3);
            setContentView(relativeLayout);
            this.l.loadUrl(stringExtra);
            this.l.setFullScreenActivityContext(this);
        } catch (Exception e2) {
            fq.a().a(new gq(e2));
            listener.a();
            finish();
        }
    }

    private void b() {
        if (getIntent().hasExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX")) {
            h hVar = h.get(getIntent().getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", -1));
            this.k = hVar;
            if (hVar == null) {
                finish();
                return;
            }
            int intExtra = getIntent().getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 0);
            this.q = intExtra;
            if (intExtra == 0) {
                if (this.k.getFullScreenEventsListener() != null) {
                    this.k.getFullScreenEventsListener().a();
                }
                finish();
                return;
            }
            if (getIntent().getBooleanExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", false)) {
                requestWindowFeature(1);
                getWindow().setFlags(1024, 1024);
            }
            if ((200 == this.q && !TJAdUnitConstants.String.HTML.equals(this.k.getMarkupType())) || (201 == this.q && !"inmobiJson".equals(this.k.getMarkupType()))) {
                if (this.k.getFullScreenEventsListener() != null) {
                    this.k.getFullScreenEventsListener().a();
                }
                finish();
                return;
            }
            try {
                this.k.setFullScreenActivityContext(this);
                c();
            } catch (Exception e2) {
                this.k.setFullScreenActivityContext(null);
                if (this.k.getFullScreenEventsListener() != null) {
                    this.k.getFullScreenEventsListener().a();
                }
                finish();
                fq.a().a(new gq(e2));
            }
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.a) {
            return;
        }
        this.s = true;
        es esVar = this.o;
        if (esVar != null) {
            esVar.pause();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        h hVar;
        bu buVar;
        h hVar2;
        if (this.a) {
            int i2 = this.p;
            if (100 == i2) {
                n nVar = this.l;
                if (nVar != null && nVar.getFullScreenEventsListener() != null) {
                    try {
                        this.l.getFullScreenEventsListener().b(this.l);
                        this.l.destroy();
                        this.l = null;
                    } catch (Exception unused) {
                    }
                }
            } else if (102 == i2 && (hVar2 = this.k) != null && hVar2.getFullScreenEventsListener() != null) {
                int i3 = this.q;
                if (200 == i3) {
                    try {
                        this.k.getFullScreenEventsListener().b(null);
                    } catch (Exception unused2) {
                        ha.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
                    }
                } else if (201 == i3) {
                    h hVar3 = this.k;
                    if (hVar3 instanceof l) {
                        et etVar = (et) ((l) hVar3).getVideoContainerView();
                        if (etVar != null) {
                            try {
                                this.k.getFullScreenEventsListener().b((bu) etVar.getVideoView().getTag());
                            } catch (Exception e2) {
                                ha.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
                                fq.a().a(new gq(e2));
                            }
                        }
                    } else if (hVar3 instanceof k) {
                        try {
                            hVar3.getFullScreenEventsListener().b(null);
                        } catch (Exception e3) {
                            ha.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
                            fq.a().a(new gq(e3));
                        }
                    }
                }
            }
            h hVar4 = this.k;
            if (hVar4 != null) {
                hVar4.destroy();
                this.k = null;
            }
        } else {
            int i4 = this.p;
            if (100 != i4 && 102 == i4 && (hVar = this.k) != null) {
                int i5 = this.q;
                if (200 == i5) {
                    n nVar2 = (n) hVar;
                    nVar2.setFullScreenActivityContext(null);
                    try {
                        nVar2.b();
                    } catch (Exception unused3) {
                        ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
                    }
                } else if (201 == i5) {
                    if (hVar instanceof l) {
                        l lVar = (l) hVar;
                        es esVar = this.o;
                        if (esVar != null && (buVar = (bu) esVar.getTag()) != null) {
                            if (1 == lVar.getPlacementType()) {
                                this.o.a();
                            }
                            if (this.k.getFullScreenEventsListener() != null) {
                                try {
                                    this.k.getFullScreenEventsListener().b(buVar);
                                } catch (Exception e4) {
                                    ha.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
                                    fq.a().a(new gq(e4));
                                }
                            }
                        }
                    } else if ((hVar instanceof k) && hVar.getFullScreenEventsListener() != null) {
                        try {
                            this.k.getFullScreenEventsListener().b(null);
                        } catch (Exception e5) {
                            ha.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
                            fq.a().a(new gq(e5));
                        }
                    }
                }
                a((Object) this.k);
                this.k.destroy();
                this.k = null;
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        n nVar = this.l;
        if (nVar == null || !"Resized".equals(nVar.d) || nVar.getResizeProperties() == null) {
            return;
        }
        nVar.g.a();
    }

    private void c() {
        et etVar;
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
        RelativeLayout relativeLayout = new RelativeLayout(getApplicationContext());
        relativeLayout.setId(WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
        float f2 = hj.a().c;
        if (TJAdUnitConstants.String.HTML.equals(this.k.getMarkupType())) {
            relativeLayout.setBackgroundColor(0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            int i2 = (int) (50.0f * f2);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i2, i2);
            layoutParams2.addRule(11);
            cc ccVar = new cc(this, f2, (byte) 0);
            this.m = ccVar;
            ccVar.setId(65532);
            this.m.setOnClickListener(new View.OnClickListener() { // from class: com.inmobi.ads.rendering.InMobiAdActivity.6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InMobiAdActivity.c(InMobiAdActivity.this);
                    try {
                        InMobiAdActivity.this.k.b();
                    } catch (Exception unused) {
                        String unused2 = InMobiAdActivity.g;
                        ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
                    }
                }
            });
            cc ccVar2 = new cc(this, f2, (byte) 1);
            this.n = ccVar2;
            ccVar2.setId(65531);
            this.n.setOnClickListener(new View.OnClickListener() { // from class: com.inmobi.ads.rendering.InMobiAdActivity.7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InMobiAdActivity.c(InMobiAdActivity.this);
                    try {
                        InMobiAdActivity.this.k.b();
                    } catch (Exception unused) {
                        String unused2 = InMobiAdActivity.g;
                        ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
                    }
                }
            });
            View viewC = this.k.getViewableAd().c();
            if (viewC != null) {
                ViewGroup viewGroup = (ViewGroup) viewC.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewC);
                }
                relativeLayout.addView(viewC, layoutParams);
                relativeLayout.addView(this.m, layoutParams2);
                relativeLayout.addView(this.n, layoutParams2);
                h hVar = this.k;
                ((n) hVar).b(((n) hVar).o);
                h hVar2 = this.k;
                ((n) hVar2).c(((n) hVar2).l);
            }
        } else if ("inmobiJson".equals(this.k.getMarkupType())) {
            byte placementType = this.k.getPlacementType();
            relativeLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            bl blVar = (bl) this.k.getDataModel();
            Point point = blVar.d.c.a;
            dd viewableAd = this.k.getViewableAd();
            View viewB = blVar.c ? viewableAd.b() : null;
            if (viewB == null) {
                viewB = viewableAd.a(null, relativeLayout, false);
            }
            h hVar3 = this.k;
            if ((hVar3 instanceof l) && (etVar = (et) hVar3.getVideoContainerView()) != null) {
                es videoView = etVar.getVideoView();
                this.o = videoView;
                videoView.requestFocus();
                bu buVar = (bu) this.o.getTag();
                if (buVar.y != null) {
                    buVar.a((bu) buVar.y);
                }
                if (placementType == 0) {
                    buVar.v.put("placementType", (byte) 0);
                } else {
                    buVar.v.put("placementType", (byte) 1);
                }
            }
            if (viewB != null) {
                relativeLayout.addView(viewB, new RelativeLayout.LayoutParams(point.x, point.y));
            }
            this.k.d();
        } else {
            if (this.k.getFullScreenEventsListener() != null) {
                this.k.getFullScreenEventsListener().a();
            }
            finish();
            return;
        }
        frameLayout.removeAllViews();
        frameLayout.addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (b.remove(Integer.valueOf(i2)) != null) {
            c.remove(Integer.valueOf(i2));
            this.a = true;
            finish();
        }
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        super.onMultiWindowModeChanged(z);
        if (z) {
            return;
        }
        n nVar = this.l;
        if (nVar != null) {
            nVar.setOrientationProperties(nVar.getOrientationProperties());
        }
        h hVar = this.k;
        if (hVar != null) {
            hVar.d();
        }
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        super.onMultiWindowModeChanged(z, configuration);
        onMultiWindowModeChanged(z);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        gx.c();
        e.remove(Integer.valueOf(i2));
        finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        int i2 = this.p;
        if (i2 != 102) {
            if (i2 == 100) {
                this.a = true;
                finish();
                return;
            }
            return;
        }
        h hVar = this.k;
        if (hVar == null || hVar.c()) {
            return;
        }
        if (200 == this.q) {
            n nVar = (n) this.k;
            if (nVar != null) {
                if (nVar.q != null) {
                    nVar.a(nVar.q, "broadcastEvent('backButtonPressed')");
                }
                if (nVar.p) {
                    return;
                }
                this.a = true;
                try {
                    nVar.b();
                    return;
                } catch (Exception unused) {
                    ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
                    return;
                }
            }
            return;
        }
        h hVar2 = this.k;
        if (hVar2 instanceof l) {
            l lVar = (l) hVar2;
            if (lVar == null || lVar.k().b) {
                return;
            }
            this.a = true;
            es esVar = this.o;
            if (esVar != null) {
                bu buVar = (bu) esVar.getTag();
                if (buVar != null) {
                    if (1 == lVar.getPlacementType()) {
                        this.o.a();
                    }
                    try {
                        if (((Boolean) buVar.v.get("isFullScreen")).booleanValue()) {
                            buVar.v.put("seekPosition", Integer.valueOf(this.o.getCurrentPosition()));
                            if (lVar.j || !((Boolean) buVar.v.get("didRequestFullScreen")).booleanValue()) {
                                return;
                            }
                            buVar.v.put("didRequestFullScreen", Boolean.FALSE);
                            if (buVar.y != null) {
                                buVar.y.v.put("didRequestFullScreen", Boolean.FALSE);
                            }
                            lVar.b();
                            buVar.v.put("isFullScreen", Boolean.FALSE);
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in closing video");
                        fq.a().a(new gq(e2));
                        return;
                    }
                }
                return;
            }
            finish();
            return;
        }
        if (hVar2 instanceof k) {
            k kVar = (k) hVar2;
            if (kVar == null) {
                finish();
            } else {
                if (kVar.k().b) {
                    return;
                }
                kVar.b();
            }
        }
    }
}
