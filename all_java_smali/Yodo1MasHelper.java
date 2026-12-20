package com.yodo1.mas.helper;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.ironsource.mediationsdk.utils.ServerResponseWrapper;
import com.tapjoy.TapjoyConstants;
import com.yodo1.mas.Yodo1Mas;
import com.yodo1.mas.analytics.Yodo1MasSensorHelper;
import com.yodo1.mas.error.Yodo1MasError;
import com.yodo1.mas.event.Yodo1MasAdEvent;
import com.yodo1.mas.helper.model.TestModeUtil;
import com.yodo1.mas.helper.model.Yodo1MasAdBuildConfig;
import com.yodo1.mas.helper.model.Yodo1MasInitConfig;
import com.yodo1.mas.helper.model.Yodo1MasInitData;
import com.yodo1.mas.helper.model.Yodo1MasInitMediationInfo;
import com.yodo1.mas.helper.model.Yodo1MasInitNetworkInfo;
import com.yodo1.mas.helper.model.Yodo1MasNetworkAdvert;
import com.yodo1.mas.helper.model.Yodo1MasNetworkConfig;
import com.yodo1.mas.helper.model.Yodo1MasNetworkMediation;
import com.yodo1.mas.helper.model.Yodo1MasNetworkPlacement;
import com.yodo1.mas.helper.model.Yodo1MasNetworkWaterfall;
import com.yodo1.mas.mediation.Yodo1MasAdapterBase;
import com.yodo1.sdk.kit.app.YAppUtils;
import com.yodo1.sensor.Yodo1Sensor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yodo1MasHelper {
    private static final String KEY_ADMO_ID = "YODO1_ADMOB_ID";
    private static final String KEY_APP_BUNDLE_ID = "YODO1_APP_BUNDLE_ID";
    private static final String KEY_APP_KEY = "YODO1_APP_KEY";
    private static final String KEY_APP_VERSION = "YODO1_APP_VERSION";
    private static final String KEY_CCPA_DO_NOT_SELL = "YODO1_CCPA_DO_NOT_SELL";
    private static final String KEY_COPPA_AGE_RESTRICTED = "YODO1_COPPA_AGE_RESTRICTED";
    private static final String KEY_GAID = "YODO1_GAID";
    private static final String KEY_GDPR_USER_CONSENT = "YODO1_GDPR_USER_CONSENT";
    private static final String KEY_INIT_MSG = "YODO1_INIT_MSG";
    private static final String KEY_INIT_STATUS = "YODO1_INIT_STATUS";
    private static final String KEY_INIT_TIME = "YODO1_INIT_TIME";
    private static final String KEY_SDK_TYPE = "YODO1_SDK_TYPE";
    private static final String KEY_SDK_VERSION = "YODO1_SDK_VERSION";
    private static final String KEY_TEST_DEVICE = "YODO1_TEST_DEVICE";
    private static final String KEY_TEST_MODE = "YODO1_TEST_MODE";
    private static final String KEY_USER_AGE = "YODO1_USER_AGE";
    private static final String TAG = "[Yodo1MasHelper]";
    private static Yodo1MasHelper helper;
    private Yodo1MasAdBuildConfig adBuildConfig;
    private Application application;
    private Yodo1Mas.BannerListener bannerListener;
    private BroadcastReceiver broadcastReceiver;
    private Activity currentActivity;
    private Yodo1MasAdapterBase currentAdapter;
    private Yodo1MasInitConfig initConfig;
    private Yodo1Mas.InterstitialListener interstitialListener;
    private JSONObject jsonObject;
    private Yodo1MasNetworkConfig networkConfig;
    private Yodo1Mas.RewardListener rewardListener;
    private SharedPreferences sharedPreferences;
    private boolean isGDPRUserConsent = true;
    private boolean isCOPPAAgeRestricted = false;
    private boolean isCCPADoNotSell = false;
    private boolean debug = false;
    boolean keepChecking = false;
    private final Map<String, Yodo1MasAdapterBase> mediationMap = new HashMap();
    private final Application.ActivityLifecycleCallbacks lifecycleCallback = new Application.ActivityLifecycleCallbacks() { // from class: com.yodo1.mas.helper.Yodo1MasHelper.1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity != Yodo1MasHelper.this.currentActivity) {
                return;
            }
            Iterator it = Yodo1MasHelper.this.mediationMap.values().iterator();
            while (it.hasNext()) {
                ((Yodo1MasAdapterBase) it.next()).onActivityCreate(activity, bundle);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (activity != Yodo1MasHelper.this.currentActivity) {
                return;
            }
            Iterator it = Yodo1MasHelper.this.mediationMap.values().iterator();
            while (it.hasNext()) {
                ((Yodo1MasAdapterBase) it.next()).onActivityStart(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (activity != Yodo1MasHelper.this.currentActivity) {
                return;
            }
            Iterator it = Yodo1MasHelper.this.mediationMap.values().iterator();
            while (it.hasNext()) {
                ((Yodo1MasAdapterBase) it.next()).onActivityResume(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (activity != Yodo1MasHelper.this.currentActivity) {
                return;
            }
            Iterator it = Yodo1MasHelper.this.mediationMap.values().iterator();
            while (it.hasNext()) {
                ((Yodo1MasAdapterBase) it.next()).onActivityPause(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (activity != Yodo1MasHelper.this.currentActivity) {
                return;
            }
            Iterator it = Yodo1MasHelper.this.mediationMap.values().iterator();
            while (it.hasNext()) {
                ((Yodo1MasAdapterBase) it.next()).onActivityStop(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity != Yodo1MasHelper.this.currentActivity) {
                return;
            }
            Iterator it = Yodo1MasHelper.this.mediationMap.values().iterator();
            while (it.hasNext()) {
                ((Yodo1MasAdapterBase) it.next()).onActivityDestroy(activity);
            }
            if (Yodo1MasHelper.this.broadcastReceiver != null && Yodo1MasHelper.this.currentActivity != null) {
                Yodo1MasHelper.this.currentActivity.unregisterReceiver(Yodo1MasHelper.this.broadcastReceiver);
            }
            if (Yodo1MasHelper.this.currentActivity == null || !Yodo1MasHelper.this.currentActivity.isDestroyed()) {
                return;
            }
            Yodo1MasHelper.this.currentActivity = null;
        }
    };
    private boolean isRequesting = false;
    private boolean isInit = false;
    private Map<String, Object> appInfo = new HashMap();

    public static String getSdkVersion() {
        return "4.3.0";
    }

    public void dismissSplashAdvert() {
    }

    public void showSplashAdvert(Activity activity) {
    }

    public static Yodo1MasHelper getInstance() {
        if (helper == null) {
            synchronized (Yodo1MasHelper.class) {
                if (helper == null) {
                    helper = new Yodo1MasHelper();
                }
            }
        }
        return helper;
    }

    private static String getAppVersion(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return TextUtils.isEmpty(str) ? "" : str;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    private Yodo1MasHelper() {
    }

    private SharedPreferences getSharedPreferences(Application application) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (application == null) {
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                application = (Application) cls.getMethod("getApplication", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, (Object[]) null), (Object[]) null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SharedPreferences sharedPreferences2 = application.getSharedPreferences("Yodo1Mas", 0);
        this.sharedPreferences = sharedPreferences2;
        return sharedPreferences2;
    }

    public void initSDK(final Activity activity, final String str, final Yodo1Mas.InitListener initListener) {
        if (this.currentActivity != null) {
            return;
        }
        this.currentActivity = activity;
        if (this.application == null) {
            this.application = activity.getApplication();
        }
        Yodo1MasAdBuildConfig yodo1MasAdBuildConfig = this.adBuildConfig;
        if (yodo1MasAdBuildConfig != null && yodo1MasAdBuildConfig.enableUserPrivacyDialog()) {
            String userAgreementUrl = this.adBuildConfig.getUserAgreementUrl();
            String privacyPolicyUrl = this.adBuildConfig.getPrivacyPolicyUrl();
            String userAge = getUserAge(activity);
            if (!TextUtils.isEmpty(userAge)) {
                Log.d(TAG, "Privacy compliance has been agreed, the player's age is " + userAge);
                initSDK_(activity, str, initListener);
                return;
            }
            Yodo1MasPrivacyDialogHelper.getInstance().showPrivacyDialog(activity, userAge, userAgreementUrl, privacyPolicyUrl, new Yodo1MasPrivacyDialogHelper.Yodo1MasPrivacyCallback() { // from class: com.yodo1.mas.helper.Yodo1MasHelper.2
                @Override // com.yodo1.mas.helper.Yodo1MasPrivacyDialogHelper.Yodo1MasPrivacyCallback
                public void onResult(int i) {
                    if (i > 0) {
                        Yodo1MasHelper.this.setUserAge(i + "");
                    }
                    boolean z = i < 13;
                    boolean z2 = i < 16;
                    Yodo1MasHelper.this.setCOPPA(z);
                    Yodo1MasHelper.this.setCCPA(z2);
                    Yodo1MasHelper.this.setGDPR(!z2);
                    Log.d(Yodo1MasHelper.TAG, "The player's age is " + i);
                    Yodo1MasHelper.this.initSDK_(activity, str, initListener);
                }
            });
            return;
        }
        initSDK_(activity, str, initListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initSDK_(Activity activity, String str, Yodo1Mas.InitListener initListener) {
        if (TextUtils.isEmpty(str)) {
            if (initListener != null) {
                initListener.onMasInitFailed(new Yodo1MasError(Yodo1MasError.CODE_APP_ID_ILLEGAL, "appKey is invalid"));
            }
        } else {
            this.isGDPRUserConsent = getSharedPreferences(this.application).getBoolean(KEY_GDPR_USER_CONSENT, true);
            this.isCOPPAAgeRestricted = getSharedPreferences(this.application).getBoolean(KEY_COPPA_AGE_RESTRICTED, false);
            this.isCCPADoNotSell = getSharedPreferences(this.application).getBoolean(KEY_CCPA_DO_NOT_SELL, false);
            Yodo1Sensor.initWithAppKey(activity, str);
            doInitInfo(activity, str, initListener);
        }
    }

    private void doInitInfo(final Activity activity, final String str, final Yodo1Mas.InitListener initListener) {
        new Thread(new Runnable() { // from class: com.yodo1.mas.helper.-$$Lambda$Yodo1MasHelper$dFHmN96ne-g19fSDejZ9VJFfDWc
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$doInitInfo$0$Yodo1MasHelper(activity, str, initListener);
            }
        }).start();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public /* synthetic */ void lambda$doInitInfo$0$Yodo1MasHelper(final Activity activity, final String str, final Yodo1Mas.InitListener initListener) {
        AdvertisingIdClient.Info advertisingId;
        String str2;
        if (this.appInfo.get(KEY_SDK_VERSION) == null) {
            String metedataStr = YAppUtils.getMetedataStr(activity.getApplicationContext(), "MAS_SDK_VERSION_NAME");
            if (TextUtils.isEmpty(metedataStr)) {
                metedataStr = getSdkVersion();
            }
            this.appInfo.put(KEY_SDK_VERSION, metedataStr);
        }
        if (this.appInfo.get(KEY_SDK_TYPE) == null) {
            String metedataStr2 = YAppUtils.getMetedataStr(activity.getApplicationContext(), "MAS_SDK_TYPE");
            if (!TextUtils.isEmpty(metedataStr2)) {
                byte b = -1;
                switch (metedataStr2.hashCode()) {
                    case -1081287735:
                        if (metedataStr2.equals("mas_gp")) {
                            b = 1;
                        }
                        break;
                    case 699200837:
                        if (metedataStr2.equals("mas_gp_full")) {
                            b = 0;
                        }
                        break;
                    case 699368292:
                        if (metedataStr2.equals("mas_gp_lite")) {
                            b = 3;
                        }
                        break;
                    case 1898666138:
                        if (metedataStr2.equals("mas_gp_family")) {
                            b = 2;
                        }
                        break;
                }
                if (b == 0) {
                    str2 = "Full";
                } else if (b == 1) {
                    str2 = "Standard";
                } else if (b != 2) {
                    str2 = b != 3 ? null : "Lite";
                } else {
                    str2 = "GooglePolicy";
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.appInfo.put(KEY_SDK_TYPE, str2);
                }
            }
        }
        if (this.appInfo.get(KEY_APP_KEY) == null) {
            this.appInfo.put(KEY_APP_KEY, str);
        }
        if (this.appInfo.get(KEY_APP_VERSION) == null) {
            this.appInfo.put(KEY_APP_VERSION, getAppVersion(activity));
        }
        if (this.appInfo.get(KEY_APP_BUNDLE_ID) == null) {
            this.appInfo.put(KEY_APP_BUNDLE_ID, activity.getPackageName());
        }
        if (this.appInfo.get(KEY_GAID) == null && (advertisingId = getAdvertisingId(activity)) != null) {
            this.appInfo.put(KEY_GAID, advertisingId.getId());
        }
        if (this.appInfo.get(KEY_ADMO_ID) == null) {
            String metedataStr3 = YAppUtils.getMetedataStr(activity.getApplicationContext(), "com.google.android.gms.ads.APPLICATION_ID");
            if (!TextUtils.isEmpty(metedataStr3)) {
                this.appInfo.put(KEY_ADMO_ID, metedataStr3);
            }
        }
        doInit(activity, str, initListener);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.yodo1.mas.helper.Yodo1MasHelper.3
            @Override // java.lang.Runnable
            public void run() {
                Yodo1MasHelper.this.registerReceiver(activity, str, initListener);
            }
        }, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerReceiver(final Activity activity, final String str, final Yodo1Mas.InitListener initListener) {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.yodo1.mas.helper.Yodo1MasHelper.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (Yodo1MasHelper.this.isInit) {
                    return;
                }
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if ((activeNetworkInfo != null && activeNetworkInfo.isConnected()) && !Yodo1MasHelper.this.isRequesting) {
                    Yodo1MasHelper.this.doInit(activity, str, initListener);
                }
            }
        };
        this.broadcastReceiver = broadcastReceiver;
        activity.registerReceiver(broadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        activity.getApplication().unregisterActivityLifecycleCallbacks(this.lifecycleCallback);
        activity.getApplication().registerActivityLifecycleCallbacks(this.lifecycleCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doInit(Activity activity, String str, Yodo1Mas.InitListener initListener) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) activity.getSystemService("connectivity")).getActiveNetworkInfo();
        boolean z = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        if (this.isInit || !z || this.isRequesting) {
            if (!this.isInit || initListener == null) {
                return;
            }
            initListener.onMasInitSuccessful();
            return;
        }
        ApplicationInfo applicationInfo = null;
        try {
            applicationInfo = activity.getPackageManager().getApplicationInfo(activity.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        boolean z2 = applicationInfo != null && applicationInfo.metaData.getBoolean("com.yodo1.mas.DEBUG", false);
        boolean z3 = applicationInfo != null && applicationInfo.metaData.getBoolean("com.yodo1.mas.Config", false);
        this.isRequesting = true;
        StringBuilder sb = new StringBuilder();
        if (z2) {
            String string = applicationInfo.metaData.getString("com.yodo1.mas.API");
            if (TextUtils.isEmpty(string)) {
                sb.append("https://sdk.mas.yodo1.me/v1/init/");
            } else {
                sb.append(string);
            }
        } else {
            sb.append("https://sdk.mas.yodo1.com/v1/init/");
        }
        sb.append(str);
        if (z2) {
            sb.append("?country=");
            sb.append(Locale.getDefault().getCountry());
        }
        String string2 = this.appInfo.get(KEY_SDK_VERSION) != null ? this.appInfo.get(KEY_SDK_VERSION).toString() : getSdkVersion();
        String string3 = this.appInfo.get(KEY_APP_VERSION) != null ? this.appInfo.get(KEY_APP_VERSION).toString() : getAppVersion(activity);
        String string4 = this.appInfo.get(KEY_APP_BUNDLE_ID) != null ? this.appInfo.get(KEY_APP_BUNDLE_ID).toString() : activity.getPackageName();
        Headers.Builder builder = new Headers.Builder();
        builder.add("sdk-version", string2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_version", string2);
            jSONObject.put(TapjoyConstants.TJC_APP_VERSION_NAME, string3);
            if (this.appInfo.get(KEY_GAID) != null) {
                jSONObject.put("gaid", this.appInfo.get(KEY_GAID));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), jSONObject.toString());
        OkHttpClient okHttpClient = new OkHttpClient();
        trackInitStart();
        Request.Builder builder2 = new Request.Builder();
        builder2.url(sb.toString());
        builder2.headers(builder.build());
        builder2.post(requestBodyCreate);
        okHttpClient.newCall(builder2.build()).enqueue(new AnonymousClass5(initListener, activity, z2, z3, string4));
    }

    /* JADX INFO: renamed from: com.yodo1.mas.helper.Yodo1MasHelper$5, reason: invalid class name */
    class AnonymousClass5 implements Callback {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ Yodo1Mas.InitListener val$callback;
        final /* synthetic */ boolean val$debug;
        final /* synthetic */ boolean val$debugConfig;
        final /* synthetic */ String val$packageName;

        AnonymousClass5(Yodo1Mas.InitListener initListener, Activity activity, boolean z, boolean z2, String str) {
            this.val$callback = initListener;
            this.val$activity = activity;
            this.val$debug = z;
            this.val$debugConfig = z2;
            this.val$packageName = str;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            Yodo1MasHelper.this.trackInitEnd(false);
            Yodo1MasHelper.this.isRequesting = false;
            if (this.val$callback != null) {
                final Yodo1MasError yodo1MasError = new Yodo1MasError(Yodo1MasError.CODE_CONFIG_NETWORK, iOException.getMessage());
                Activity activity = this.val$activity;
                final Yodo1Mas.InitListener initListener = this.val$callback;
                activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.helper.-$$Lambda$Yodo1MasHelper$5$-iAx_MuOWusCJj_hNsmlBvb0xME
                    @Override // java.lang.Runnable
                    public final void run() {
                        initListener.onMasInitFailed(yodo1MasError);
                    }
                });
            }
            Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_STATUS, false);
            Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_MSG, "Init failed (Error Code: " + Yodo1MasError.CODE_CONFIG_NETWORK + "," + iOException.getLocalizedMessage() + ")");
            Yodo1MasHelper.this.printInitLog();
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            String strString;
            String str;
            try {
                Log.d(Yodo1MasHelper.TAG, "onResponse: code:" + response.code());
            } catch (Exception e) {
                e.printStackTrace();
            }
            Yodo1MasHelper.this.trackInitEnd(true);
            if (response.code() == 200) {
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    if (this.val$debug && this.val$debugConfig) {
                        StringBuilder sb = new StringBuilder();
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.val$activity.getAssets().open("Yodo1MasConfig.json")));
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                } else {
                                    sb.append(line);
                                }
                            }
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            strString = sb.toString();
                        } else {
                            strString = responseBodyBody.string();
                        }
                    } else {
                        strString = responseBodyBody.string();
                    }
                    Yodo1MasInitData yodo1MasInitData = (Yodo1MasInitData) new Gson().fromJson(strString, new TypeToken<Yodo1MasInitData>() { // from class: com.yodo1.mas.helper.Yodo1MasHelper.5.1
                    }.getType());
                    if (yodo1MasInitData != null && yodo1MasInitData.init_config != null && yodo1MasInitData.ad_network_config != null) {
                        Log.d(Yodo1MasHelper.TAG, "get config successful - " + new Gson().toJson(yodo1MasInitData));
                        if ("null".equals(yodo1MasInitData.bundle_id) || (str = this.val$packageName) == null || str.equals(yodo1MasInitData.bundle_id)) {
                            Yodo1MasHelper.this.initConfig = yodo1MasInitData.init_config;
                            Yodo1MasHelper.this.networkConfig = yodo1MasInitData.ad_network_config;
                            if (yodo1MasInitData.test_mode.intValue() != 1) {
                                Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_TEST_MODE, "Off");
                                Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_TEST_DEVICE, "Off");
                            } else {
                                TestModeUtil.dealWithTestModel(yodo1MasInitData);
                                Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_TEST_MODE, "On");
                                Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_TEST_DEVICE, "On");
                            }
                            Yodo1MasHelper.this.doInitAdapter(this.val$activity);
                            Yodo1MasHelper.this.isInit = true;
                            Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_STATUS, true);
                            Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_MSG, "Init successfully (AppKey & Bundle ID Verified)");
                            final Yodo1Mas.InitListener initListener = this.val$callback;
                            if (initListener != null) {
                                Activity activity = this.val$activity;
                                initListener.getClass();
                                activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.helper.-$$Lambda$0Ot55OmVWnMW-BbROEcjDYDQhjY
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        initListener.onMasInitSuccessful();
                                    }
                                });
                            }
                        } else {
                            Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_STATUS, false);
                            Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_MSG, "Init failed (Error Code: -400001,AppKey Bundle ID AdMob ID not match please check your app profile)");
                            if (this.val$callback != null) {
                                final Yodo1MasError yodo1MasError = new Yodo1MasError(Yodo1MasError.CODE_APP_ID_UNVERIFIED, "Init failed (Error Code: -400001,AppKey Bundle ID AdMob ID not match please check your app profile)");
                                Activity activity2 = this.val$activity;
                                final Yodo1Mas.InitListener initListener2 = this.val$callback;
                                activity2.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.helper.-$$Lambda$Yodo1MasHelper$5$2pZ7sCyXDe8prhuC3_l9AhO1lSs
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        initListener2.onMasInitFailed(yodo1MasError);
                                    }
                                });
                            }
                        }
                    } else {
                        if (this.val$callback != null) {
                            final Yodo1MasError yodo1MasError2 = new Yodo1MasError(Yodo1MasError.CODE_CONFIG_GET, "get config failed");
                            Activity activity3 = this.val$activity;
                            final Yodo1Mas.InitListener initListener3 = this.val$callback;
                            activity3.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.helper.-$$Lambda$Yodo1MasHelper$5$6NlHF-XC_1V1slNO794IlePlLag
                                @Override // java.lang.Runnable
                                public final void run() {
                                    initListener3.onMasInitFailed(yodo1MasError2);
                                }
                            });
                        }
                        Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_STATUS, false);
                        Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_MSG, "Init failed (Error Code: -100501,config is null");
                    }
                } else {
                    if (this.val$callback != null) {
                        final Yodo1MasError yodo1MasError3 = new Yodo1MasError(Yodo1MasError.CODE_CONFIG_GET, "get config failed, body is null");
                        Activity activity4 = this.val$activity;
                        final Yodo1Mas.InitListener initListener4 = this.val$callback;
                        activity4.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.helper.-$$Lambda$Yodo1MasHelper$5$07hK6F7Y6y7RYrqO_JIJ2eIxYdc
                            @Override // java.lang.Runnable
                            public final void run() {
                                initListener4.onMasInitFailed(yodo1MasError3);
                            }
                        });
                    }
                    Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_STATUS, false);
                    Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_MSG, "Init failed (Error Code: -100501,body is null");
                }
            } else {
                if (this.val$callback != null) {
                    final Yodo1MasError yodo1MasError4 = new Yodo1MasError(Yodo1MasError.CODE_CONFIG_GET, "get config failed:" + response.message());
                    Activity activity5 = this.val$activity;
                    final Yodo1Mas.InitListener initListener5 = this.val$callback;
                    activity5.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.helper.-$$Lambda$Yodo1MasHelper$5$_4THIyQWxiGf5sob3eWYGP059hU
                        @Override // java.lang.Runnable
                        public final void run() {
                            initListener5.onMasInitFailed(yodo1MasError4);
                        }
                    });
                }
                Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_STATUS, false);
                Yodo1MasHelper.this.appInfo.put(Yodo1MasHelper.KEY_INIT_MSG, "Init failed (Error Code: -100501, response code:" + response.code() + " response message:" + response.message() + ")");
            }
            Yodo1MasHelper.this.printInitLog();
            Yodo1MasHelper.this.isRequesting = false;
        }
    }

    private void trackInitStart() {
        this.appInfo.put(KEY_INIT_TIME, Long.valueOf(System.currentTimeMillis() / 1000));
        try {
            new JSONObject().put("iniAction", "request");
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackInitEnd(boolean z) {
        String metedataStr = YAppUtils.getMetedataStr(this.application, "MAS_SDK_TYPE");
        String metedataStr2 = YAppUtils.getMetedataStr(this.application, "MAS_SDK_VERSION_NAME");
        String metedataStr3 = YAppUtils.getMetedataStr(this.application, "PUBLISH_CHANNEL_CODE");
        Object obj = this.appInfo.get(KEY_INIT_TIME);
        long jLongValue = obj != null ? ((Long) obj).longValue() : System.currentTimeMillis() / 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdkType", metedataStr);
            jSONObject.put(GeneralPropertiesWorker.SDK_VERSION, metedataStr2);
            jSONObject.put("publishChannelCode", metedataStr3);
            jSONObject.put("initAction", z ? ServerResponseWrapper.RESPONSE_FIELD : "error");
            jSONObject.put("initDuration", jCurrentTimeMillis - jLongValue);
            Yodo1Sensor.track("adInit", jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void printInitLog() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n******************************************\n");
        sb.append("Yodo1MasSDK\n");
        sb.append("MAS SDK Version: ");
        sb.append(this.appInfo.get(KEY_SDK_VERSION));
        sb.append("-");
        sb.append(this.appInfo.get(KEY_SDK_TYPE));
        sb.append("\n");
        sb.append("AppKey: ");
        sb.append(this.appInfo.get(KEY_APP_KEY));
        sb.append("\n");
        sb.append("Bundle ID: ");
        sb.append(this.appInfo.get(KEY_APP_BUNDLE_ID));
        sb.append("\n");
        if (this.appInfo.get(KEY_INIT_STATUS) != null) {
            sb.append("Init Status: ");
            sb.append(this.appInfo.get(KEY_INIT_MSG));
            sb.append("\n");
        } else {
            sb.append("Init Status: ");
            sb.append("None");
            sb.append("\n");
        }
        if (this.appInfo.get(KEY_GAID) != null) {
            sb.append("GAID is: ");
            sb.append(this.appInfo.get(KEY_GAID));
            sb.append("(use this for test devices)\n");
        } else {
            sb.append("GAID is: ");
            sb.append("Get GAID failed");
            sb.append("\n");
        }
        if (this.appInfo.get(KEY_ADMO_ID) != null) {
            sb.append("AdMobId is: ");
            sb.append(this.appInfo.get(KEY_ADMO_ID));
            sb.append("\n");
        } else {
            sb.append("AdMobId is: ");
            sb.append("None（please fill correct AdMobId）");
            sb.append("\n");
        }
        if (this.appInfo.get(KEY_TEST_DEVICE) != null) {
            sb.append("Test Device: ");
            sb.append(this.appInfo.get(KEY_TEST_DEVICE));
            sb.append("\n");
        } else {
            sb.append("Test Device: ");
            sb.append("None");
            sb.append("\n");
        }
        if (this.appInfo.get(KEY_TEST_MODE) != null) {
            sb.append("Test Ad: ");
            sb.append(this.appInfo.get(KEY_TEST_MODE));
            sb.append("\n");
        } else {
            sb.append("Test Ad: ");
            sb.append("None");
            sb.append("\n");
        }
        sb.append("Age Restricted User");
        sb.append(getCOPPAAgeRestrictedPrintValue());
        sb.append("\n");
        sb.append("Has User Consent");
        sb.append(getGDPRUserConsentPrintValue());
        sb.append("\n");
        sb.append("\"Do Not Sell\"");
        sb.append(getCCPADoNotSellPrintValue());
        sb.append("\n");
        sb.append("******************************************");
        Log.d(TAG, sb.toString());
    }

    private String getCOPPAAgeRestrictedPrintValue() {
        if (!getSharedPreferences(this.application).contains(KEY_COPPA_AGE_RESTRICTED)) {
            return " - No value set";
        }
        return ": " + getSharedPreferences(this.application).getBoolean(KEY_COPPA_AGE_RESTRICTED, false);
    }

    private String getCCPADoNotSellPrintValue() {
        if (!getSharedPreferences(this.application).contains(KEY_CCPA_DO_NOT_SELL)) {
            return " - No value set";
        }
        return ": " + getSharedPreferences(this.application).getBoolean(KEY_CCPA_DO_NOT_SELL, false);
    }

    private String getGDPRUserConsentPrintValue() {
        if (!getSharedPreferences(this.application).contains(KEY_GDPR_USER_CONSENT)) {
            return " - No value set";
        }
        return ": " + getSharedPreferences(this.application).getBoolean(KEY_GDPR_USER_CONSENT, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doInitAdapter(Activity activity) {
        Log.d(TAG, "adapter init...");
        HashMap map = new HashMap();
        map.put("ADMOB", "admob.Yodo1MasAdMobMaxAdapter");
        map.put("APPLOVIN", "applovin.Yodo1MasAppLovinMaxAdapter");
        map.put("IRONSOURCE", "ironsource.Yodo1MasIronSourceMaxAdapter");
        HashMap map2 = new HashMap();
        map2.put("admob", "admob.Yodo1MasAdMobAdapter");
        map2.put("applovin", "applovin.Yodo1MasAppLovinAdapter");
        map2.put("facebook", "facebook.Yodo1MasFacebookAdapter");
        map2.put("inmobi", "inmobi.Yodo1MasInMobiAdapter");
        map2.put("ironsource", "ironsource.Yodo1MasIronSourceAdapter");
        map2.put("mytarget", "mytarget.Yodo1MasMyTargetAdapter");
        map2.put("tapjoy", "tapjoy.Yodo1MasTapjoyAdapter");
        map2.put(TapjoyConstants.TJC_PLUGIN_UNITY, "unityads.Yodo1MasUnityAdsAdapter");
        map2.put("vungle", "vungle.Yodo1MasVungleAdapter");
        map2.put("yandex", "yandex.Yodo1MasYandexAdapter");
        map2.put("yodo1", "yodo1.Yodo1MasYodo1Adapter");
        if (this.initConfig.mediation_list != null && !this.initConfig.mediation_list.isEmpty()) {
            Log.d(TAG, "mediation adapter init...");
            for (Yodo1MasInitMediationInfo yodo1MasInitMediationInfo : this.initConfig.mediation_list) {
                String str = yodo1MasInitMediationInfo.name;
                doInitAdapter(activity, str, (String) map.get(str), yodo1MasInitMediationInfo.app_id, yodo1MasInitMediationInfo.app_key);
            }
        } else {
            Log.d(TAG, "mediation adapter - mediation config is null");
        }
        if (this.initConfig.ad_network_list != null && !this.initConfig.ad_network_list.isEmpty()) {
            Log.d(TAG, "network adapter init...");
            for (Yodo1MasInitNetworkInfo yodo1MasInitNetworkInfo : this.initConfig.ad_network_list) {
                String str2 = yodo1MasInitNetworkInfo.ad_network_name;
                doInitAdapter(activity, str2, (String) map2.get(str2), yodo1MasInitNetworkInfo.ad_network_app_id, yodo1MasInitNetworkInfo.ad_network_app_key);
            }
        } else {
            Log.d(TAG, "network adapter - mediation config is null");
        }
        if (this.keepChecking && this.jsonObject != null) {
            showAdvert(activity, Yodo1Mas.AdType.Banner, this.jsonObject);
        }
        Log.d(TAG, "adapter init end");
    }

    private void doInitAdapter(Activity activity, final String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str2)) {
            final String str5 = "com.yodo1.mas.mediation." + str2;
            Object objNewInstance = null;
            try {
                objNewInstance = Class.forName(str5).newInstance();
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
                e.printStackTrace();
            }
            if (objNewInstance instanceof Yodo1MasAdapterBase) {
                Yodo1MasAdapterBase.Config config = new Yodo1MasAdapterBase.Config(str, str3, str4);
                Yodo1MasAdapterBase yodo1MasAdapterBase = (Yodo1MasAdapterBase) objNewInstance;
                this.mediationMap.put(str, yodo1MasAdapterBase);
                doInitAdvert(activity, str);
                yodo1MasAdapterBase.initSDK(activity, config, new Yodo1MasAdapterBase.InitCallback() { // from class: com.yodo1.mas.helper.Yodo1MasHelper.6
                    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase.InitCallback
                    public void onAdapterInitSuccessful(String str6) {
                        Log.d(Yodo1MasHelper.TAG, "adapter init successful - " + str + ":" + str5);
                    }

                    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase.InitCallback
                    public void onAdapterInitFailed(String str6, Yodo1MasError yodo1MasError) {
                        Log.d(Yodo1MasHelper.TAG, "adapter init failed - " + str + ":" + str5 + "," + yodo1MasError.getMessage());
                    }
                });
                return;
            }
            if (objNewInstance == null) {
                Log.d(TAG, "adapter class not found - " + str5);
                return;
            }
            Log.d(TAG, "Yodo1MasAdapterBase - " + str5);
            return;
        }
        Log.d(TAG, "adapter init - adapter not found,sdk version is too low:" + str);
    }

    private void doInitAdvert(Activity activity, String str) {
        Yodo1MasNetworkConfig yodo1MasNetworkConfig = this.networkConfig;
        if (yodo1MasNetworkConfig == null) {
            return;
        }
        if (yodo1MasNetworkConfig.reward != null) {
            doInitAdvert(activity, this.networkConfig.reward, Yodo1Mas.AdType.Reward, str);
        }
        if (this.networkConfig.interstitial != null) {
            doInitAdvert(activity, this.networkConfig.interstitial, Yodo1Mas.AdType.Interstitial, str);
        }
        if (this.networkConfig.banner != null) {
            doInitAdvert(activity, this.networkConfig.banner, Yodo1Mas.AdType.Banner, str);
        }
    }

    private void doInitAdvert(Activity activity, Yodo1MasNetworkAdvert yodo1MasNetworkAdvert, Yodo1Mas.AdType adType, String str) {
        Yodo1MasAdapterBase yodo1MasAdapterBase;
        Yodo1MasAdapterBase yodo1MasAdapterBase2;
        if (yodo1MasNetworkAdvert.mediation_list != null && !yodo1MasNetworkAdvert.mediation_list.isEmpty()) {
            for (Yodo1MasNetworkMediation yodo1MasNetworkMediation : yodo1MasNetworkAdvert.mediation_list) {
                String str2 = yodo1MasNetworkMediation.name;
                String str3 = yodo1MasNetworkMediation.unit_id;
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && str2.equals(str) && (yodo1MasAdapterBase2 = this.mediationMap.get(str2)) != null) {
                    int i = AnonymousClass8.$SwitchMap$com$yodo1$mas$Yodo1Mas$AdType[adType.ordinal()];
                    if (i == 1) {
                        yodo1MasAdapterBase2.rewardAdIds.clear();
                        yodo1MasAdapterBase2.rewardAdIds.add(new Yodo1MasAdapterBase.AdId(str3, null));
                    } else if (i == 2) {
                        yodo1MasAdapterBase2.interstitialAdIds.clear();
                        yodo1MasAdapterBase2.interstitialAdIds.add(new Yodo1MasAdapterBase.AdId(str3, null));
                    } else if (i == 3) {
                        yodo1MasAdapterBase2.bannerAdIds.clear();
                        yodo1MasAdapterBase2.bannerAdIds.add(new Yodo1MasAdapterBase.AdId(str3, null));
                    }
                }
            }
        }
        if (yodo1MasNetworkAdvert.fallback_waterfall != null) {
            for (Yodo1MasNetworkWaterfall yodo1MasNetworkWaterfall : yodo1MasNetworkAdvert.fallback_waterfall) {
                List<Yodo1MasNetworkPlacement> list = yodo1MasNetworkWaterfall.placements;
                String str4 = yodo1MasNetworkWaterfall.network;
                if (!TextUtils.isEmpty(str4) && list != null && !list.isEmpty() && str4.equals(str) && (yodo1MasAdapterBase = this.mediationMap.get(str4)) != null) {
                    int i2 = AnonymousClass8.$SwitchMap$com$yodo1$mas$Yodo1Mas$AdType[adType.ordinal()];
                    if (i2 == 1) {
                        yodo1MasAdapterBase.rewardAdIds.clear();
                        for (Yodo1MasNetworkPlacement yodo1MasNetworkPlacement : list) {
                            yodo1MasAdapterBase.rewardAdIds.add(new Yodo1MasAdapterBase.AdId(yodo1MasNetworkPlacement.network_code, yodo1MasNetworkPlacement));
                        }
                    } else if (i2 == 2) {
                        yodo1MasAdapterBase.interstitialAdIds.clear();
                        for (Yodo1MasNetworkPlacement yodo1MasNetworkPlacement2 : list) {
                            yodo1MasAdapterBase.interstitialAdIds.add(new Yodo1MasAdapterBase.AdId(yodo1MasNetworkPlacement2.network_code, yodo1MasNetworkPlacement2));
                        }
                    } else if (i2 == 3) {
                        yodo1MasAdapterBase.bannerAdIds.clear();
                        for (Yodo1MasNetworkPlacement yodo1MasNetworkPlacement3 : list) {
                            yodo1MasAdapterBase.bannerAdIds.add(new Yodo1MasAdapterBase.AdId(yodo1MasNetworkPlacement3.network_code, yodo1MasNetworkPlacement3));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yodo1.mas.helper.Yodo1MasHelper$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$yodo1$mas$Yodo1Mas$AdType;

        static {
            int[] iArr = new int[Yodo1Mas.AdType.values().length];
            $SwitchMap$com$yodo1$mas$Yodo1Mas$AdType = iArr;
            try {
                iArr[Yodo1Mas.AdType.Reward.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$yodo1$mas$Yodo1Mas$AdType[Yodo1Mas.AdType.Interstitial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$yodo1$mas$Yodo1Mas$AdType[Yodo1Mas.AdType.Banner.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void setGDPR(boolean z) {
        boolean z2 = z != this.isGDPRUserConsent;
        this.isGDPRUserConsent = z;
        SharedPreferences.Editor editorEdit = getSharedPreferences(this.application).edit();
        editorEdit.putBoolean(KEY_GDPR_USER_CONSENT, this.isGDPRUserConsent);
        editorEdit.apply();
        if (z2) {
            Iterator<Yodo1MasAdapterBase> it = this.mediationMap.values().iterator();
            while (it.hasNext()) {
                it.next().updatePrivacy();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserAge(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SharedPreferences.Editor editorEdit = getInstance().getSharedPreferences(this.application).edit();
        editorEdit.putString(KEY_USER_AGE, str);
        editorEdit.apply();
    }

    private String getUserAge(Activity activity) {
        return getSharedPreferences(this.application).getString(KEY_USER_AGE, null);
    }

    public boolean isGDPRUserConsent() {
        return this.isGDPRUserConsent;
    }

    public void setCOPPA(boolean z) {
        boolean z2 = z != this.isCOPPAAgeRestricted;
        this.isCOPPAAgeRestricted = z;
        SharedPreferences.Editor editorEdit = getSharedPreferences(this.application).edit();
        editorEdit.putBoolean(KEY_COPPA_AGE_RESTRICTED, z);
        editorEdit.apply();
        if (z2) {
            Iterator<Yodo1MasAdapterBase> it = this.mediationMap.values().iterator();
            while (it.hasNext()) {
                it.next().updatePrivacy();
            }
        }
    }

    public boolean isCOPPAAgeRestricted() {
        return this.isCOPPAAgeRestricted;
    }

    public void setCCPA(boolean z) {
        boolean z2 = z != this.isCCPADoNotSell;
        this.isCCPADoNotSell = z;
        SharedPreferences.Editor editorEdit = getSharedPreferences(this.application).edit();
        editorEdit.putBoolean(KEY_CCPA_DO_NOT_SELL, this.isCCPADoNotSell);
        editorEdit.apply();
        if (z2) {
            Iterator<Yodo1MasAdapterBase> it = this.mediationMap.values().iterator();
            while (it.hasNext()) {
                it.next().updatePrivacy();
            }
        }
    }

    public boolean isCCPADoNotSell() {
        return this.isCCPADoNotSell;
    }

    public void setDebug(boolean z) {
        this.debug = z;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public void setRewardListener(Yodo1Mas.RewardListener rewardListener) {
        this.rewardListener = rewardListener;
    }

    public void setInterstitialListener(Yodo1Mas.InterstitialListener interstitialListener) {
        this.interstitialListener = interstitialListener;
    }

    public void setBannerListener(Yodo1Mas.BannerListener bannerListener) {
        this.bannerListener = bannerListener;
    }

    public void setAdBuildConfig(Yodo1MasAdBuildConfig yodo1MasAdBuildConfig) {
        this.adBuildConfig = yodo1MasAdBuildConfig;
    }

    public Yodo1MasAdBuildConfig getAdBuildConfig() {
        return this.adBuildConfig;
    }

    public Activity getCurrentActivity() {
        return this.currentActivity;
    }

    public AdvertisingIdClient.Info getAdvertisingId(Context context) {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(context);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean isAdvertLoaded(Yodo1MasNetworkAdvert yodo1MasNetworkAdvert, Yodo1Mas.AdType adType) {
        Yodo1MasAdapterBase yodo1MasAdapterBase;
        Yodo1MasAdapterBase yodo1MasAdapterBase2;
        boolean zIsAdvertLoaded = false;
        if (yodo1MasNetworkAdvert != null) {
            if (yodo1MasNetworkAdvert.mediation_list != null && !yodo1MasNetworkAdvert.mediation_list.isEmpty()) {
                Iterator<Yodo1MasNetworkMediation> it = yodo1MasNetworkAdvert.mediation_list.iterator();
                while (it.hasNext()) {
                    String str = it.next().name;
                    if (!TextUtils.isEmpty(str) && (yodo1MasAdapterBase2 = this.mediationMap.get(str)) != null) {
                        zIsAdvertLoaded = yodo1MasAdapterBase2.isAdvertLoaded(adType);
                    }
                    if (zIsAdvertLoaded) {
                        break;
                    }
                }
            }
            if (!zIsAdvertLoaded && yodo1MasNetworkAdvert.fallback_waterfall != null) {
                Iterator<Yodo1MasNetworkWaterfall> it2 = yodo1MasNetworkAdvert.fallback_waterfall.iterator();
                while (it2.hasNext()) {
                    String str2 = it2.next().network;
                    if (!TextUtils.isEmpty(str2) && (yodo1MasAdapterBase = this.mediationMap.get(str2)) != null) {
                        zIsAdvertLoaded = yodo1MasAdapterBase.isAdvertLoaded(adType);
                    }
                    if (zIsAdvertLoaded) {
                        break;
                    }
                }
            }
        }
        return zIsAdvertLoaded;
    }

    public void loadAdvert(Activity activity, Yodo1MasNetworkAdvert yodo1MasNetworkAdvert, Yodo1Mas.AdType adType) {
        String str;
        int i = AnonymousClass8.$SwitchMap$com$yodo1$mas$Yodo1Mas$AdType[adType.ordinal()];
        if (i == 1) {
            str = "reward advert";
        } else if (i != 2) {
            str = i != 3 ? null : "banner advert";
        } else {
            str = "interstitial advert";
        }
        Log.d(TAG, "start loading: " + str);
        if (yodo1MasNetworkAdvert != null) {
            if (yodo1MasNetworkAdvert.mediation_list != null && !yodo1MasNetworkAdvert.mediation_list.isEmpty()) {
                Iterator<Yodo1MasNetworkMediation> it = yodo1MasNetworkAdvert.mediation_list.iterator();
                while (it.hasNext()) {
                    String str2 = it.next().name;
                    if (!TextUtils.isEmpty(str2)) {
                        Yodo1MasAdapterBase yodo1MasAdapterBase = this.mediationMap.get(str2);
                        if (yodo1MasAdapterBase != null) {
                            yodo1MasAdapterBase.loadAdvert(activity, adType);
                        } else {
                            Log.d(TAG, str2 + " - mediation adapter uninitialized");
                        }
                    }
                }
            } else {
                Log.d(TAG, "mediation config is null");
            }
            if (yodo1MasNetworkAdvert.fallback_waterfall != null && !yodo1MasNetworkAdvert.fallback_waterfall.isEmpty()) {
                Iterator<Yodo1MasNetworkWaterfall> it2 = yodo1MasNetworkAdvert.fallback_waterfall.iterator();
                while (it2.hasNext()) {
                    String str3 = it2.next().network;
                    if (!TextUtils.isEmpty(str3)) {
                        Yodo1MasAdapterBase yodo1MasAdapterBase2 = this.mediationMap.get(str3);
                        if (yodo1MasAdapterBase2 != null) {
                            yodo1MasAdapterBase2.loadAdvert(activity, adType);
                        } else {
                            Log.d(TAG, str3 + " - network adapter uninitialized");
                        }
                    }
                }
            } else {
                Log.d(TAG, "network config is null");
            }
        } else {
            Log.d(TAG, "config is null");
        }
        Log.d(TAG, "end load: " + str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    public void showAdvert(final Activity activity, final Yodo1Mas.AdType adType, final JSONObject jSONObject) {
        Yodo1MasNetworkAdvert yodo1MasNetworkAdvert;
        if (this.networkConfig == null) {
            yodo1MasNetworkAdvert = null;
        } else {
            int i = AnonymousClass8.$SwitchMap$com$yodo1$mas$Yodo1Mas$AdType[adType.ordinal()];
            if (i == 1) {
                yodo1MasNetworkAdvert = this.networkConfig.reward;
            } else if (i == 2) {
                yodo1MasNetworkAdvert = this.networkConfig.interstitial;
            } else if (i != 3) {
                yodo1MasNetworkAdvert = null;
            } else {
                yodo1MasNetworkAdvert = this.networkConfig.banner;
            }
        }
        if (yodo1MasNetworkAdvert != null) {
            this.currentAdapter = null;
            final List<Yodo1MasAdapterBase> adapters = getAdapters(yodo1MasNetworkAdvert);
            final AnonymousClass7 anonymousClass7 = new AnonymousClass7(jSONObject, new JSONObject(), adapters, activity, adType);
            if (adapters.isEmpty()) {
                callbackWithEvent(new Yodo1MasAdEvent(-1, adType, new Yodo1MasError(Yodo1MasError.CODE_ADVERT_UNINITIALIZED, "ad adapters is null")));
                return;
            } else {
                this.currentAdapter = adapters.get(0);
                activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.helper.-$$Lambda$Yodo1MasHelper$_o7ot9ZA8n7d7BfvffobA31TIZ0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((Yodo1MasAdapterBase) adapters.get(0)).showAdvert(activity, adType, jSONObject, anonymousClass7);
                    }
                });
                return;
            }
        }
        callbackWithEvent(new Yodo1MasAdEvent(-1, adType, new Yodo1MasError(Yodo1MasError.CODE_ADVERT_CONFIG_NULL, "ad config is null")));
        Log.d(TAG, "ad config is null");
    }

    /* JADX INFO: renamed from: com.yodo1.mas.helper.Yodo1MasHelper$7, reason: invalid class name */
    class AnonymousClass7 extends Yodo1MasAdapterBase.AdvertCallback {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ List val$adapters;
        final /* synthetic */ JSONObject val$impressionJsonObj;
        final /* synthetic */ JSONObject val$object;
        final /* synthetic */ Yodo1Mas.AdType val$type;

        AnonymousClass7(JSONObject jSONObject, JSONObject jSONObject2, List list, Activity activity, Yodo1Mas.AdType adType) {
            this.val$object = jSONObject;
            this.val$impressionJsonObj = jSONObject2;
            this.val$adapters = list;
            this.val$activity = activity;
            this.val$type = adType;
        }

        @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase.AdvertCallback
        public void onAdvertEvent(Yodo1MasAdapterBase yodo1MasAdapterBase, Yodo1MasAdEvent yodo1MasAdEvent) {
            Yodo1MasSensorHelper.appendImpressionAction4Sensor(yodo1MasAdapterBase.getAdvertCode(), yodo1MasAdapterBase.getSDKVersion(), yodo1MasAdEvent, this.val$object, this.val$impressionJsonObj);
            int code = yodo1MasAdEvent.getCode();
            if (code != -1) {
                if (code != 2001) {
                    switch (code) {
                        case 1001:
                            this.val$adapters.clear();
                            Yodo1MasHelper.this.callbackWithEvent(yodo1MasAdEvent);
                            break;
                        case 1003:
                            if (yodo1MasAdEvent.getType() == Yodo1Mas.AdType.Banner && Yodo1MasHelper.this.keepChecking) {
                                Yodo1MasHelper.this.showAdvert(this.val$activity, Yodo1Mas.AdType.Banner, this.val$object);
                                Yodo1MasHelper.this.keepChecking = false;
                                break;
                            }
                            break;
                    }
                    return;
                }
                Yodo1MasHelper.this.callbackWithEvent(yodo1MasAdEvent);
                return;
            }
            this.val$adapters.remove(yodo1MasAdapterBase);
            if (this.val$adapters.isEmpty()) {
                Yodo1MasHelper.this.callbackWithEvent(yodo1MasAdEvent);
                return;
            }
            Yodo1MasHelper.this.currentAdapter = (Yodo1MasAdapterBase) this.val$adapters.get(0);
            final Activity activity = this.val$activity;
            final List list = this.val$adapters;
            final Yodo1Mas.AdType adType = this.val$type;
            final JSONObject jSONObject = this.val$object;
            activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.helper.-$$Lambda$Yodo1MasHelper$7$hWcfg0eXo2uVn4j3s5O-BugCI8g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onAdvertEvent$0$Yodo1MasHelper$7(list, activity, adType, jSONObject);
                }
            });
        }

        public /* synthetic */ void lambda$onAdvertEvent$0$Yodo1MasHelper$7(List list, Activity activity, Yodo1Mas.AdType adType, JSONObject jSONObject) {
            ((Yodo1MasAdapterBase) list.get(0)).showAdvert(activity, adType, jSONObject, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackWithEvent(Yodo1MasAdEvent yodo1MasAdEvent) {
        int i = AnonymousClass8.$SwitchMap$com$yodo1$mas$Yodo1Mas$AdType[yodo1MasAdEvent.getType().ordinal()];
        if (i == 1) {
            if (this.rewardListener != null) {
                int code = yodo1MasAdEvent.getCode();
                if (code == -1) {
                    this.rewardListener.onAdError(yodo1MasAdEvent, yodo1MasAdEvent.getError());
                    return;
                }
                if (code == 2001) {
                    this.rewardListener.onAdvertRewardEarned(yodo1MasAdEvent);
                    return;
                } else if (code == 1001) {
                    this.rewardListener.onAdOpened(yodo1MasAdEvent);
                    return;
                } else {
                    if (code != 1002) {
                        return;
                    }
                    this.rewardListener.onAdClosed(yodo1MasAdEvent);
                    return;
                }
            }
            return;
        }
        if (i == 2) {
            if (this.interstitialListener != null) {
                int code2 = yodo1MasAdEvent.getCode();
                if (code2 == -1) {
                    this.interstitialListener.onAdError(yodo1MasAdEvent, yodo1MasAdEvent.getError());
                    return;
                } else if (code2 == 1001) {
                    this.interstitialListener.onAdOpened(yodo1MasAdEvent);
                    return;
                } else {
                    if (code2 != 1002) {
                        return;
                    }
                    this.interstitialListener.onAdClosed(yodo1MasAdEvent);
                    return;
                }
            }
            return;
        }
        if (i == 3 && this.bannerListener != null) {
            int code3 = yodo1MasAdEvent.getCode();
            if (code3 == -1) {
                this.bannerListener.onAdError(yodo1MasAdEvent, yodo1MasAdEvent.getError());
            } else if (code3 == 1001) {
                this.bannerListener.onAdOpened(yodo1MasAdEvent);
            } else {
                if (code3 != 1002) {
                    return;
                }
                this.bannerListener.onAdClosed(yodo1MasAdEvent);
            }
        }
    }

    private List<Yodo1MasAdapterBase> getAdapters(Yodo1MasNetworkAdvert yodo1MasNetworkAdvert) {
        ArrayList arrayList = new ArrayList();
        if (yodo1MasNetworkAdvert.mediation_list != null && !yodo1MasNetworkAdvert.mediation_list.isEmpty()) {
            Iterator<Yodo1MasNetworkMediation> it = yodo1MasNetworkAdvert.mediation_list.iterator();
            while (it.hasNext()) {
                String str = it.next().name;
                if (!TextUtils.isEmpty(str)) {
                    Yodo1MasAdapterBase yodo1MasAdapterBase = this.mediationMap.get(str);
                    if (yodo1MasAdapterBase != null && !arrayList.contains(yodo1MasAdapterBase)) {
                        arrayList.add(yodo1MasAdapterBase);
                    } else {
                        Log.d(TAG, "mediation adapter uninitialized - " + str);
                    }
                }
            }
        }
        if (yodo1MasNetworkAdvert.fallback_waterfall != null) {
            Iterator<Yodo1MasNetworkWaterfall> it2 = yodo1MasNetworkAdvert.fallback_waterfall.iterator();
            while (it2.hasNext()) {
                String str2 = it2.next().network;
                if (!TextUtils.isEmpty(str2)) {
                    Yodo1MasAdapterBase yodo1MasAdapterBase2 = this.mediationMap.get(str2);
                    if (yodo1MasAdapterBase2 != null && !arrayList.contains(yodo1MasAdapterBase2)) {
                        arrayList.add(yodo1MasAdapterBase2);
                    } else {
                        Log.d(TAG, "network adapter uninitialized - " + str2);
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean isRewardAdvertLoaded() {
        Yodo1MasNetworkConfig yodo1MasNetworkConfig = this.networkConfig;
        return isAdvertLoaded(yodo1MasNetworkConfig != null ? yodo1MasNetworkConfig.reward : null, Yodo1Mas.AdType.Reward);
    }

    private void loadRewardAdvert(Activity activity) {
        Yodo1MasNetworkConfig yodo1MasNetworkConfig = this.networkConfig;
        loadAdvert(activity, yodo1MasNetworkConfig != null ? yodo1MasNetworkConfig.reward : null, Yodo1Mas.AdType.Reward);
    }

    public void showRewardAdvert(Activity activity) {
        showAdvert(activity, Yodo1Mas.AdType.Reward, null);
    }

    public void showRewardAdvert(Activity activity, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Yodo1MasAdapterBase.KEY_ARGUMENT_PLACEMENT, str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        showAdvert(activity, Yodo1Mas.AdType.Reward, jSONObject);
    }

    public void dismissRewardAdvert() {
        Yodo1MasAdapterBase yodo1MasAdapterBase = this.currentAdapter;
        if (yodo1MasAdapterBase != null) {
            yodo1MasAdapterBase.dismissRewardAdvert();
        }
    }

    public boolean isInterstitialAdvertLoaded() {
        Yodo1MasNetworkConfig yodo1MasNetworkConfig = this.networkConfig;
        return isAdvertLoaded(yodo1MasNetworkConfig != null ? yodo1MasNetworkConfig.interstitial : null, Yodo1Mas.AdType.Interstitial);
    }

    private void loadInterstitialAdvert(Activity activity) {
        Yodo1MasNetworkConfig yodo1MasNetworkConfig = this.networkConfig;
        loadAdvert(activity, yodo1MasNetworkConfig != null ? yodo1MasNetworkConfig.interstitial : null, Yodo1Mas.AdType.Interstitial);
    }

    public void showInterstitialAdvert(Activity activity) {
        showAdvert(activity, Yodo1Mas.AdType.Interstitial, null);
    }

    public void showInterstitialAdvert(Activity activity, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Yodo1MasAdapterBase.KEY_ARGUMENT_PLACEMENT, str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        showAdvert(activity, Yodo1Mas.AdType.Interstitial, jSONObject);
    }

    public void dismissInterstitialAdvert() {
        Yodo1MasAdapterBase yodo1MasAdapterBase = this.currentAdapter;
        if (yodo1MasAdapterBase != null) {
            yodo1MasAdapterBase.dismissInterstitialAdvert();
        }
    }

    public boolean isBannerAdvertLoaded() {
        Yodo1MasNetworkConfig yodo1MasNetworkConfig = this.networkConfig;
        return isAdvertLoaded(yodo1MasNetworkConfig != null ? yodo1MasNetworkConfig.banner : null, Yodo1Mas.AdType.Banner);
    }

    private void loadBannerAdvert(Activity activity) {
        Yodo1MasNetworkConfig yodo1MasNetworkConfig = this.networkConfig;
        loadAdvert(activity, yodo1MasNetworkConfig != null ? yodo1MasNetworkConfig.banner : null, Yodo1Mas.AdType.Banner);
    }

    public void showBannerAdvert(Activity activity) {
        showBannerAdvert(activity, null, 34, 0, 0);
    }

    public void showBannerAdvert(Activity activity, String str) {
        showBannerAdvert(activity, str, 34, 0, 0);
    }

    public void showBannerAdvert(Activity activity, int i) {
        showBannerAdvert(activity, null, i, 0, 0);
    }

    public void showBannerAdvert(Activity activity, int i, int i2, int i3) {
        showBannerAdvert(activity, null, i, i2, i3);
    }

    public void showBannerAdvert(Activity activity, String str, int i, int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(Yodo1MasAdapterBase.KEY_ARGUMENT_PLACEMENT, str);
            }
            jSONObject.put(Yodo1MasAdapterBase.KEY_ARGUMENT_BANNER_ALIGN, i);
            jSONObject.put(Yodo1MasAdapterBase.KEY_ARGUMENT_BANNER_OFFSET, i2 + "," + i3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.keepChecking = true;
        this.jsonObject = jSONObject;
        showAdvert(activity, Yodo1Mas.AdType.Banner, jSONObject);
    }

    public void dismissBannerAdvert() {
        this.keepChecking = false;
        Yodo1MasAdapterBase yodo1MasAdapterBase = this.currentAdapter;
        if (yodo1MasAdapterBase != null) {
            yodo1MasAdapterBase.dismissBannerAdvert();
        }
    }

    public void dismissBannerAdvert(boolean z) {
        this.keepChecking = false;
        Yodo1MasAdapterBase yodo1MasAdapterBase = this.currentAdapter;
        if (yodo1MasAdapterBase != null) {
            yodo1MasAdapterBase.dismissBannerAdvert(z);
        }
    }
}
