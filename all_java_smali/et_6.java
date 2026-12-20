package com.tapjoy.internal;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Build;
import com.tapjoy.FiveRocksIntegration;
import com.tapjoy.TJAdUnit;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TJAwardCurrencyListener;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJCurrency;
import com.tapjoy.TJEarnedCurrencyListener;
import com.tapjoy.TJEventOptimizer;
import com.tapjoy.TJGetCurrencyBalanceListener;
import com.tapjoy.TJInstallReferrer;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.TJPrivacyPolicy;
import com.tapjoy.TJSetUserIDListener;
import com.tapjoy.TJSpendCurrencyListener;
import com.tapjoy.TJVideoListener;
import com.tapjoy.TapjoyAppSettings;
import com.tapjoy.TapjoyCache;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConnectFlag;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.TapjoyException;
import com.tapjoy.TapjoyIntegrationException;
import com.tapjoy.TapjoyLog;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class et extends es {
    private boolean c = false;
    private String d = "";
    private TJCurrency e = null;
    private TapjoyCache f = null;

    @Override // com.tapjoy.internal.es
    public final String b() {
        return "12.8.1";
    }

    et() {
    }

    @Override // com.tapjoy.internal.es
    public final void a(boolean z) {
        TapjoyLog.setDebugEnabled(z);
    }

    @Override // com.tapjoy.internal.es
    public final boolean a(Context context, String str) {
        return a(context, str, (Hashtable<String, ?>) null, (TJConnectListener) null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030 A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0018, B:9:0x0020, B:11:0x0030, B:14:0x0035, B:16:0x003b, B:18:0x004b, B:21:0x0050, B:22:0x0053, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:30:0x007d, B:34:0x0088, B:35:0x008c, B:39:0x0096, B:41:0x00a8, B:45:0x00ae, B:47:0x00c0), top: B:53:0x0003, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0035 A[Catch: all -> 0x00c5, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0018, B:9:0x0020, B:11:0x0030, B:14:0x0035, B:16:0x003b, B:18:0x004b, B:21:0x0050, B:22:0x0053, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:30:0x007d, B:34:0x0088, B:35:0x008c, B:39:0x0096, B:41:0x00a8, B:45:0x00ae, B:47:0x00c0), top: B:53:0x0003, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x003b A[Catch: all -> 0x00c5, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0018, B:9:0x0020, B:11:0x0030, B:14:0x0035, B:16:0x003b, B:18:0x004b, B:21:0x0050, B:22:0x0053, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:30:0x007d, B:34:0x0088, B:35:0x008c, B:39:0x0096, B:41:0x00a8, B:45:0x00ae, B:47:0x00c0), top: B:53:0x0003, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x004b A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0018, B:9:0x0020, B:11:0x0030, B:14:0x0035, B:16:0x003b, B:18:0x004b, B:21:0x0050, B:22:0x0053, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:30:0x007d, B:34:0x0088, B:35:0x008c, B:39:0x0096, B:41:0x00a8, B:45:0x00ae, B:47:0x00c0), top: B:53:0x0003, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[Catch: all -> 0x00c5, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0018, B:9:0x0020, B:11:0x0030, B:14:0x0035, B:16:0x003b, B:18:0x004b, B:21:0x0050, B:22:0x0053, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:30:0x007d, B:34:0x0088, B:35:0x008c, B:39:0x0096, B:41:0x00a8, B:45:0x00ae, B:47:0x00c0), top: B:53:0x0003, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0067 A[Catch: all -> 0x00c5, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0018, B:9:0x0020, B:11:0x0030, B:14:0x0035, B:16:0x003b, B:18:0x004b, B:21:0x0050, B:22:0x0053, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:30:0x007d, B:34:0x0088, B:35:0x008c, B:39:0x0096, B:41:0x00a8, B:45:0x00ae, B:47:0x00c0), top: B:53:0x0003, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[Catch: all -> 0x00c5, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0018, B:9:0x0020, B:11:0x0030, B:14:0x0035, B:16:0x003b, B:18:0x004b, B:21:0x0050, B:22:0x0053, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:30:0x007d, B:34:0x0088, B:35:0x008c, B:39:0x0096, B:41:0x00a8, B:45:0x00ae, B:47:0x00c0), top: B:53:0x0003, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x008c A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0018, B:9:0x0020, B:11:0x0030, B:14:0x0035, B:16:0x003b, B:18:0x004b, B:21:0x0050, B:22:0x0053, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:30:0x007d, B:34:0x0088, B:35:0x008c, B:39:0x0096, B:41:0x00a8, B:45:0x00ae, B:47:0x00c0), top: B:53:0x0003, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0020 A[Catch: all -> 0x00c5, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0018, B:9:0x0020, B:11:0x0030, B:14:0x0035, B:16:0x003b, B:18:0x004b, B:21:0x0050, B:22:0x0053, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:30:0x007d, B:34:0x0088, B:35:0x008c, B:39:0x0096, B:41:0x00a8, B:45:0x00ae, B:47:0x00c0), top: B:53:0x0003, inners: #3 }] */
    @Override // com.tapjoy.internal.es
    public synchronized boolean a(final Context context, String str, Hashtable<String, ?> hashtable, final TJConnectListener tJConnectListener) {
        boolean z;
        String strValueOf;
        if (hashtable != null) {
            Object obj = hashtable.get(TapjoyConnectFlag.ENABLE_LOGGING);
            if (obj != null) {
                TapjoyLog.setDebugEnabled("true".equals(obj.toString()));
            }
            TapjoyConnectCore.setSDKType("event");
            z = false;
            if (context == null) {
                TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "The application context is NULL"));
                if (tJConnectListener != null) {
                    tJConnectListener.onConnectFailure();
                }
                return false;
            }
            if (js.c(str)) {
                TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "The SDK key is NULL. A valid SDK key is required to connect successfully to Tapjoy"));
                if (tJConnectListener != null) {
                    tJConnectListener.onConnectFailure();
                }
                return false;
            }
            FiveRocksIntegration.a();
            try {
                TapjoyAppSettings.init(context);
                TapjoyConnectCore.requestTapjoyConnect(context, str, hashtable, new TJConnectListener() { // from class: com.tapjoy.internal.et.1
                    @Override // com.tapjoy.TJConnectListener
                    public final void onConnectSuccess() {
                        et.this.e = new TJCurrency(context);
                        et.this.f = new TapjoyCache(context);
                        try {
                            TJEventOptimizer.init(context);
                            et.this.a = true;
                            TJConnectListener tJConnectListener2 = tJConnectListener;
                            if (tJConnectListener2 != null) {
                                tJConnectListener2.onConnectSuccess();
                            }
                        } catch (InterruptedException unused) {
                            onConnectFailure();
                        } catch (RuntimeException e) {
                            TapjoyLog.w("TapjoyAPI", e.getMessage());
                            onConnectFailure();
                        }
                    }

                    @Override // com.tapjoy.TJConnectListener
                    public final void onConnectFailure() {
                        TJConnectListener tJConnectListener2 = tJConnectListener;
                        if (tJConnectListener2 != null) {
                            tJConnectListener2.onConnectFailure();
                        }
                    }
                });
                this.c = true;
                if (Build.VERSION.SDK_INT < 14) {
                    TapjoyLog.i("TapjoyAPI", "Automatic session tracking is not available on this device.");
                } else {
                    if (hashtable != null && (strValueOf = String.valueOf(hashtable.get(TapjoyConnectFlag.DISABLE_AUTOMATIC_SESSION_TRACKING))) != null && strValueOf.equalsIgnoreCase("true")) {
                        z = true;
                    }
                    if (!z) {
                        fm.a(context);
                    } else {
                        TapjoyLog.i("TapjoyAPI", "Automatic session tracking is disabled.");
                    }
                }
                return true;
            } catch (TapjoyIntegrationException e) {
                TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, e.getMessage()));
                if (tJConnectListener != null) {
                    tJConnectListener.onConnectFailure();
                }
                return false;
            } catch (TapjoyException e2) {
                TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, e2.getMessage()));
                if (tJConnectListener != null) {
                    tJConnectListener.onConnectFailure();
                }
                return false;
            }
        }
        TapjoyConnectCore.setSDKType("event");
        z = false;
        if (context == null) {
            TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "The application context is NULL"));
            if (tJConnectListener != null) {
                tJConnectListener.onConnectFailure();
            }
            return false;
        }
        if (js.c(str)) {
            TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "The SDK key is NULL. A valid SDK key is required to connect successfully to Tapjoy"));
            if (tJConnectListener != null) {
                tJConnectListener.onConnectFailure();
            }
            return false;
        }
        FiveRocksIntegration.a();
        TapjoyAppSettings.init(context);
        TapjoyConnectCore.requestTapjoyConnect(context, str, hashtable, new TJConnectListener() { // from class: com.tapjoy.internal.et.1
            @Override // com.tapjoy.TJConnectListener
            public final void onConnectSuccess() {
                et.this.e = new TJCurrency(context);
                et.this.f = new TapjoyCache(context);
                try {
                    TJEventOptimizer.init(context);
                    et.this.a = true;
                    TJConnectListener tJConnectListener2 = tJConnectListener;
                    if (tJConnectListener2 != null) {
                        tJConnectListener2.onConnectSuccess();
                    }
                } catch (InterruptedException unused) {
                    onConnectFailure();
                } catch (RuntimeException e3) {
                    TapjoyLog.w("TapjoyAPI", e3.getMessage());
                    onConnectFailure();
                }
            }

            @Override // com.tapjoy.TJConnectListener
            public final void onConnectFailure() {
                TJConnectListener tJConnectListener2 = tJConnectListener;
                if (tJConnectListener2 != null) {
                    tJConnectListener2.onConnectFailure();
                }
            }
        });
        this.c = true;
        if (Build.VERSION.SDK_INT < 14) {
            TapjoyLog.i("TapjoyAPI", "Automatic session tracking is not available on this device.");
        } else {
            if (hashtable != null) {
                z = true;
            }
            if (!z) {
                fm.a(context);
            } else {
                TapjoyLog.i("TapjoyAPI", "Automatic session tracking is disabled.");
            }
        }
        return true;
        throw th;
    }

    @Override // com.tapjoy.internal.es
    public final synchronized boolean a(final Context context, String str, final TJConnectListener tJConnectListener) {
        TapjoyConnectCore.setSDKType("event");
        if (context == null) {
            TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "The application context is NULL"));
            if (tJConnectListener != null) {
                tJConnectListener.onConnectFailure();
            }
            return false;
        }
        if (js.c(str)) {
            TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "The limited SDK key is NULL. A valid limited SDK key is required to connect successfully to Tapjoy"));
            if (tJConnectListener != null) {
                tJConnectListener.onConnectFailure();
            }
            return false;
        }
        try {
            TapjoyConnectCore.requestLimitedTapjoyConnect(context, str, new TJConnectListener() { // from class: com.tapjoy.internal.et.2
                @Override // com.tapjoy.TJConnectListener
                public final void onConnectSuccess() {
                    et.this.f = new TapjoyCache(context);
                    et.this.b = true;
                    TJConnectListener tJConnectListener2 = tJConnectListener;
                    if (tJConnectListener2 != null) {
                        tJConnectListener2.onConnectSuccess();
                    }
                }

                @Override // com.tapjoy.TJConnectListener
                public final void onConnectFailure() {
                    TJConnectListener tJConnectListener2 = tJConnectListener;
                    if (tJConnectListener2 != null) {
                        tJConnectListener2.onConnectFailure();
                    }
                }
            });
            return true;
        } catch (TapjoyIntegrationException e) {
            TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, e.getMessage()));
            if (tJConnectListener != null) {
                tJConnectListener.onConnectFailure();
            }
            return false;
        } catch (TapjoyException e2) {
            TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, e2.getMessage()));
            if (tJConnectListener != null) {
                tJConnectListener.onConnectFailure();
            }
            return false;
        }
    }

    @Override // com.tapjoy.internal.es
    public final TJPlacement a(String str, TJPlacementListener tJPlacementListener) {
        return TJPlacementManager.a(str, "", "", tJPlacementListener);
    }

    @Override // com.tapjoy.internal.es
    public final TJPlacement b(String str, TJPlacementListener tJPlacementListener) {
        return TJPlacementManager.b(str, "", "", tJPlacementListener);
    }

    @Override // com.tapjoy.internal.es
    public final void a(Activity activity) {
        if (activity != null) {
            b.a(activity);
        } else {
            TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "Cannot set activity to NULL"));
        }
    }

    @Override // com.tapjoy.internal.es
    public final void a(float f) {
        if (l("setCurrencyMultiplier")) {
            TapjoyConnectCore.getInstance().setCurrencyMultiplier(f);
        }
    }

    @Override // com.tapjoy.internal.es
    public final float c() {
        if (l("getCurrencyMultiplier")) {
            return TapjoyConnectCore.getInstance().getCurrencyMultiplier();
        }
        return 1.0f;
    }

    @Override // com.tapjoy.internal.es
    public final void e(String str) {
        if (k("actionComplete")) {
            TapjoyConnectCore.getInstance().actionComplete(str);
        }
    }

    @Override // com.tapjoy.internal.es
    public final void a(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        if (this.e == null || !k("getCurrencyBalance")) {
            return;
        }
        this.e.getCurrencyBalance(tJGetCurrencyBalanceListener);
    }

    @Override // com.tapjoy.internal.es
    public final void a(int i, TJSpendCurrencyListener tJSpendCurrencyListener) {
        if (this.e == null || !k("spendCurrency")) {
            return;
        }
        this.e.spendCurrency(i, tJSpendCurrencyListener);
    }

    @Override // com.tapjoy.internal.es
    public final void a(int i, TJAwardCurrencyListener tJAwardCurrencyListener) {
        if (this.e == null || !k("awardCurrency")) {
            return;
        }
        this.e.awardCurrency(i, tJAwardCurrencyListener);
    }

    @Override // com.tapjoy.internal.es
    public final void a(TJEarnedCurrencyListener tJEarnedCurrencyListener) {
        if (this.e == null || !k("setEarnedCurrencyListener")) {
            return;
        }
        this.e.setEarnedCurrencyListener(tJEarnedCurrencyListener);
    }

    @Override // com.tapjoy.internal.es
    public final void a(TJVideoListener tJVideoListener) {
        if (l("setVideoListener")) {
            TJAdUnit.a = tJVideoListener;
        }
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, String str2, String str3, String str4) {
        gp.a(str, str2, str3, str4);
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, String str2) {
        gp.a(str, null, null, str2);
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str) {
        gp.a(null, str, null, null, 0L);
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, long j) {
        gp.a(null, str, null, null, j);
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, String str2, long j) {
        gp.a(str, str2, null, null, j);
    }

    @Override // com.tapjoy.internal.es
    public final void b(String str, String str2, String str3, String str4) {
        gp.a(str, str2, str3, str4, 0L);
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, String str2, String str3, String str4, long j) {
        gp.a(str, str2, str3, str4, j);
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, String str2, String str3, String str4, String str5, long j) {
        gp.a(str, str2, str3, str4, str5, j, null, 0L, null, 0L);
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, String str2, String str3, String str4, String str5, long j, String str6, long j2) {
        gp.a(str, str2, str3, str4, str5, j, str6, j2, null, 0L);
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, String str2, String str3, String str4, String str5, long j, String str6, long j2, String str7, long j3) {
        gp.a(str, str2, str3, str4, str5, j, str6, j2, str7, j3);
    }

    @Override // com.tapjoy.internal.es
    public final void d() {
        if (l("startSession")) {
            if (Build.VERSION.SDK_INT >= 14) {
                fm.a();
            }
            TapjoyConnectCore.getInstance().appResume();
            hb.a().f();
        }
    }

    @Override // com.tapjoy.internal.es
    public final void e() {
        if (l("endSession")) {
            if (Build.VERSION.SDK_INT >= 14) {
                fm.a();
            }
            hb.a().m = false;
            TapjoyConnectCore.getInstance().appPause();
            hb.a().g();
        }
    }

    @Override // com.tapjoy.internal.es
    public final void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 14) {
            fm.a();
        }
        hb.a().m = true;
        hb.a().a(activity);
    }

    @Override // com.tapjoy.internal.es
    public final void c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 14) {
            fm.a();
        }
        hb.a().b(activity);
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, TJSetUserIDListener tJSetUserIDListener) {
        if (!l("setUserID")) {
            if (tJSetUserIDListener != null) {
                tJSetUserIDListener.onSetUserIDFailure(this.d);
            }
        } else {
            TapjoyConnectCore.setUserID(str, tJSetUserIDListener);
            hb hbVarA = hb.a();
            if (hbVarA.d("setUserId")) {
                hbVarA.f.b(gw.a(str));
            }
        }
    }

    @Override // com.tapjoy.internal.es
    public final void j(String str) {
        TapjoyConnectCore.setCustomParameter(str);
    }

    @Override // com.tapjoy.internal.es
    public final String l() {
        return TapjoyConnectCore.getCustomParameter();
    }

    @Override // com.tapjoy.internal.es
    public final Set<String> f() {
        return hb.a().d();
    }

    @Override // com.tapjoy.internal.es
    public final void a(Set<String> set) {
        hb.a().a(set);
    }

    @Override // com.tapjoy.internal.es
    public final void g() {
        hb.a().a((Set<String>) null);
    }

    @Override // com.tapjoy.internal.es
    public final void c(String str) {
        if (js.c(str)) {
            return;
        }
        hb hbVarA = hb.a();
        Set<String> setD = hbVarA.d();
        if (setD.add(str)) {
            hbVarA.a(setD);
        }
    }

    @Override // com.tapjoy.internal.es
    public final void d(String str) {
        if (js.c(str)) {
            return;
        }
        hb hbVarA = hb.a();
        Set<String> setD = hbVarA.d();
        if (setD.remove(str)) {
            hbVarA.a(setD);
        }
    }

    @Override // com.tapjoy.internal.es
    public final boolean h() {
        hb hbVarA = hb.a();
        if (!hbVarA.d("isPushNotificationDisabled")) {
            return false;
        }
        boolean zF = hbVarA.f.f();
        gy.a("isPushNotificationDisabled = {}", Boolean.valueOf(zF));
        return zF;
    }

    @Override // com.tapjoy.internal.es
    public final void b(boolean z) {
        Object objValueOf;
        Object[] objArr;
        String strB;
        hb hbVarA = hb.a();
        if (hbVarA.d("setPushNotificationDisabled")) {
            boolean zA = hbVarA.f.a(z);
            char c = 0;
            String str = "setPushNotificationDisabled({}) called, but it is already {}";
            if (zA) {
                objArr = new Object[1];
                objValueOf = Boolean.valueOf(z);
                str = "setPushNotificationDisabled({}) called";
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[0] = Boolean.valueOf(z);
                objValueOf = z ? "disabled" : "enabled";
                objArr = objArr2;
                c = 1;
            }
            objArr[c] = objValueOf;
            gy.a(str, objArr);
            if (zA && hbVarA.j && !js.c(hbVarA.d)) {
                if (hbVarA.n != null) {
                    strB = null;
                } else {
                    hd hdVarA = hd.a(hbVarA.e);
                    strB = js.b(hdVarA.b.b(hdVarA.a));
                }
                hbVarA.a(strB);
            }
        }
    }

    @Override // com.tapjoy.internal.es
    public final boolean i() {
        return this.a;
    }

    @Override // com.tapjoy.internal.es
    public final boolean j() {
        return this.b;
    }

    @Override // com.tapjoy.internal.es
    public final String g(String str) {
        if (k("getSupportURL")) {
            return TapjoyConnectCore.getSupportURL(str);
        }
        return null;
    }

    @Override // com.tapjoy.internal.es
    public final String k() {
        return TapjoyConnectCore.getUserToken();
    }

    @Override // com.tapjoy.internal.es
    public final void i(String str) {
        hb.a().a(str);
    }

    @Override // com.tapjoy.internal.es
    public final void a(Context context, Map<String, String> map) {
        hb hbVarA = hb.a();
        if (hbVarA.e == null) {
            hbVarA.b(context);
        }
        hd.a(hbVarA.e);
        Context context2 = hbVarA.e;
        String str = map.get("fiverocks");
        if (str != null) {
            if (he.a(context2).f()) {
                hb.a(context2).b(str);
                return;
            }
            String str2 = map.get("title");
            String str3 = map.get(TJAdUnitConstants.String.MESSAGE);
            if (str3 != null) {
                String str4 = map.get("rich");
                String str5 = map.get("sound");
                String str6 = map.get("payload");
                String str7 = map.get("always");
                boolean z = "true".equals(str7) || Boolean.TRUE.equals(str7);
                String str8 = map.get("repeatable");
                boolean z2 = "true".equals(str8) || Boolean.TRUE.equals(str8);
                String str9 = map.get("placement");
                int iB = hd.b((Object) map.get("nid"));
                String str10 = map.get("channel_id");
                if (z || !hb.a(context2).e()) {
                    Notification notificationA = hd.a(context2, str, js.a(str2), str3, hd.a((Object) str4), hd.a((Object) str5), str6, str9, iB, str10);
                    if (hb.a(context2).a(context2, str, z2)) {
                        hd.a(context2, iB, notificationA);
                    }
                }
            }
        }
    }

    @Override // com.tapjoy.internal.es
    public final void a(Context context) throws TapjoyIntegrationException {
        hb hbVarA = hb.a();
        if (hbVarA.e == null) {
            hbVarA.b(context);
        }
        if (!hbVarA.c()) {
            throw new TapjoyIntegrationException("InstallReferrerClient APIs aren't available in your project. To use activateInstallReferrerClient() API,`com.android.installreferrer:installreferrer` dependency is required to your project level build.gradle file");
        }
        new TJInstallReferrer().init(context);
    }

    @Override // com.tapjoy.internal.es
    public final void b(Context context, String str) {
        hb hbVarA = hb.a();
        if (hbVarA.e == null) {
            hbVarA.b(context);
        }
        hb.a(hbVarA.e, str);
    }

    private boolean k(String str) {
        if (this.a) {
            return true;
        }
        TapjoyLog.w("TapjoyAPI", "Can not call " + str + " because Tapjoy SDK has not successfully connected.");
        return false;
    }

    private boolean l(String str) {
        if (this.c) {
            return true;
        }
        this.d = "Can not call " + str + " because Tapjoy SDK is not initialized.";
        TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, this.d));
        return false;
    }

    @Override // com.tapjoy.internal.es
    public final void c(boolean z) {
        gg.a().a(z);
    }

    @Override // com.tapjoy.internal.es
    public final void h(String str) {
        gg.a().a(str);
    }

    @Override // com.tapjoy.internal.es
    public final void d(boolean z) {
        gg.a().b(z);
    }

    @Override // com.tapjoy.internal.es
    public final TJPrivacyPolicy m() {
        return TJPrivacyPolicy.getInstance();
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, String str2, double d, String str3) {
        String strA;
        String strA2;
        hb hbVarA = hb.a();
        if (!hbVarA.c("trackPurchase") || (strA = gw.a(str, "trackPurchase", "productId")) == null || (strA2 = gw.a(str2, "trackPurchase", "currencyCode")) == null) {
            return;
        }
        if (strA2.length() != 3) {
            gy.a("trackPurchase", "currencyCode", "invalid currency code");
        } else {
            hbVarA.g.a(strA, strA2.toUpperCase(Locale.US), d, (String) null, (String) null, gw.b(str3));
            gy.a("trackPurchase called");
        }
    }

    @Override // com.tapjoy.internal.es
    public final void a(String str, String str2, String str3, String str4, Map<String, Long> map) {
        hb hbVarA = hb.a();
        if (!hbVarA.c("trackEvent") || js.c(str2)) {
            return;
        }
        LinkedHashMap linkedHashMapB = jw.b();
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    if (key instanceof String) {
                        String strA = gw.a(key, "trackEvent", "key in values map");
                        if (strA == null) {
                            return;
                        }
                        Long value = entry.getValue();
                        if (value instanceof Number) {
                            linkedHashMapB.put(strA, Long.valueOf(value.longValue()));
                        } else {
                            gy.a("trackEvent", "value in values map", "must be a long");
                            return;
                        }
                    }
                } else {
                    if (gy.a) {
                        w.a("Tapjoy", "{}: {} must not be null", "trackEvent", "key in values map");
                        return;
                    }
                    return;
                }
            }
        }
        hbVarA.g.a(str, str2, str3, str4, linkedHashMapB);
        gy.a("trackEvent category:{}, name:{}, p1:{}, p2:{}, values:{} called", str, str2, str3, str4, linkedHashMapB);
    }

    @Override // com.tapjoy.internal.es
    public final void a(int i) {
        hb hbVarA = hb.a();
        if (hbVarA.d("setUserLevel")) {
            gy.a("setUserLevel({}) called", Integer.valueOf(i));
            hbVarA.f.a(i >= 0 ? Integer.valueOf(i) : null);
        }
    }

    @Override // com.tapjoy.internal.es
    public final void b(int i) {
        hb hbVarA = hb.a();
        if (hbVarA.d("setUserFriendCount")) {
            gy.a("setUserFriendCount({}) called", Integer.valueOf(i));
            hbVarA.f.b(i >= 0 ? Integer.valueOf(i) : null);
        }
    }

    @Override // com.tapjoy.internal.es
    public final void b(String str) {
        hb hbVarA = hb.a();
        if (hbVarA.d("setAppDataVersion")) {
            hbVarA.f.a(gw.a(str));
        }
    }

    @Override // com.tapjoy.internal.es
    public final void a(int i, String str) {
        hb hbVarA = hb.a();
        if (hbVarA.d("setUserCohortVariable")) {
            boolean z = i > 0 && i <= 5;
            if (gy.a && !z) {
                gy.b("setCohortVariable: variableIndex is out of range");
            }
            if (z) {
                gy.a("setUserCohortVariable({}, {}) called", Integer.valueOf(i), str);
                hbVarA.f.a(i, gw.a(str));
            }
        }
    }

    @Override // com.tapjoy.internal.es
    public final void f(String str) {
        hb hbVarA = hb.a();
        gy.a("setGcmSender({}) called", str);
        hbVarA.d = js.a(str);
        hbVarA.b();
    }

    @Override // com.tapjoy.internal.es
    public final void a(GLSurfaceView gLSurfaceView) {
        hb.a();
        hb.a(gLSurfaceView);
    }
}
