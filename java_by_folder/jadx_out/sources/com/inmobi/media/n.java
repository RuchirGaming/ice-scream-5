package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.WavUtil;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJAdUnitConstants;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RenderView.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class n extends WebView implements h, in.a, j {
    private n B;
    private WeakReference<ViewGroup> C;
    private p D;
    private ez E;
    private boolean F;
    private ce G;
    private cl H;
    private ck I;
    private JSONObject J;
    private JSONObject K;
    private boolean L;
    private final Object M;
    private final Object N;
    private boolean O;
    private View P;
    private WebChromeClient.CustomViewCallback Q;
    private int R;
    private boolean S;
    private long T;
    private String U;
    private h V;
    private boolean W;
    private long aa;
    private Cdo ab;
    private Set<db> ac;
    private dd ad;
    private boolean ae;
    private boolean af;
    private boolean ag;
    private int ah;
    private int ai;
    private final o aj;
    private final h.a al;
    private final WebChromeClient am;
    public WeakReference<Activity> b;
    boolean c;
    public String d;
    public byte e;
    public cg f;
    public cj g;
    public ci h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public String q;
    public AtomicBoolean r;
    public boolean s;
    String t;
    public String u;
    public w v;
    public boolean w;
    public i x;
    public boolean y;
    public final av z;
    public static final p a = new p() { // from class: com.inmobi.media.n.1
        @Override // com.inmobi.media.p
        public final io c_() {
            return io.a();
        }
    };
    private static final String A = n.class.getSimpleName();
    private static final Cdo.a ak = new Cdo.a() { // from class: com.inmobi.media.n.3
        @Override // com.inmobi.media.Cdo.a
        public final boolean a(View view, View view2, int i, Object obj) {
            if (view2 == null || view2.getVisibility() != 0 || view == null || view.getParent() == null || !view2.isShown()) {
                return false;
            }
            n nVar = view2 instanceof n ? (n) view2 : null;
            if (nVar == null) {
                return false;
            }
            return nVar.a(i);
        }
    };

    @Override // com.inmobi.media.h
    public final Object getDataModel() {
        return null;
    }

    @Override // com.inmobi.media.h
    public final String getMarkupType() {
        return TJAdUnitConstants.String.HTML;
    }

    @Override // com.inmobi.media.h
    public final View getVideoContainerView() {
        return null;
    }

    static /* synthetic */ boolean d(n nVar) {
        nVar.s = false;
        return false;
    }

    public n(Context context, byte b, Set<db> set, String str) {
        super(context.getApplicationContext());
        this.c = false;
        this.d = "Default";
        this.j = true;
        this.k = true;
        this.l = false;
        this.L = true;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = null;
        this.r = new AtomicBoolean(false);
        this.M = new Object();
        this.N = new Object();
        this.O = true;
        this.R = -1;
        this.S = false;
        this.T = Long.MIN_VALUE;
        this.W = false;
        this.aa = -1L;
        this.ag = true;
        this.y = false;
        this.aj = new o();
        this.al = new h.a() { // from class: com.inmobi.media.n.5
            @Override // com.inmobi.media.h.a
            public final void a() {
                String unused = n.A;
                n.this.getListener().a();
            }

            @Override // com.inmobi.media.h.a
            public final void a(Object obj) {
                String unused = n.A;
                if (n.this.e == 0) {
                    if (n.this.B != null) {
                        n.this.B.setAndUpdateViewState("Expanded");
                    } else {
                        n.this.setAndUpdateViewState("Expanded");
                    }
                    n.d(n.this);
                }
                n.this.getListener().a_(n.this);
            }

            @Override // com.inmobi.media.h.a
            public final void b(Object obj) {
                String unused = n.A;
                if (n.this.e != 0) {
                    if ("Default".equals(n.this.d)) {
                        n.this.setAndUpdateViewState("Hidden");
                    }
                } else {
                    n.this.setAndUpdateViewState("Default");
                    if (n.this.B != null) {
                        n.this.B.setAndUpdateViewState("Default");
                    }
                }
                n.this.getListener().b_(n.this);
            }
        };
        this.am = new WebChromeClient() { // from class: com.inmobi.media.n.6
            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView webView, String str2, String str3, final JsResult jsResult) {
                String unused = n.A;
                if (!n.a(n.this, jsResult)) {
                    return true;
                }
                Activity fullScreenActivity = n.this.getFullScreenActivity();
                if (fullScreenActivity != null) {
                    new AlertDialog.Builder(fullScreenActivity).setMessage(str3).setTitle(str2).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.inmobi.media.n.6.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            jsResult.confirm();
                        }
                    }).setCancelable(false).create().show();
                    return true;
                }
                jsResult.cancel();
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsConfirm(WebView webView, String str2, String str3, final JsResult jsResult) {
                String unused = n.A;
                if (!n.a(n.this, jsResult)) {
                    return true;
                }
                Activity fullScreenActivity = n.this.getFullScreenActivity();
                if (fullScreenActivity != null) {
                    new AlertDialog.Builder(fullScreenActivity).setMessage(str3).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.inmobi.media.n.6.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            jsResult.confirm();
                        }
                    }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.inmobi.media.n.6.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            jsResult.cancel();
                        }
                    }).create().show();
                    return true;
                }
                jsResult.cancel();
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsPrompt(WebView webView, String str2, String str3, String str4, JsPromptResult jsPromptResult) {
                String unused = n.A;
                if (!n.a(n.this, jsPromptResult)) {
                    return true;
                }
                if (n.this.getFullScreenActivity() != null) {
                    return false;
                }
                jsPromptResult.cancel();
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                if (n.this.b == null || n.this.b.get() == null) {
                    return;
                }
                n.this.P = view;
                n.this.Q = customViewCallback;
                n.this.P.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.media.n.6.4
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return true;
                    }
                });
                FrameLayout frameLayout = (FrameLayout) ((Activity) n.this.b.get()).findViewById(R.id.content);
                n.this.P.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                frameLayout.addView(n.this.P, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
                n.this.P.requestFocus();
                View view2 = n.this.P;
                view2.setOnKeyListener(new View.OnKeyListener() { // from class: com.inmobi.media.n.6.5
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                        if (4 != keyEvent.getKeyCode() || keyEvent.getAction() != 0) {
                            return false;
                        }
                        String unused = n.A;
                        a();
                        return true;
                    }
                });
                view2.setFocusable(true);
                view2.setFocusableInTouchMode(true);
                view2.requestFocus();
            }

            @Override // android.webkit.WebChromeClient
            public final void onHideCustomView() {
                a();
                super.onHideCustomView();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a() {
                if (n.this.P == null) {
                    return;
                }
                if (n.this.Q != null) {
                    n.this.Q.onCustomViewHidden();
                    n.this.Q = null;
                }
                if (n.this.P == null || n.this.P.getParent() == null) {
                    return;
                }
                ((ViewGroup) n.this.P.getParent()).removeView(n.this.P);
                n.this.P = null;
            }

            @Override // android.webkit.WebChromeClient
            public final void onGeolocationPermissionsShowPrompt(final String str2, final GeolocationPermissions.Callback callback) {
                if (n.this.b != null && n.this.b.get() != null) {
                    new AlertDialog.Builder((Context) n.this.b.get()).setTitle("Location Permission").setMessage("Allow location access").setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.inmobi.media.n.6.7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            callback.invoke(str2, true, false);
                        }
                    }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.inmobi.media.n.6.6
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            callback.invoke(str2, false, false);
                        }
                    }).create().show();
                }
                super.onGeolocationPermissionsShowPrompt(str2, callback);
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                consoleMessage.message();
                consoleMessage.lineNumber();
                consoleMessage.sourceId();
                String unused = n.A;
                return true;
            }
        };
        this.z = new av() { // from class: com.inmobi.media.n.7
            @Override // com.inmobi.media.av
            public final void a(ak akVar, byte b2) {
                if (akVar.f == null || akVar.a.size() <= 0) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", akVar.a.get(0).d);
                    jSONObject.put(IronSourceConstants.EVENTS_ERROR_REASON, (int) akVar.a.get(0).l);
                } catch (JSONException unused) {
                }
                String str2 = "sendSaveContentResult(\"saveContent_" + akVar.g + "\", 'failed', \"" + jSONObject.toString().replace("\"", "\\\"") + "\");";
                String unused2 = n.A;
                n.this.a(akVar.f, str2);
            }

            @Override // com.inmobi.media.av
            public final void a(ak akVar) {
                if (akVar.f == null || akVar.a.size() <= 0) {
                    return;
                }
                String str2 = "sendSaveContentResult(\"saveContent_" + akVar.g + "\", 'success', \"" + akVar.a.get(0).k + "\");";
                String unused = n.A;
                n.this.a(akVar.f, str2);
            }
        };
        this.B = null;
        this.e = b;
        this.s = false;
        this.ac = set;
        this.u = str;
        setReferenceContainer(this);
        this.V = this;
        this.af = true;
    }

    public final void setAdPodHandler(i iVar) {
        this.x = iVar;
    }

    public final i getAdPodHandler() {
        return this.x;
    }

    public final void setAdSize(String str) {
        this.U = str;
        this.ai = hj.a(Integer.parseInt(str.split("x")[0]));
        this.ah = hj.a(Integer.parseInt(str.split("x")[1]));
    }

    public final void setIsPreload(boolean z) {
        this.w = z;
    }

    public final void setPlacementId(long j) {
        this.T = j;
    }

    public final void setImpressionId(String str) {
        this.u = str;
    }

    public final void setCreativeId(String str) {
        this.t = str;
    }

    public final void setAllowAutoRedirection(boolean z) {
        this.W = z;
    }

    public final void setBlobProvider(w wVar) {
        this.v = wVar;
    }

    public final String getImpressionId() {
        return this.u;
    }

    public final String getCreativeId() {
        return this.t;
    }

    public final long getPlacementId() {
        return this.T;
    }

    public final boolean getAllowAutoRedirection() {
        return this.W;
    }

    public final void setOriginalRenderView(n nVar) {
        this.B = nVar;
    }

    public final n getOriginalRenderView() {
        return this.B;
    }

    @Override // com.inmobi.media.h
    public final h.a getFullScreenEventsListener() {
        return this.al;
    }

    @Override // com.inmobi.media.h
    public final byte getPlacementType() {
        return this.e;
    }

    public final String getState() {
        return this.d;
    }

    public final Object getDefaultPositionMonitor() {
        return this.M;
    }

    public final Object getCurrentPositionMonitor() {
        return this.N;
    }

    public final void setShouldFireRenderBeacon(boolean z) {
        this.ag = z;
    }

    public final Context getContainerContext() {
        WeakReference<Activity> weakReference = this.b;
        if (weakReference != null && weakReference.get() != null) {
            return this.b.get();
        }
        return getContext();
    }

    public final void g() {
        int[] iArr = new int[2];
        this.J = new JSONObject();
        if (this.C == null) {
            this.C = new WeakReference<>((ViewGroup) getParent());
        }
        try {
            if (this.C.get() != null) {
                this.C.get().getLocationOnScreen(iArr);
                this.J.put("x", hj.b(iArr[0]));
                this.J.put("y", hj.b(iArr[1]));
                int iB = hj.b(this.C.get().getWidth());
                int iB2 = hj.b(this.C.get().getHeight());
                this.J.put("width", iB);
                this.J.put("height", iB2);
            } else {
                this.J.put("x", 0);
                this.J.put("y", 0);
                this.J.put("width", 0);
                this.J.put("height", 0);
            }
        } catch (JSONException unused) {
        }
        synchronized (this.M) {
            this.j = false;
            this.M.notifyAll();
        }
    }

    public final String getDefaultPosition() {
        JSONObject jSONObject = this.J;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    public final void h() {
        this.K = new JSONObject();
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        try {
            this.K.put("x", hj.b(iArr[0]));
            this.K.put("y", hj.b(iArr[1]));
            int iB = hj.b(getWidth());
            int iB2 = hj.b(getHeight());
            this.K.put("width", iB);
            this.K.put("height", iB2);
        } catch (JSONException unused) {
        }
        synchronized (this.N) {
            this.k = false;
            this.N.notifyAll();
        }
    }

    public final String getCurrentPosition() {
        JSONObject jSONObject = this.K;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    @Override // com.inmobi.media.h
    public final void setFullScreenActivityContext(Activity activity) {
        this.b = new WeakReference<>(activity);
        ck ckVar = this.I;
        if (ckVar != null) {
            setOrientationProperties(ckVar);
        }
    }

    public final Activity getFullScreenActivity() {
        WeakReference<Activity> weakReference = this.b;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final ez.g getRenderingConfig() {
        return this.E.rendering;
    }

    public final ez.e getMraidConfig() {
        return this.E.mraid;
    }

    @Override // android.webkit.WebView, android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == 0 || i2 == 0) {
            return;
        }
        e("window.mraidview.broadcastEvent('sizeChange'," + hj.b(i) + "," + hj.b(i2) + ");");
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        boolean z = i == 0;
        if (z && this.ab != null) {
            z = isShown() && a(getAdConfig().viewability.web.impressionMinPercentageViewed);
        }
        f(z);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.S = !z;
        Cdo cdo = this.ab;
        if (cdo != null) {
            if (z) {
                cdo.a(this, this, null, getAdConfig().viewability.web.impressionMinPercentageViewed);
                z = isShown() && a(getAdConfig().viewability.web.impressionMinPercentageViewed);
            } else {
                cdo.a((View) this);
            }
        }
        e(z);
    }

    @Override // android.view.View
    public final void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (i == 0) {
            e(false);
        } else {
            if (this.S) {
                return;
            }
            e(true);
        }
    }

    private void e(boolean z) {
        if (this.n == z) {
            return;
        }
        if (Build.VERSION.SDK_INT <= 23 || getFullScreenActivity() == null || !getFullScreenActivity().isInMultiWindowMode()) {
            f(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(boolean z) {
        if (this.n == z || this.s) {
            return;
        }
        this.n = z;
        if (z) {
            getListener().f(this);
        }
        g(this.n);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: com.inmobi.media.in.2.<init>(com.inmobi.media.in, java.util.TimerTask, long):void, class status: GENERATED_AND_UNLOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:309)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:224)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:93)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        /*
            r6 = this;
            super.onAttachedToWindow()
            boolean r0 = r6.isHardwareAccelerated()
            r6.F = r0
            com.inmobi.media.do r0 = r6.ab
            if (r0 == 0) goto L20
            r1 = 0
            com.inmobi.media.ez r2 = r6.getAdConfig()
            com.inmobi.media.ez$k r2 = r2.viewability
            com.inmobi.media.ez$l r2 = r2.web
            int r2 = r2.impressionMinPercentageViewed
            r0.a(r6, r6, r1, r2)
            com.inmobi.media.do r0 = r6.ab
            r0.d()
        L20:
            java.lang.ref.WeakReference<android.view.ViewGroup> r0 = r6.C
            if (r0 != 0) goto L31
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            android.view.ViewParent r1 = r6.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r0.<init>(r1)
            r6.C = r0
        L31:
            boolean r0 = r6.ag
            if (r0 == 0) goto L62
            boolean r0 = r6.ae
            if (r0 == 0) goto L62
            com.inmobi.media.in r0 = new com.inmobi.media.in
            r0.<init>(r6, r6)
            com.inmobi.media.p r1 = r6.getListener()
            com.inmobi.media.io r1 = r1.c_()
            int r1 = r1.b()
            long r1 = (long) r1
            com.inmobi.media.in$1 r3 = new com.inmobi.media.in$1
            r3.<init>()
            java.lang.ref.WeakReference<android.view.View> r4 = r0.a
            java.lang.Object r4 = r4.get()
            android.view.View r4 = (android.view.View) r4
            if (r4 == 0) goto L62
            com.inmobi.media.in$2 r5 = new com.inmobi.media.in$2
            r5.<init>()
            r4.post(r5)
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.n.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getAction();
        this.aa = SystemClock.elapsedRealtime();
        if (j()) {
            e("window.mraidview.onUserInteraction();");
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.aj.a();
        getMediaProcessor().b();
        getMediaProcessor().c();
        getMediaProcessor().e();
        Cdo cdo = this.ab;
        if (cdo != null) {
            cdo.f();
        }
        try {
            super.onDetachedFromWindow();
        } catch (IllegalArgumentException unused) {
        }
    }

    public final void a(p pVar, ez ezVar, boolean z, boolean z2) {
        int i;
        this.E = ezVar;
        if (this.e == 0 && this.U != null) {
            this.ab = new dh(ak, ezVar.viewability);
            this.ab.c = new Cdo.c() { // from class: com.inmobi.media.n.2
                @Override // com.inmobi.media.Cdo.c
                public final void a(List<View> list, List<View> list2) {
                    n nVar = n.this;
                    nVar.f(list.contains(nVar));
                }
            };
        }
        this.D = pVar;
        this.ae = z;
        this.C = new WeakReference<>((ViewGroup) getParent());
        this.ag = z2;
        if (getRenderingConfig() != null) {
            setBackgroundColor(getRenderingConfig().a());
        }
        if (getMraidConfig() != null) {
            final ch chVar = new ch(getMraidConfig().url, getMraidConfig().maxRetries, getMraidConfig().retryInterval, getMraidConfig().expiry);
            if (chVar.a != null) {
                chVar.b = new gh("GET", chVar.a);
                chVar.b.q = false;
                chVar.b.w = false;
                HashMap map = new HashMap();
                map.put("Accept-Encoding", "gzip");
                chVar.b.a(map);
                new Thread(new Runnable() { // from class: com.inmobi.media.ch.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        if (ch.a(ch.this)) {
                            int i2 = 0;
                            while (i2 <= ch.this.d) {
                                String unused = ch.c;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                gi giVarA = new gk(ch.this.b).a();
                                try {
                                    ic.a().a(ch.this.b.h());
                                    ic.a().b(giVarA.d());
                                    ic.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                } catch (Exception unused2) {
                                    String unused3 = ch.c;
                                }
                                Context contextC = gu.c();
                                if (giVarA.a()) {
                                    String unused4 = ch.c;
                                    i2++;
                                    if (i2 > ch.this.d) {
                                        return;
                                    }
                                    try {
                                        Thread.sleep(ch.this.e * 1000);
                                    } catch (InterruptedException unused5) {
                                        String unused6 = ch.c;
                                    }
                                } else if (contextC != null) {
                                    hd hdVar = new hd(contextC, "mraid_js_store");
                                    List<String> list = giVarA.c.get("Content-Encoding");
                                    if (list != null && list.get(0).equals("gzip")) {
                                        String unused7 = ch.c;
                                        byte[] bArrA = hb.a(giVarA.c());
                                        if (bArrA != null) {
                                            try {
                                                hdVar.b("mraid_js_string", new String(bArrA, C.UTF8_NAME));
                                                String unused8 = ch.c;
                                                return;
                                            } catch (UnsupportedEncodingException unused9) {
                                                String unused10 = ch.c;
                                                String unused11 = ch.c;
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    hdVar.b("mraid_js_string", giVarA.b());
                                    String unused12 = ch.c;
                                    return;
                                }
                            }
                        }
                    }
                }).start();
            }
        }
        if (Build.VERSION.SDK_INT >= 16) {
            setImportantForAccessibility(2);
        }
        setScrollable(false);
        if (Build.VERSION.SDK_INT >= 17) {
            getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        getSettings().setJavaScriptEnabled(true);
        getSettings().setGeolocationEnabled(true);
        o oVar = this.aj;
        if (this.e == 0) {
            i = this.E.rendering.bannerNetworkLoadsLimit;
        } else {
            i = this.E.rendering.otherNetworkLoadsLimit;
        }
        oVar.a = (short) i;
        setWebViewClient(this.aj);
        setWebChromeClient(this.am);
        addJavascriptInterface(new cd(this, this.e), "sdkController");
        this.f = new cg(this);
        this.g = new cj(this);
        this.h = new ci(this);
        this.G = new ce();
        this.H = new cl("top-right", Boolean.TRUE);
        this.I = new ck();
    }

    @Override // android.webkit.WebView, android.view.View
    protected final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        Cdo cdo = this.ab;
        if (cdo == null) {
            f(i == 0);
        } else if (i == 0) {
            cdo.a(view, this, null, getAdConfig().viewability.web.impressionMinPercentageViewed);
        } else {
            cdo.a((View) this);
            f(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i) {
        if (this.ah > 0 && this.ai > 0) {
            Rect rect = new Rect();
            if (!getGlobalVisibleRect(rect)) {
                return false;
            }
            long j = this.ah * this.ai;
            long jHeight = ((long) rect.height()) * ((long) rect.width());
            if (j > 0 && jHeight * 100 >= ((long) i) * j) {
                return true;
            }
        }
        return false;
    }

    public final void setScrollable(boolean z) {
        setScrollContainer(z);
        setVerticalScrollBarEnabled(z);
        setHorizontalScrollBarEnabled(z);
    }

    public final void setIsInAppBrowser(boolean z) {
        this.c = z;
    }

    @Override // com.inmobi.media.h
    public final boolean c() {
        return this.r.get();
    }

    public final void i() {
        super.destroy();
    }

    @Override // android.webkit.WebView, com.inmobi.media.h
    public final void destroy() {
        if (this.r.get()) {
            return;
        }
        if (!this.L) {
            this.L = true;
            return;
        }
        this.r.set(true);
        this.s = true;
        this.R = -1;
        removeJavascriptInterface("sdkController");
        WeakReference<Activity> weakReference = this.b;
        if (weakReference != null) {
            Activity activity = weakReference.get();
            if (activity != null) {
                activity.finish();
            }
            this.b.clear();
        }
        WeakReference<ViewGroup> weakReference2 = this.C;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        dd ddVar = this.ad;
        if (ddVar != null) {
            ddVar.d();
            this.ad.e();
        }
        this.D = null;
        this.x = null;
        this.V = null;
        ViewParent parent = getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this);
            removeAllViews();
        }
        ez.f fVar = this.E.viewability.omidConfig;
        if (this.af && fVar.omidEnabled && eb.a.a.a()) {
            final ev evVar = new ev(this, fVar.webViewRetainTime);
            new Handler().postDelayed(new Runnable() { // from class: com.inmobi.media.ey.1
                @Override // java.lang.Runnable
                public final void run() {
                    ey eyVar = ey.this;
                    eyVar.a(eyVar.a);
                    ey.this.a = null;
                }
            }, evVar.b);
        } else {
            super.destroy();
        }
    }

    @Override // com.inmobi.media.h
    public final void a(byte b, Map<String, String> map) {
        if (b != 2) {
            return;
        }
        e("inmobi.recordEvent(120,null);");
    }

    @Override // com.inmobi.media.h
    public final void d() {
        ck ckVar;
        if (getFullScreenActivity() == null || (ckVar = this.I) == null) {
            return;
        }
        setOrientationProperties(ckVar);
    }

    public final void setReferenceContainer(h hVar) {
        this.V = hVar;
    }

    public final h getReferenceContainer() {
        return this.V;
    }

    @Override // com.inmobi.media.h
    public final ez getAdConfig() {
        return this.E;
    }

    @Override // com.inmobi.media.h
    public final dd getViewableAd() {
        if (this.ad == null) {
            this.ad = new de(this);
            Set<db> set = this.ac;
            if (set != null) {
                for (db dbVar : set) {
                    try {
                        byte b = dbVar.a;
                        boolean z = true;
                        if (b == 1) {
                            this.ad = new dq(this, getContext(), this.ad, dbVar.b);
                        } else if (b == 3) {
                            du duVar = (du) dbVar.b.get("omidAdSession");
                            if (!dbVar.b.containsKey("deferred") || !((Boolean) dbVar.b.get("deferred")).booleanValue()) {
                                z = false;
                            }
                            String str = (String) dbVar.b.get("customReferenceData");
                            if (z) {
                                duVar.a(dy.a(this, str));
                            }
                            if (duVar != null) {
                                this.ad = new dy(this, this.ad, duVar);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return this.ad;
    }

    public final void b(String str) {
        this.s = false;
        if (this.r.get()) {
            return;
        }
        loadDataWithBaseURL("", str, "text/html", C.UTF8_NAME, null);
    }

    public final void c(String str) {
        this.s = false;
        if (this.r.get()) {
            return;
        }
        loadUrl(str);
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (this.r.get()) {
            return;
        }
        super.stopLoading();
    }

    public final void a(boolean z) {
        e("window.imraidview.broadcastEvent('adLoadSuccess'," + z + ");");
    }

    private void g(boolean z) {
        e("window.mraidview.broadcastEvent('viewableChange'," + z + ");");
    }

    public final void b(String str, String str2, String str3) {
        a(str, "broadcastEvent('error',\"" + str2 + "\", \"" + str3 + "\")");
    }

    public final void a(String str, String str2) {
        e(str + "." + str2);
    }

    public final void a(String str, Map<String, Object> map) {
        getListener().a(str, map);
    }

    public final void e(final String str) {
        new Handler(getContainerContext().getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: com.inmobi.media.n.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (n.this.r.get()) {
                        return;
                    }
                    String str2 = "javascript:try{" + str + "}catch(e){}";
                    String unused = n.A;
                    if (Build.VERSION.SDK_INT < 19) {
                        n.this.loadUrl(str2);
                    } else {
                        n.this.evaluateJavascript(str2, null);
                    }
                } catch (Exception unused2) {
                    String unused3 = n.A;
                }
            }
        });
    }

    public final void setUseCustomClose(boolean z) {
        this.l = z;
    }

    public final void setCloseRegionDisabled(boolean z) {
        this.o = z;
    }

    public final void setDisableBackButton(boolean z) {
        this.p = z;
    }

    public final void b(boolean z) {
        cc ccVar;
        setCloseRegionDisabled(z);
        View rootView = getRootView();
        if (rootView == null || (ccVar = (cc) rootView.findViewById(65531)) == null) {
            return;
        }
        ccVar.setVisibility(this.o ? 8 : 0);
    }

    public final void c(boolean z) {
        cc ccVar;
        setUseCustomClose(z);
        View rootView = getRootView();
        if (rootView == null || (ccVar = (cc) rootView.findViewById(65532)) == null) {
            return;
        }
        ccVar.setVisibility(this.l ? 8 : 0);
    }

    @Override // com.inmobi.media.h
    public final void b() {
        View rootView;
        ci ciVar = this.h;
        ViewGroup viewGroup = null;
        if (ciVar.b != null) {
            ciVar.b.a();
            ciVar.b = null;
        }
        if (!"Expanded".equals(this.d)) {
            if (!"Resized".equals(this.d)) {
                if ("Default".equals(this.d)) {
                    setAndUpdateViewState("Hidden");
                    ViewParent parent = getParent();
                    if (1 == this.e) {
                        n();
                    } else if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeAllViews();
                    }
                }
            } else if (!"Default".equals(this.d)) {
                this.s = true;
                cj cjVar = this.g;
                ViewGroup viewGroup2 = cjVar.a.getParent() instanceof ViewGroup ? (ViewGroup) cjVar.a.getParent() : null;
                View rootView2 = viewGroup2 == null ? null : viewGroup2.getRootView();
                View viewFindViewById = rootView2 == null ? null : rootView2.findViewById(WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                View rootView3 = cjVar.b == null ? null : cjVar.b.getRootView();
                View viewFindViewById2 = rootView3 == null ? null : rootView3.findViewById(65535);
                ViewGroup viewGroup3 = viewFindViewById2 == null ? null : (ViewGroup) viewFindViewById2.getParent();
                viewGroup = viewFindViewById != null ? (ViewGroup) viewFindViewById.getParent() : null;
                if (viewGroup != null) {
                    viewGroup.removeView(viewFindViewById);
                }
                if (viewGroup3 != null) {
                    viewGroup3.removeView(viewFindViewById2);
                }
                if (viewGroup2 != null) {
                    viewGroup2.removeView(cjVar.a);
                }
                if (cjVar.b != null) {
                    cjVar.b.addView(cjVar.a, cjVar.c, new RelativeLayout.LayoutParams(cjVar.b.getWidth(), cjVar.b.getHeight()));
                }
                cjVar.a.o();
                setAndUpdateViewState("Default");
                getListener().b_(this);
                this.s = false;
            }
        } else {
            if (!"Default".equals(this.d)) {
                this.s = true;
                cg cgVar = this.f;
                if (cgVar.a.getOriginalRenderView() == null && cgVar.c != null && (rootView = cgVar.c.getRootView()) != null) {
                    View viewFindViewById3 = rootView.findViewById(65535);
                    ((ViewGroup) cgVar.a.getParent()).removeView(cgVar.a);
                    if (viewFindViewById3 != null && (viewFindViewById3.getParent() instanceof ViewGroup)) {
                        viewGroup = (ViewGroup) viewFindViewById3.getParent();
                    }
                    if (viewGroup != null) {
                        viewGroup.removeView(viewFindViewById3);
                    }
                    cgVar.c.addView(cgVar.a, cgVar.d, new RelativeLayout.LayoutParams(cgVar.c.getWidth(), cgVar.c.getHeight()));
                    cgVar.a.o();
                }
                n();
                this.s = false;
            }
            this.L = false;
        }
        i iVar = this.x;
        if (iVar != null && this.n) {
            iVar.b(this);
        }
        this.aj.a();
        this.m = false;
    }

    private void n() {
        InMobiAdActivity.a((Object) this);
        Activity fullScreenActivity = getFullScreenActivity();
        if (fullScreenActivity == null) {
            if (this.e == 0) {
                setAndUpdateViewState("Default");
                n nVar = this.B;
                if (nVar != null) {
                    nVar.setAndUpdateViewState("Default");
                }
            } else if ("Default".equals(this.d)) {
                setAndUpdateViewState("Hidden");
            }
            getListener().b_(this);
            return;
        }
        ((InMobiAdActivity) fullScreenActivity).a = true;
        fullScreenActivity.finish();
        int i = this.R;
        if (i != -1) {
            fullScreenActivity.overridePendingTransition(0, i);
        }
    }

    public final void setExitAnimation(int i) {
        this.R = i;
    }

    private static String g(String str) {
        try {
            return URLEncoder.encode(str, C.UTF8_NAME);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    public final void a(String str, String str2, String str3, String str4) {
        while (true) {
            try {
                gy.b(getContainerContext(), str3);
                getListener().a_();
                a(str2, "broadcastEvent('" + str + "Successful','" + str3 + "');");
                return;
            } catch (ActivityNotFoundException unused) {
                b(str2, "Cannot resolve URI (" + g(str3) + ")", str);
                if (str4 == null) {
                    return;
                }
            } catch (URISyntaxException unused2) {
                b(str2, "Cannot resolve URI (" + g(str3) + ")", str);
                if (str4 == null) {
                    return;
                }
            } catch (Exception unused3) {
                b(str2, "Unexpected error", "openExternal");
                ha.a((byte) 1, A, "Could not open URL; SDK encountered an unexpected error");
                return;
            }
            str3 = str4;
            str4 = null;
        }
    }

    @Override // com.inmobi.media.h
    public final void a(String str) {
        if (gy.a(str)) {
            InMobiAdActivity.a(this);
            Intent intent = new Intent(getContainerContext(), (Class<?>) InMobiAdActivity.class);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", str);
            gu.a(getContainerContext(), intent);
        }
    }

    @Override // com.inmobi.media.h
    public final void e() {
        getListener().a_(this);
    }

    @Override // com.inmobi.media.h
    public final void f() {
        getListener().b_(this);
    }

    public final void c(String str, String str2, String str3) {
        if (str3 == null || (str3.startsWith("http") && !URLUtil.isValidUrl(str3))) {
            b(str2, "Invalid URL", str);
            return;
        }
        String strA = g.a(getContainerContext());
        try {
            try {
                boolean z = getAdConfig().cctEnabled;
                if (strA == null || !z) {
                    a(str3);
                } else {
                    new cb(str3, getContainerContext(), this).b();
                }
            } catch (URISyntaxException unused) {
            }
        } catch (Exception unused2) {
            gy.b(getContainerContext(), str3);
        }
        a(str2, "broadcastEvent('" + str + "Successful','" + str3 + "');");
    }

    public final void setRenderViewEventListener(p pVar) {
        this.D = pVar;
    }

    public final p getListener() {
        p pVar = this.D;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = a;
        this.D = pVar2;
        return pVar2;
    }

    public final String getViewState() {
        return this.d;
    }

    public final ci getMediaProcessor() {
        return this.h;
    }

    public final ce getExpandProperties() {
        return this.G;
    }

    public final cl getResizeProperties() {
        return this.H;
    }

    public final void setResizeProperties(cl clVar) {
        this.H = clVar;
    }

    public final void setAndUpdateViewState(String str) {
        this.d = str;
        e("window.mraidview.broadcastEvent('stateChange','" + str.toLowerCase(Locale.ENGLISH) + "');");
    }

    private void o() {
        setVisibility(0);
        requestLayout();
    }

    public final void setAdActiveFlag(boolean z) {
        this.m = z;
    }

    public final ck getOrientationProperties() {
        return this.I;
    }

    public final void setOrientationProperties(ck ckVar) {
        this.I = ckVar;
        WeakReference<Activity> weakReference = this.b;
        if (weakReference == null || weakReference.get() == null || ckVar.a) {
            return;
        }
        String str = ckVar.b;
        byte b = -1;
        int iHashCode = str.hashCode();
        boolean z = true;
        if (iHashCode != 729267099) {
            if (iHashCode == 1430647483 && str.equals("landscape")) {
                b = 0;
            }
        } else if (str.equals("portrait")) {
            b = 1;
        }
        if (b == 0) {
            if (hj.b() != 3 && hj.b() != 4) {
                z = false;
            }
            if (z) {
                if (3 == hj.b()) {
                    this.b.get().setRequestedOrientation(0);
                    return;
                } else {
                    this.b.get().setRequestedOrientation(8);
                    return;
                }
            }
            if (ckVar.c.equals("left")) {
                this.b.get().setRequestedOrientation(8);
                return;
            } else {
                if (ckVar.c.equals("right")) {
                    this.b.get().setRequestedOrientation(0);
                    return;
                }
                return;
            }
        }
        if (b == 1) {
            if (hj.b() == 2) {
                this.b.get().setRequestedOrientation(9);
                return;
            } else {
                this.b.get().setRequestedOrientation(1);
                return;
            }
        }
        if (hj.b() == 2) {
            this.b.get().setRequestedOrientation(9);
            return;
        }
        if (hj.b() == 4) {
            this.b.get().setRequestedOrientation(8);
        } else if (hj.b() == 3) {
            this.b.get().setRequestedOrientation(0);
        } else {
            this.b.get().setRequestedOrientation(1);
        }
    }

    public final String getMraidJsString() {
        String strB = new hd(getContext(), "mraid_js_store").b("mraid_js_string");
        return strB == null ? "var imIsObjValid=function(a){return\"undefined\"!=typeof a&&null!=a?!0:!1},EventListeners=function(a){this.event=a;this.count=0;var b=[];this.add=function(a){b.push(a);++this.count};this.remove=function(a){var e=!1,d=this;b=b.filter(function(b){if(b=b===a)--d.count,e=!0;return!b});return e};this.removeAll=function(){b=[];this.count=0};this.broadcast=function(a){b.forEach(function(e){try{e.apply({},a)}catch(d){}})};this.toString=function(){var c=[a,\":\"];b.forEach(function(a){c.push(\"|\",String(a),\"|\")});\nreturn c.join(\"\")}},InmobiObj=function(){this.listeners=[];this.addEventListener=function(a,b){try{if(imIsObjValid(b)&&imIsObjValid(a)){var c=this.listeners;c[a]||(c[a]=new EventListeners);c[a].add(b);\"micIntensityChange\"==a&&window.imraidview.startListeningMicIntensity();\"deviceMuted\"==a&&window.imraidview.startListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&window.imraidview.startListeningDeviceVolumeChange();\"volumeChange\"==a&&window.imraidview.startListeningVolumeChange();\"headphones\"==a&&\nwindow.imraidview.startListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&window.imraidview.startListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&window.imraidview.registerDownloaderCallbacks()}}catch(e){this.log(e)}};this.removeEventListener=function(a,b){if(imIsObjValid(a)){var c=this.listeners;imIsObjValid(c[a])&&(imIsObjValid(b)?c[a].remove(b):c[a].removeAll());\"micIntensityChange\"==a&&0==c[a].count&&window.imraidview.stopListeningMicIntensity();\"deviceMuted\"==a&&0==c[a].count&&\nwindow.imraidview.stopListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningDeviceVolumeChange();\"volumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningVolumeChange();\"headphones\"==a&&0==c[a].count&&window.imraidview.stopListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&0==c[a].count&&window.imraidview.stopListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&0==c[a].count&&window.imraidview.unregisterDownloaderCallbacks()}};\nthis.broadcastEvent=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)b[c]=arguments[c];c=b.shift();try{this.listeners[c]&&this.listeners[c].broadcast(b)}catch(e){}}};this.sendSaveContentResult=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)if(2==c){var e=arguments[c],e=JSON.parse(e);b[c]=e}else b[c]=arguments[c];e=b[1];\"success\"!=e&&(c=b[0].substring(b[0].indexOf(\"_\")+1),imraid.saveContentIDMap[c]&&delete imraid.saveContentIDMap[c]);\nwindow.imraid.broadcastEvent(b[0],b[1],b[2])}}},__im__iosNativeMessageHandler=void 0;window.webkit&&(window.webkit.messageHandlers&&window.webkit.messageHandlers.nativeMessageHandler)&&(__im__iosNativeMessageHandler=window.webkit.messageHandlers.nativeMessageHandler);\nvar __im__iosNativeCall={nativeCallInFlight:!1,nativeCallQueue:[],executeNativeCall:function(a){this.nativeCallInFlight?this.nativeCallQueue.push(a):(this.nativeCallInFlight=!0,imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=a)},nativeCallComplete:function(a){0==this.nativeCallQueue.length?this.nativeCallInFlight=!1:(a=this.nativeCallQueue.shift(),imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=\na)}},IOSNativeCall=function(){this.urlScheme=\"\";this.executeNativeCall=function(a){if(imIsObjValid(__im__iosNativeMessageHandler)){e={};e.command=a;e.scheme=this.urlScheme;for(var b={},c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b[arguments[c]]=\"\"+d);e.params=b}else for(var e=this.urlScheme+\"://\"+a,d,b=!0,c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b?(e+=\"?\",b=!1):e+=\"&\",e+=arguments[c]+\"=\"+escape(d));__im__iosNativeCall.executeNativeCall(e);return\"OK\"};this.nativeCallComplete=\nfunction(a){__im__iosNativeCall.nativeCallComplete(a);return\"OK\"};this.updateKV=function(a,b){this[a]=b;var c=this.broadcastMap[a];c&&this.broadcastEvent(c,b)}};\n(function(){var a=window.mraidview={};a.orientationProperties={allowOrientationChange:!0,forceOrientation:\"none\",direction:\"right\"};var b=[],c=!1;a.detectAndBlockFraud=function(e){a.isPossibleFraud()&&a.fireRedirectFraudBeacon(e);return!1};a.popupBlocked=function(e){a.firePopupBlockedBeacon(e)};a.zeroPad=function(a){var d=\"\";10>a&&(d+=\"0\");return d+a};a.supports=function(a){console.log(\"bridge: supports (MRAID)\");if(\"string\"!=typeof a)window.mraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\n\"supports\");else return\"false\"!=sdkController.supports(\"window.mraidview\",a)};a.useCustomClose=function(a){try{sdkController.useCustomClose(\"window.mraidview\",a)}catch(d){imraidview.showAlert(\"use CustomClose: \"+d)}};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};a.stackCommands=function(a,d){c?b.push(a):(eval(a),d&&(c=!0))};a.expand=function(a){try{\"undefined\"==typeof a&&(a=null),sdkController.expand(\"window.mraidview\",a)}catch(d){imraidview.showAlert(\"executeNativeExpand: \"+\nd+\", URL = \"+a)}};a.setExpandProperties=function(b){try{b?this.props=b:b=null;if(\"undefined\"!=typeof b.lockOrientation&&null!=b.lockOrientation&&\"undefined\"!=typeof b.orientation&&null!=b.orientation){var d={};d.allowOrientationChange=!b.lockOrientation;d.forceOrientation=b.orientation;a.setOrientationProperties(d)}sdkController.setExpandProperties(\"window.mraidview\",a.stringify(b))}catch(c){imraidview.showAlert(\"executeNativesetExpandProperties: \"+c+\", props = \"+b)}};a.getExpandProperties=function(){try{return eval(\"(\"+\nsdkController.getExpandProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getExpandProperties: \"+a)}};a.setOrientationProperties=function(b){try{b?(\"undefined\"!=typeof b.allowOrientationChange&&(a.orientationProperties.allowOrientationChange=b.allowOrientationChange),\"undefined\"!=typeof b.forceOrientation&&(a.orientationProperties.forceOrientation=b.forceOrientation)):b=null,sdkController.setOrientationProperties(\"window.mraidview\",a.stringify(a.orientationProperties))}catch(d){imraidview.showAlert(\"setOrientationProperties: \"+\nd+\", props = \"+b)}};a.getOrientationProperties=function(){return{forceOrientation:a.orientationProperties.forceOrientation,allowOrientationChange:a.orientationProperties.allowOrientationChange}};a.resizeProps=null;a.setResizeProperties=function(b){var d,c;try{d=parseInt(b.width);c=parseInt(b.height);if(isNaN(d)||isNaN(c)||1>d||1>c)throw\"Invalid\";b.width=d;b.height=c;a.resizeProps=b;sdkController.setResizeProperties(\"window.mraidview\",a.stringify(b))}catch(h){window.mraid.broadcastEvent(\"error\",\"Invalid properties.\",\n\"setResizeProperties\")}};a.getResizeProperties=function(){try{return eval(\"(\"+sdkController.getResizeProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getResizeProperties: \"+a)}};a.open=function(a){\"undefined\"==typeof a&&(a=null);try{sdkController.open(\"window.mraidview\",a)}catch(d){imraidview.showAlert(\"open: \"+d)}};a.getScreenSize=function(){try{return eval(\"(\"+sdkController.getScreenSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getScreenSize: \"+a)}};a.getMaxSize=\nfunction(){try{return eval(\"(\"+sdkController.getMaxSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getMaxSize: \"+a)}};a.getCurrentPosition=function(){try{return eval(\"(\"+sdkController.getCurrentPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getCurrentPosition: \"+a)}};a.getDefaultPosition=function(){try{return eval(\"(\"+sdkController.getDefaultPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getDefaultPosition: \"+a)}};a.getState=function(){try{return String(sdkController.getState(\"window.mraidview\"))}catch(a){imraidview.showAlert(\"getState: \"+\na)}};a.isViewable=function(){try{return sdkController.isViewable(\"window.mraidview\")}catch(a){imraidview.showAlert(\"isViewable: \"+a)}};a.getPlacementType=function(){return sdkController.getPlacementType(\"window.mraidview\")};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};\"function\"!=typeof String.prototype.startsWith&&(String.prototype.startsWith=function(a){return 0==this.indexOf(a)});a.playVideo=function(a){var d=\"\";null!=a&&(d=a);try{sdkController.playVideo(\"window.mraidview\",\nd)}catch(b){imraidview.showAlert(\"playVideo: \"+b)}};a.stringify=function(b){if(\"undefined\"===typeof JSON){var d=\"\",c;if(\"undefined\"==typeof b.length)return a.stringifyArg(b);for(c=0;c<b.length;c++)0<c&&(d+=\",\"),d+=a.stringifyArg(b[c]);return d+\"]\"}return JSON.stringify(b)};a.stringifyArg=function(a){var d,b,c;b=typeof a;d=\"\";if(\"number\"===b||\"boolean\"===b)d+=args;else if(a instanceof Array)d=d+\"[\"+a+\"]\";else if(a instanceof Object){b=!0;d+=\"{\";for(c in a)null!==a[c]&&(b||(d+=\",\"),d=d+'\"'+c+'\":',b=\ntypeof a[c],d=\"number\"===b||\"boolean\"===b?d+a[c]:\"function\"===typeof a[c]?d+'\"\"':a[c]instanceof Object?d+this.stringify(args[i][c]):d+'\"'+a[c]+'\"',b=!1);d+=\"}\"}else a=a.replace(/\\\\/g,\"\\\\\\\\\"),a=a.replace(/\"/g,'\\\\\"'),d=d+'\"'+a+'\"';imraidview.showAlert(\"json:\"+d);return d};getPID=function(a){var b=\"\";null!=a&&(\"undefined\"!=typeof a.id&&null!=a.id)&&(b=a.id);return b};a.resize=function(){if(null==a.resizeProps)window.mraid.broadcastEvent(\"error\",\"Valid resize dimensions must be provided before calling resize\",\n\"resize\");else try{sdkController.resize(\"window.mraidview\")}catch(b){imraidview.showAlert(\"resize called in bridge\")}};a.storePicture=function(b){console.log(\"bridge: storePicture\");if(\"string\"!=typeof b)window.mraid.broadcastEvent(\"error\",\"storePicture method expects url as string parameter\",\"storePicture\");else{if(a.supports(\"storePicture\"))return!window.confirm(\"Do you want to download the file?\")?(window.mraid.broadcastEvent(\"error\",\"Store picture on \"+b+\" was cancelled by user.\",\"storePicture\"),\n!1):sdkController.storePicture(\"window.mraidview\",b);window.mraid.broadcastEvent(\"error\",\"Store picture on \"+b+\" was cancelled because it is unsupported in this device/app.\",\"storePicture\")}};a.fireMediaTrackingEvent=function(a,b){};a.fireMediaErrorEvent=function(a,b){};a.fireMediaTimeUpdateEvent=function(a,b,c){};a.fireMediaCloseEvent=function(a,b,c){};a.fireMediaVolumeChangeEvent=function(a,b,c){};a.broadcastEvent=function(){window.mraid.broadcastEvent.apply(window.mraid,arguments)}})();\n(function(){var a=window.mraid=new InmobiObj,b=window.mraidview,c=!1;b.isAdShownToUser=!1;b.onUserInteraction=function(){c=!0};b.isPossibleFraud=function(){return a.supports(\"redirectFraudDetection\")&&(!b.isAdShownToUser||!c)};b.fireRedirectFraudBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var d={};d.trigger=a;d.isAdShown=b.isAdShownToUser.toString();inmobi.recordEvent(135,d)}};b.firePopupBlockedBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var b={};\nb.trigger=a;inmobi.recordEvent(136,b)}};window.onbeforeunload=function(){b.detectAndBlockFraud(\"redirect\")};a.addEventListener(\"viewableChange\",function(a){a&&!b.isAdShownToUser&&(b.isAdShownToUser=!0)});a.useCustomClose=b.useCustomClose;a.close=b.close;a.getExpandProperties=b.getExpandProperties;a.setExpandProperties=function(c){\"undefined\"!=typeof c&&(\"useCustomClose\"in c&&\"undefined\"!=typeof a.getState()&&\"expanded\"!=a.getState())&&a.useCustomClose(c.useCustomClose);b.setExpandProperties(c)};a.getResizeProperties=\nb.getResizeProperties;a.setResizeProperties=b.setResizeProperties;a.getOrientationProperties=b.getOrientationProperties;a.setOrientationProperties=b.setOrientationProperties;a.expand=b.expand;a.getMaxSize=b.getMaxSize;a.getState=b.getState;a.isViewable=b.isViewable;a.createCalendarEvent=function(a){window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"createCalendarEvent\")};a.open=function(c){b.detectAndBlockFraud(\"mraid.open\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\n\"open\"):b.open(c))};a.resize=b.resize;a.getVersion=function(){return\"2.0\"};a.getPlacementType=b.getPlacementType;a.playVideo=function(a){b.playVideo(a)};a.getScreenSize=b.getScreenSize;a.getCurrentPosition=b.getCurrentPosition;a.getDefaultPosition=b.getDefaultPosition;a.supports=function(a){return b.supports(a)};a.storePicture=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"storePicture\"):b.storePicture(c)}})();\n(function(){var a=window.imraidview={},b,c=!0;a.setOrientationProperties=function(b){try{b?(\"undefined\"!=typeof b.allowOrientationChange&&(mraidview.orientationProperties.allowOrientationChange=b.allowOrientationChange),\"undefined\"!=typeof b.forceOrientation&&(mraidview.orientationProperties.forceOrientation=b.forceOrientation),\"undefined\"!=typeof b.direction&&(mraidview.orientationProperties.direction=b.direction)):b=null,sdkController.setOrientationProperties(\"window.imraidview\",mraidview.stringify(mraidview.orientationProperties))}catch(c){a.showAlert(\"setOrientationProperties: \"+\nc+\", props = \"+b)}};a.getOrientationProperties=function(){return mraidview.orientationProperties};a.getWindowOrientation=function(){var a=window.orientation;0>a&&(a+=360);window.innerWidth!==this.previousWidth&&0==a&&window.innerWidth>window.innerHeight&&(a=90);return a};var e=function(){window.setTimeout(function(){if(c||a.getWindowOrientation()!==b)c=!1,b=a.getWindowOrientation(),sdkController.onOrientationChange(\"window.imraidview\"),imraid.broadcastEvent(\"orientationChange\",b)},200)};a.registerOrientationListener=\nfunction(){b=a.getWindowOrientation();window.addEventListener(\"resize\",e,!1);window.addEventListener(\"orientationchange\",e,!1)};a.unRegisterOrientationListener=function(){window.removeEventListener(\"resize\",e,!1);window.removeEventListener(\"orientationchange\",e,!1)};window.imraidview.registerOrientationListener();a.firePostStatusEvent=function(a){window.imraid.broadcastEvent(\"postStatus\",a)};a.fireMediaTrackingEvent=function(a,b){var c={};c.name=a;var f=\"inmobi_media_\"+a;\"undefined\"!=typeof b&&(null!=\nb&&\"\"!=b)&&(f=f+\"_\"+b);window.imraid.broadcastEvent(f,c)};a.fireMediaErrorEvent=function(a,b){var c={name:\"error\"};c.code=b;var f=\"inmobi_media_\"+c.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(f=f+\"_\"+a);window.imraid.broadcastEvent(f,c)};a.fireMediaTimeUpdateEvent=function(a,b,c){var f={name:\"timeupdate\",target:{}};f.target.currentTime=b;f.target.duration=c;b=\"inmobi_media_\"+f.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,f)};a.saveContent=function(a,\nb,c){window.imraid.addEventListener(\"saveContent_\"+a,c);sdkController.saveContent(\"window.imraidview\",a,b)};a.cancelSaveContent=function(a){sdkController.cancelSaveContent(\"window.imraidview\",a)};a.disableCloseRegion=function(a){sdkController.disableCloseRegion(\"window.imraidview\",a)};a.fireGalleryImageSelectedEvent=function(a,b,c){var f=new Image;f.src=\"data:image/jpeg;base64,\"+a;f.width=b;f.height=c;window.imraid.broadcastEvent(\"galleryImageSelected\",f)};a.fireCameraPictureCatpturedEvent=function(a,\nb,c){var f=new Image;f.src=\"data:image/jpeg;base64,\"+a;f.width=b;f.height=c;window.imraid.broadcastEvent(\"cameraPictureCaptured\",f)};a.fireMediaCloseEvent=function(a,b,c){var f={name:\"close\"};f.viaUserInteraction=b;f.target={};f.target.currentTime=c;b=\"inmobi_media_\"+f.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,f)};a.fireMediaVolumeChangeEvent=function(a,b,c){var f={name:\"volumechange\",target:{}};f.target.volume=b;f.target.muted=c;b=\"inmobi_media_\"+f.name;\n\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,f)};a.fireDeviceMuteChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceMuted\",a)};a.fireDeviceVolumeChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceVolumeChange\",a)};a.fireHeadphonePluggedEvent=function(a){window.imraid.broadcastEvent(\"headphones\",a)};a.showAlert=function(a){sdkController.showAlert(\"window.imraidview\",a)};a.openExternal=function(b,c){try{600<=getSdkVersionInt()?sdkController.openExternal(\"window.imraidview\",\nb,c):sdkController.openExternal(\"window.imraidview\",b)}catch(e){a.showAlert(\"openExternal: \"+e)}};a.log=function(b){try{sdkController.log(\"window.imraidview\",b)}catch(c){a.showAlert(\"log: \"+c)}};a.getPlatform=function(){return\"android\"};a.asyncPing=function(b){try{sdkController.asyncPing(\"window.imraidview\",b)}catch(c){a.showAlert(\"asyncPing: \"+c)}};a.startListeningDeviceMuteEvents=function(){sdkController.registerDeviceMuteEventListener(\"window.imraidview\")};a.stopListeningDeviceMuteEvents=function(){sdkController.unregisterDeviceMuteEventListener(\"window.imraidview\")};\na.startListeningDeviceVolumeChange=function(){sdkController.registerDeviceVolumeChangeEventListener(\"window.imraidview\")};a.stopListeningDeviceVolumeChange=function(){sdkController.unregisterDeviceVolumeChangeEventListener(\"window.imraidview\")};a.startListeningHeadphonePluggedEvents=function(){sdkController.registerHeadphonePluggedEventListener(\"window.imraidview\")};a.stopListeningHeadphonePluggedEvents=function(){sdkController.unregisterHeadphonePluggedEventListener(\"window.imraidview\")};getSdkVersionInt=\nfunction(){for(var b=a.getSdkVersion().split(\".\"),c=b.length,e=\"\",f=0;f<c;f++)e+=b[f];return parseInt(e)};a.getSdkVersion=function(){return window._im_imaiview.getSdkVersion()};a.supports=function(a){console.log(\"bridge: supports (IMRAID)\");if(\"string\"!=typeof a)window.imraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\"supports\");else return\"false\"!=sdkController.supports(\"window.imraidview\",a)};a.postToSocial=function(b,c,e,f){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\n\"postToSocial\");a.log(\"Method postToSocial not supported\")};a.incentCompleted=function(a){if(\"object\"!=typeof a||null==a)sdkController.incentCompleted(\"window.imraidview\",null);else try{sdkController.incentCompleted(\"window.imraidview\",JSON.stringify(a))}catch(b){sdkController.incentCompleted(\"window.imraidview\",null)}};a.getOrientation=function(){try{return String(sdkController.getOrientation(\"window.imraidview\"))}catch(b){a.showAlert(\"getOrientation: \"+b)}};a.acceptAction=function(b){try{sdkController.acceptAction(\"window.imraidview\",\nmraidview.stringify(b))}catch(c){a.showAlert(\"acceptAction: \"+c+\", params = \"+b)}};a.rejectAction=function(b){try{sdkController.rejectAction(\"window.imraidview\",mraidview.stringify(b))}catch(c){a.showAlert(\"rejectAction: \"+c+\", params = \"+b)}};a.updateToPassbook=function(b){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"updateToPassbook\");a.log(\"Method not supported\")};a.isDeviceMuted=function(){return\"false\"!=sdkController.isDeviceMuted(\"window.imraidview\")};a.getDeviceVolume=function(){return 603>=\ngetSdkVersionInt()?-1:sdkController.getDeviceVolume(\"window.imraidview\")};a.isHeadPhonesPlugged=function(){return\"false\"!=sdkController.isHeadphonePlugged(\"window.imraidview\")};a.sendSaveContentResult=function(){window.imraid.sendSaveContentResult.apply(window.imraid,arguments)};a.broadcastEvent=function(){window.imraid.broadcastEvent.apply(window.imraid,arguments)};a.disableBackButton=function(a){void 0==a||\"boolean\"!=typeof a?console.log(\"disableBackButton called with invalid params\"):sdkController.disableBackButton(\"window.imraidview\",\na)};a.isBackButtonDisabled=function(){return sdkController.isBackButtonDisabled(\"window.imraidview\")};a.startListeningForBackButtonPressedEvent=function(){sdkController.registerBackButtonPressedEventListener(\"window.imraidview\")};a.stopListeningForBackButtonPressedEvent=function(){sdkController.unregisterBackButtonPressedEventListener(\"window.imraidview\")};a.hideStatusBar=function(){};a.setOpaqueBackground=function(){};a.startDownloader=function(a,b,c){682<=getSdkVersionInt()&&sdkController.startDownloader(\"window.imraidview\",\na,b,c)};a.registerDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.registerDownloaderCallbacks(\"window.imraidview\")};a.unregisterDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.unregisterDownloaderCallbacks(\"window.imraidview\")};a.getDownloadProgress=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadProgress(\"window.imraidview\"):-1};a.getDownloadStatus=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadStatus(\"window.imraidview\"):\n-1};a.fireEvent=function(a){700<=getSdkVersionInt()&&(\"fireSkip\"===a?sdkController.fireSkip(\"window.imraidview\"):\"fireComplete\"===a?sdkController.fireComplete(\"window.imraidview\"):\"showEndCard\"===a&&sdkController.showEndCard(\"window.imraidview\"))};a.saveBlob=function(a){700<=getSdkVersionInt()&&sdkController.saveBlob(\"window.imraidview\",a)};a.getBlob=function(a,b){700<=getSdkVersionInt()&&sdkController.getBlob(a,b)};a.setCloseEndCardTracker=function(a){700<=getSdkVersionInt()&&sdkController.setCloseEndCardTracker(\"window.imraidview\",\na)};a.getRenderableAdIndexes=function(){try{if(913<=getSdkVersionInt())return sdkController.getRenderableAdIndexes(\"window.imraidview\")}catch(a){}return\"[]\"};a.getCurrentRenderingIndex=function(){try{if(913<=getSdkVersionInt())return sdkController.getCurrentRenderingIndex(\"window.imraidview\")}catch(a){}return-1};a.showAd=function(a){try{913<=getSdkVersionInt()&&sdkController.showAd(\"window.imraidview\",a)}catch(b){}};a.timeSinceShow=function(){try{if(913<=getSdkVersionInt())return sdkController.timeSinceShow(\"window.imraidview\")}catch(a){}return-1};\na.getShowTimeStamp=function(){try{if(913<=getSdkVersionInt())return sdkController.getShowTimeStamp(\"window.imraidview\")}catch(a){}return-1};a.closeAll=function(){try{913<=getSdkVersionInt()&&sdkController.closeAll(\"window.imraidview\")}catch(a){}};a.loadAd=function(a){try{913<=getSdkVersionInt()&&sdkController.loadAd(\"window.imraidview\",a)}catch(b){}};a.setAdContext=function(a){try{913<=getSdkVersionInt()&&sdkController.setAdContext(\"window.imraidview\",a)}catch(b){}};a.getAdContext=function(){try{if(913<=\ngetSdkVersionInt())return sdkController.getAdContext(\"window.imraidview\")}catch(a){}return\"\"}})();\n(function(){var a=window.imraid=new InmobiObj,b=window.imraidview;a.getOrientation=b.getOrientation;a.setOrientationProperties=b.setOrientationProperties;a.getOrientationProperties=b.getOrientationProperties;a.saveContentIDMap={};a.saveContent=function(c,e,d){var k=arguments.length,h,f=null;if(3>k){if(\"function\"===typeof arguments[k-1])h=arguments[k-1];else return;f={reason:1}}else a.saveContentIDMap[c]&&(h=arguments[2],f={reason:11,url:arguments[1]});\"function\"!==!h&&(f?(window.imraid.addEventListener(\"saveContent_failed_\"+\nc,h),window.imraid.sendSaveContentResult(\"saveContent_failed_\"+c,\"failed\",JSON.stringify(f))):(a.removeEventListener(\"saveContent_\"+c),a.saveContentIDMap[c]=!0,b.saveContent(c,e,d)))};a.cancelSaveContent=function(a){b.cancelSaveContent(a)};a.asyncPing=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"asyncPing\"):b.asyncPing(c)};a.disableCloseRegion=b.disableCloseRegion;a.getSdkVersion=b.getSdkVersion;a.log=function(c){\"undefined\"==typeof c?a.broadcastEvent(\"error\",\"message is required.\",\n\"log\"):\"string\"==typeof c?b.log(c):b.log(JSON.stringify(c))};a.getInMobiAIVersion=function(){return\"2.0\"};a.getVendorName=function(){return\"inmobi\"};a.openExternal=function(a,e){mraidview.detectAndBlockFraud(\"imraid.openExternal\")||b.openExternal(a,e)};a.updateToPassbook=function(c){mraidview.detectAndBlockFraud(\"imraid.updateToPassbook\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"updateToPassbook\"):b.updateToPassbook(c))};a.postToSocial=function(a,e,d,k){mraidview.detectAndBlockFraud(\"imraid.postToSocial\")||\nb.postToSocial(a,e,d,k)};a.getPlatform=b.getPlatform;a.incentCompleted=b.incentCompleted;a.loadSKStore=b.loadSKStore;a.showSKStore=function(a,e,d,k,h,f,g,l){mraidview.detectAndBlockFraud(\"imraid.showSKStore\")||b.showSKStore(a,e,d,k,h,f,g,l)};a.supports=function(a){return b.supports(a)};a.isDeviceMuted=function(){return!imIsObjValid(a.listeners.deviceMuted)?-1:b.isDeviceMuted()};a.isHeadPhonesPlugged=function(){return!imIsObjValid(a.listeners.headphones)?!1:b.isHeadPhonesPlugged()};a.getDeviceVolume=\nfunction(){return b.getDeviceVolume()};a.setDeviceVolume=function(a){b.setDeviceVolume(a)};a.hideStatusBar=function(){b.hideStatusBar()};a.setOpaqueBackground=function(){b.setOpaqueBackground()};a.getRenderableAdIndexes=b.getRenderableAdIndexes;a.getCurrentRenderingIndex=b.getCurrentRenderingIndex;a.showAd=b.showAd;a.timeSinceShow=b.timeSinceShow;a.closeAll=b.closeAll;a.loadAd=b.loadAd;a.setAdContext=b.setAdContext;a.getAdContext=b.getAdContext;a.getShowTimeStamp=b.getShowTimeStamp;a.disableBackButton=\nb.disableBackButton;a.isBackButtonDisabled=b.isBackButtonDisabled;a.startDownloader=b.startDownloader;a.getDownloadProgress=b.getDownloadProgress;a.getDownloadStatus=b.getDownloadStatus;a.fireEvent=b.fireEvent;a.saveBlob=b.saveBlob;a.getBlob=b.getBlob;a.setCloseEndCardTracker=b.setCloseEndCardTracker})();\n(function(){var a=window._im_imaiview={ios:{}};window.imaiview=a;a.broadcastEvent=function(){for(var a=Array(arguments.length),c=0;c<arguments.length;c++)a[c]=arguments[c];c=a.shift();try{window.mraid.broadcastEvent(c,a)}catch(e){}};a.getPlatform=function(){return\"android\"};a.getPlatformVersion=function(){return sdkController.getPlatformVersion(\"window.imaiview\")};a.log=function(a){sdkController.log(\"window.imaiview\",a)};a.openEmbedded=function(a){sdkController.openEmbedded(\"window.imaiview\",a)};\na.openExternal=function(a,c){600<=getSdkVersionInt()?sdkController.openExternal(\"window.imaiview\",a,c):sdkController.openExternal(\"window.imaiview\",a)};a.ping=function(a,c){sdkController.ping(\"window.imaiview\",a,c)};a.pingInWebView=function(a,c){sdkController.pingInWebView(\"window.imaiview\",a,c)};a.getSdkVersion=function(){try{var a=sdkController.getSdkVersion(\"window.imaiview\");if(\"string\"==typeof a&&null!=a)return a}catch(c){return\"3.7.0\"}};a.onUserInteraction=function(a){if(\"object\"!=typeof a||\nnull==a)sdkController.onUserInteraction(\"window.imaiview\",null);else try{sdkController.onUserInteraction(\"window.imaiview\",JSON.stringify(a))}catch(c){sdkController.onUserInteraction(\"window.imaiview\",null)}};a.fireAdReady=function(){sdkController.fireAdReady(\"window.imaiview\")};a.fireAdFailed=function(){sdkController.fireAdFailed(\"window.imaiview\")};a.broadcastEvent=function(){window.imai.broadcastEvent.apply(window.imai,arguments)}})();\n(function(){var a=window._im_imaiview;window._im_imai=new InmobiObj;window._im_imai.ios=new InmobiObj;var b=window._im_imai;window.imai=window._im_imai;b.matchString=function(a,b){if(\"string\"!=typeof a||null==a||null==b)return-1;var d=-1;try{d=a.indexOf(b)}catch(k){}return d};b.isHttpUrl=function(a){return\"string\"!=typeof a||null==a?!1:0==b.matchString(a,\"http://\")?!0:0==b.matchString(a,\"https://\")?!0:!1};b.appendTapParams=function(a,e,d){if(!imIsObjValid(e)||!imIsObjValid(d))return a;b.isHttpUrl(a)&&\n(a=-1==b.matchString(a,\"?\")?a+(\"?u-tap-o=\"+e+\",\"+d):a+(\"&u-tap-o=\"+e+\",\"+d));return a};b.performAdClick=function(a,e){e=e||event;if(imIsObjValid(a)){var d=a.clickConfig,k=a.landingConfig;if(!imIsObjValid(d)&&!imIsObjValid(k))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var h=null,f=null,g=null,l=null,n=null,m=null,q=null,p=null;if(imIsObjValid(e))try{l=e.changedTouches[0].pageX,n=e.changedTouches[0].pageY}catch(r){n=\nl=0}imIsObjValid(k)?imIsObjValid(d)?(m=k.url,q=k.fallbackUrl,p=k.urlType,h=d.url,f=d.pingWV,g=d.fr):(m=k.url,p=k.urlType):(m=d.url,p=d.urlType);d=b.getPlatform();try{if(\"boolean\"!=typeof g&&\"number\"!=typeof g||null==g)g=!0;if(0>g||1<g)g=!0;if(\"boolean\"!=typeof f&&\"number\"!=typeof f||null==f)f=!0;if(0>f||1<f)f=!0;if(\"number\"!=typeof p||null==p)p=0;h=b.appendTapParams(h,l,n);imIsObjValid(h)?!0==f?b.pingInWebView(h,g):b.ping(h,g):b.log(\"clickurl provided is null.\");if(imIsObjValid(m))switch(imIsObjValid(h)||\n(m=b.appendTapParams(m,l,n)),p){case 1:b.openEmbedded(m);break;case 2:\"ios\"==d?b.ios.openItunesProductView(m):this.broadcastEvent(\"error\",\"Cannot process openItunesProductView for os\"+d);break;default:b.openExternal(m,q)}else b.log(\"Landing url provided is null.\")}catch(s){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.performActionClick=function(a,e){e=e||event;if(imIsObjValid(a)){var d=a.clickConfig,k=a.landingConfig;\nif(!imIsObjValid(d)&&!imIsObjValid(k))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var h=null,f=null,g=null,l=null,n=null;if(imIsObjValid(e))try{l=e.changedTouches[0].pageX,n=e.changedTouches[0].pageY}catch(m){n=l=0}imIsObjValid(d)&&(h=d.url,f=d.pingWV,g=d.fr);try{if(\"boolean\"!=typeof g&&\"number\"!=typeof g||null==g)g=!0;if(0>g||1<g)g=!0;if(\"boolean\"!=typeof f&&\"number\"!=typeof f||null==f)f=\n!0;if(0>f||1<f)f=!0;h=b.appendTapParams(h,l,n);imIsObjValid(h)?!0==f?b.pingInWebView(h,g):b.ping(h,g):b.log(\"clickurl provided is null.\");b.onUserInteraction(k)}catch(q){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.getVersion=function(){return\"1.0\"};b.getPlatform=a.getPlatform;b.getPlatformVersion=a.getPlatformVersion;b.log=a.log;b.openEmbedded=function(b){mraidview.detectAndBlockFraud(\"imai.openEmbedded\")||a.openEmbedded(b)};\nb.openExternal=function(b,e){mraidview.detectAndBlockFraud(\"imai.openExternal\")||a.openExternal(b,e)};b.ping=a.ping;b.pingInWebView=a.pingInWebView;b.onUserInteraction=a.onUserInteraction;b.getSdkVersion=a.getSdkVersion;b.loadSKStore=a.loadSKStore;b.showSKStore=function(b){mraidview.detectAndBlockFraud(\"imai.showSKStore\")||a.showSKStore(b)};b.ios.openItunesProductView=function(b){mraidview.detectAndBlockFraud(\"imai.ios.openItunesProductView\")||a.ios.openItunesProductView(b)};b.fireAdReady=a.fireAdReady;\nb.fireAdFailed=a.fireAdFailed})();\n" : strB;
    }

    @Override // com.inmobi.media.h
    public final void a() {
        this.O = false;
        try {
            getClass().getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(this, 1, null);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    public final boolean f(String str) {
        byte b;
        switch (str) {
            case "playVideo":
                b = 1;
                break;
            case "inlineVideo":
                b = 3;
                break;
            case "html5video":
                b = 4;
                break;
            case "saveContent":
                b = 2;
                break;
            case "redirectFraudDetection":
                b = 0;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 1 || b == 2) {
            return true;
        }
        return (b == 3 || b == 4) && this.F && this.O;
    }

    public final boolean j() {
        ez.g renderingConfig = getRenderingConfig();
        if (renderingConfig == null) {
            return false;
        }
        return !renderingConfig.autoRedirectionEnforcement || this.W || ((this.aa > (-1L) ? 1 : (this.aa == (-1L) ? 0 : -1)) != 0 && ((SystemClock.elapsedRealtime() - this.aa) > renderingConfig.b() ? 1 : ((SystemClock.elapsedRealtime() - this.aa) == renderingConfig.b() ? 0 : -1)) < 0);
    }

    @Override // com.inmobi.media.j
    public final void a(String str, String str2, String str3) {
        a(str, str2 + "(" + str3 + ");");
    }

    public final void setCloseEndCardTracker(String str) {
        et etVar;
        bu buVar;
        h referenceContainer = getReferenceContainer();
        if (!(referenceContainer instanceof l) || (etVar = (et) ((l) referenceContainer).getVideoContainerView()) == null || (buVar = (bu) etVar.getVideoView().getTag()) == null || buVar.b() == null || buVar.b().f() == null) {
            return;
        }
        buVar.b().f().a(new bt(str, 0, "closeEndCard", null));
    }

    @Override // com.inmobi.media.in.a
    public final void k() {
        if (this.r.get()) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.n.8
            @Override // java.lang.Runnable
            public final void run() {
                n.this.getListener().f();
            }
        });
    }

    @Override // com.inmobi.media.in.a
    public final void l() {
        if (this.r.get()) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.n.9
            @Override // java.lang.Runnable
            public final void run() {
                n.this.getListener().g();
            }
        });
    }

    public final int getCurrentRenderingPodAdIndex() {
        i iVar = this.x;
        if (iVar != null) {
            return iVar.a(this);
        }
        return 0;
    }

    public final JSONArray getRenderableAdIndexes() {
        i iVar = this.x;
        if (iVar != null) {
            return iVar.c();
        }
        return new JSONArray();
    }

    public final long getShowTimeStamp() {
        i iVar = this.x;
        if (iVar != null) {
            return iVar.d();
        }
        return 0L;
    }

    public final void d(boolean z) {
        e("window.imraidview.broadcastEvent('adShowSuccess'," + z + ");");
    }

    public final void d(String str) {
        e("window.mraidview.fireRedirectFraudBeacon('" + str + "')");
        String str2 = this.U != null ? "banner" : "int";
        HashMap map = new HashMap();
        map.put("creativeId", this.t);
        map.put("trigger", str);
        map.put("impressionId", getImpressionId());
        map.put("adType", str2);
        a("BlockAutoRedirection", map);
    }

    public final void setExpandProperties(ce ceVar) {
        if (ceVar.b) {
            setUseCustomClose(ceVar.a);
        }
        this.G = ceVar;
    }

    static /* synthetic */ boolean a(n nVar, JsResult jsResult) {
        ez.g renderingConfig = nVar.getRenderingConfig();
        if (renderingConfig != null && renderingConfig.shouldRenderPopup) {
            return true;
        }
        jsResult.cancel();
        nVar.e("window.mraidview.popupBlocked('popupBlocked')");
        return false;
    }
}
