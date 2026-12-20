package com.vungle.warren;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.vungle.warren.downloader.CleverCache;
import com.vungle.warren.downloader.DownloadRequest;
import com.vungle.warren.downloader.Downloader;
import com.vungle.warren.error.VungleException;
import com.vungle.warren.log.LogManager;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Cookie;
import com.vungle.warren.model.JsonUtil;
import com.vungle.warren.model.Placement;
import com.vungle.warren.network.Call;
import com.vungle.warren.network.Callback;
import com.vungle.warren.network.HttpException;
import com.vungle.warren.network.Response;
import com.vungle.warren.persistence.CacheManager;
import com.vungle.warren.persistence.DatabaseHelper;
import com.vungle.warren.persistence.FutureResult;
import com.vungle.warren.persistence.Repository;
import com.vungle.warren.tasks.CleanupJob;
import com.vungle.warren.tasks.JobRunner;
import com.vungle.warren.tasks.ReconfigJob;
import com.vungle.warren.tasks.SendLogsJob;
import com.vungle.warren.tasks.SendReportsJob;
import com.vungle.warren.ui.VungleActivity;
import com.vungle.warren.ui.contract.AdContract;
import com.vungle.warren.ui.view.VungleNativeView;
import com.vungle.warren.utility.ActivityManager;
import com.vungle.warren.utility.AppSession;
import com.vungle.warren.utility.Executors;
import com.vungle.warren.utility.TimeoutProvider;
import com.vungle.warren.vision.VisionConfig;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Vungle {
    private static final String COM_VUNGLE_SDK = "com.vungle.sdk";
    private static volatile boolean isInitialized;
    private volatile String appID;
    private volatile String consentVersion;
    private Context context;
    static final Vungle _instance = new Vungle();
    private static final String TAG = Vungle.class.getCanonicalName();
    private static AtomicBoolean isInitializing = new AtomicBoolean(false);
    private static AtomicBoolean isDepInit = new AtomicBoolean(false);
    private static CacheManager.Listener cacheListener = new CacheManager.Listener() { // from class: com.vungle.warren.Vungle.16
        @Override // com.vungle.warren.persistence.CacheManager.Listener
        public void onCacheChanged() {
            if (Vungle._instance.context == null) {
                return;
            }
            Vungle.stopPlaying();
            ServiceLocator serviceLocator = ServiceLocator.getInstance(Vungle._instance.context);
            CacheManager cacheManager = (CacheManager) serviceLocator.getService(CacheManager.class);
            Downloader downloader = (Downloader) serviceLocator.getService(Downloader.class);
            if (cacheManager.getCache() != null) {
                List<DownloadRequest> allRequests = downloader.getAllRequests();
                String path = cacheManager.getCache().getPath();
                for (DownloadRequest downloadRequest : allRequests) {
                    if (!downloadRequest.path.startsWith(path)) {
                        downloader.cancel(downloadRequest);
                    }
                }
            }
            downloader.init();
        }
    };
    private final AtomicReference<Consent> consent = new AtomicReference<>();
    private final AtomicReference<Consent> ccpaStatus = new AtomicReference<>();
    private Map<String, Boolean> playOperations = new ConcurrentHashMap();
    private Gson gson = new GsonBuilder().create();
    private AtomicInteger hbpOrdinalViewCount = new AtomicInteger(0);

    public enum Consent {
        OPTED_IN,
        OPTED_OUT
    }

    private Vungle() {
    }

    static Context getAppContext() {
        return _instance.context;
    }

    @Deprecated
    public static void init(Collection<String> collection, String str, Context context, InitCallback initCallback) throws IllegalArgumentException {
        init(str, context, initCallback, new VungleSettings.Builder().build());
    }

    public static void init(String str, Context context, InitCallback initCallback) throws IllegalArgumentException {
        init(str, context, initCallback, new VungleSettings.Builder().build());
    }

    public static void init(final String str, final Context context, InitCallback initCallback, VungleSettings vungleSettings) throws IllegalArgumentException {
        VungleLogger.debug("Vungle#init", "init request");
        if (initCallback == null) {
            throw new IllegalArgumentException("A valid InitCallback required to ensure API calls are being made after initialize is successful");
        }
        if (context == null) {
            initCallback.onError(new VungleException(6));
            return;
        }
        final RuntimeValues runtimeValues = (RuntimeValues) ServiceLocator.getInstance(context).getService(RuntimeValues.class);
        runtimeValues.settings.set(vungleSettings);
        final ServiceLocator serviceLocator = ServiceLocator.getInstance(context);
        Executors executors = (Executors) serviceLocator.getService(Executors.class);
        if (!(initCallback instanceof InitCallbackWrapper)) {
            initCallback = new InitCallbackWrapper(executors.getUIExecutor(), initCallback);
        }
        if (str == null || str.isEmpty()) {
            initCallback.onError(new VungleException(6));
            return;
        }
        if (!(context instanceof Application)) {
            initCallback.onError(new VungleException(7));
            return;
        }
        if (isInitialized()) {
            Log.d(TAG, "init already complete");
            initCallback.onSuccess();
            VungleLogger.debug("Vungle#init", "init already complete");
        } else if (isInitializing.getAndSet(true)) {
            Log.d(TAG, "init ongoing");
            onInitError(initCallback, new VungleException(8));
        } else if (PermissionChecker.checkCallingOrSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") != 0 || PermissionChecker.checkCallingOrSelfPermission(context, "android.permission.INTERNET") != 0) {
            Log.e(TAG, "Network permissions not granted");
            onInitError(initCallback, new VungleException(34));
            isInitializing.set(false);
        } else {
            runtimeValues.initCallback.set(initCallback);
            executors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.Vungle.1
                @Override // java.lang.Runnable
                public void run() {
                    Vungle._instance.appID = str;
                    InitCallback initCallback2 = runtimeValues.initCallback.get();
                    if (!Vungle.isDepInit.getAndSet(true)) {
                        VungleLogger.setupLoggerWithLogLevel((LogManager) serviceLocator.getService(LogManager.class), VungleLogger.LoggerLevel.DEBUG, 100);
                        CacheManager cacheManager = (CacheManager) serviceLocator.getService(CacheManager.class);
                        VungleSettings vungleSettings2 = runtimeValues.settings.get();
                        if (vungleSettings2 == null || cacheManager.getBytesAvailable() >= vungleSettings2.getMinimumSpaceForInit()) {
                            cacheManager.addListener(Vungle.cacheListener);
                            Vungle._instance.context = context;
                            Repository repository = (Repository) serviceLocator.getService(Repository.class);
                            try {
                                repository.init();
                                VungleApiClient vungleApiClient = (VungleApiClient) serviceLocator.getService(VungleApiClient.class);
                                vungleApiClient.init();
                                if (vungleApiClient.platformIsNotSupported()) {
                                    Vungle.onInitError(initCallback2, new VungleException(35));
                                    Vungle.deInit();
                                    return;
                                }
                                if (vungleSettings2 != null) {
                                    vungleApiClient.setDefaultIdFallbackDisabled(vungleSettings2.getAndroidIdOptOut());
                                }
                                ((AdLoader) serviceLocator.getService(AdLoader.class)).init((JobRunner) serviceLocator.getService(JobRunner.class));
                                if (Vungle._instance.consent.get() != null) {
                                    Vungle.saveGDPRConsent(repository, (Consent) Vungle._instance.consent.get(), Vungle._instance.consentVersion);
                                } else {
                                    Cookie cookie = (Cookie) repository.load(Cookie.CONSENT_COOKIE, Cookie.class).get();
                                    if (cookie == null) {
                                        Vungle._instance.consent.set(null);
                                        Vungle._instance.consentVersion = null;
                                    } else {
                                        Vungle._instance.consent.set(Vungle.getConsent(cookie));
                                        Vungle._instance.consentVersion = Vungle.getConsentMessageVersion(cookie);
                                    }
                                }
                                if (Vungle._instance.ccpaStatus.get() != null) {
                                    Vungle.updateCCPAStatus(repository, (Consent) Vungle._instance.ccpaStatus.get());
                                } else {
                                    Vungle._instance.ccpaStatus.set(Vungle.getCCPAStatus((Cookie) repository.load(Cookie.CCPA_COOKIE, Cookie.class).get()));
                                }
                            } catch (DatabaseHelper.DBException unused) {
                                Vungle.onInitError(initCallback2, new VungleException(26));
                                Vungle.deInit();
                                return;
                            }
                        } else {
                            Vungle.onInitError(initCallback2, new VungleException(16));
                            Vungle.deInit();
                            return;
                        }
                    }
                    Repository repository2 = (Repository) serviceLocator.getService(Repository.class);
                    Cookie cookie2 = (Cookie) repository2.load("appId", Cookie.class).get();
                    if (cookie2 == null) {
                        cookie2 = new Cookie("appId");
                    }
                    cookie2.putValue("appId", str);
                    try {
                        repository2.save(cookie2);
                        Vungle._instance.configure(initCallback2, false);
                    } catch (DatabaseHelper.DBException unused2) {
                        if (initCallback2 != null) {
                            Vungle.onInitError(initCallback2, new VungleException(26));
                        }
                        Vungle.isInitializing.set(false);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onInitError(InitCallback initCallback, VungleException vungleException) {
        if (initCallback != null) {
            initCallback.onError(vungleException);
        }
        if (vungleException != null) {
            VungleLogger.error("Vungle#init", (vungleException.getLocalizedMessage() == null || !vungleException.getLocalizedMessage().isEmpty()) ? Integer.toString(vungleException.getExceptionCode()) : vungleException.getLocalizedMessage());
        }
    }

    static void reConfigure() {
        Context context = _instance.context;
        if (context == null) {
            return;
        }
        ServiceLocator serviceLocator = ServiceLocator.getInstance(context);
        Executors executors = (Executors) serviceLocator.getService(Executors.class);
        final RuntimeValues runtimeValues = (RuntimeValues) serviceLocator.getService(RuntimeValues.class);
        if (isInitialized()) {
            executors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.Vungle.2
                @Override // java.lang.Runnable
                public void run() {
                    Vungle._instance.configure(runtimeValues.initCallback.get(), true);
                }
            });
        } else {
            init(_instance.appID, _instance.context, runtimeValues.initCallback.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configure(InitCallback initCallback, boolean z) {
        JobRunner jobRunner;
        try {
            if (this.context == null) {
                throw new IllegalArgumentException("Context is null");
            }
            ServiceLocator serviceLocator = ServiceLocator.getInstance(this.context);
            VungleApiClient vungleApiClient = (VungleApiClient) serviceLocator.getService(VungleApiClient.class);
            vungleApiClient.setAppId(this.appID);
            Repository repository = (Repository) serviceLocator.getService(Repository.class);
            JobRunner jobRunner2 = (JobRunner) serviceLocator.getService(JobRunner.class);
            Response responseConfig = vungleApiClient.config();
            if (responseConfig == null) {
                onInitError(initCallback, new VungleException(2));
                isInitializing.set(false);
                return;
            }
            if (!responseConfig.isSuccessful()) {
                long retryAfterHeaderValue = vungleApiClient.getRetryAfterHeaderValue(responseConfig);
                if (retryAfterHeaderValue > 0) {
                    jobRunner2.execute(ReconfigJob.makeJobInfo(_instance.appID).setDelay(retryAfterHeaderValue));
                    onInitError(initCallback, new VungleException(14));
                    isInitializing.set(false);
                    return;
                } else {
                    onInitError(initCallback, new VungleException(3));
                    isInitializing.set(false);
                    return;
                }
            }
            final SharedPreferences sharedPreferences = this.context.getSharedPreferences(COM_VUNGLE_SDK, 0);
            if (!sharedPreferences.getBoolean("reported", false)) {
                vungleApiClient.reportNew().enqueue(new Callback<JsonObject>() { // from class: com.vungle.warren.Vungle.3
                    @Override // com.vungle.warren.network.Callback
                    public void onFailure(Call<JsonObject> call, Throwable th) {
                    }

                    @Override // com.vungle.warren.network.Callback
                    public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                        if (response.isSuccessful()) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putBoolean("reported", true);
                            editorEdit.apply();
                            Log.d(Vungle.TAG, "Saving reported state to shared preferences");
                        }
                    }
                });
            }
            JsonObject jsonObject = (JsonObject) responseConfig.body();
            JsonArray asJsonArray = jsonObject.getAsJsonArray("placements");
            if (asJsonArray == null) {
                onInitError(initCallback, new VungleException(3));
                isInitializing.set(false);
                return;
            }
            CleverCacheSettings cleverCacheSettingsFromJson = CleverCacheSettings.fromJson(jsonObject);
            Downloader downloader = (Downloader) serviceLocator.getService(Downloader.class);
            if (cleverCacheSettingsFromJson != null) {
                CleverCacheSettings cleverCacheSettingsDeserializeFromString = CleverCacheSettings.deserializeFromString(sharedPreferences.getString(CleverCache.CC_DIR, null));
                boolean z2 = cleverCacheSettingsDeserializeFromString == null || cleverCacheSettingsDeserializeFromString.getTimestamp() != cleverCacheSettingsFromJson.getTimestamp();
                if (!cleverCacheSettingsFromJson.isEnabled() || z2) {
                    downloader.clearCache();
                }
                downloader.setCacheEnabled(cleverCacheSettingsFromJson.isEnabled());
                sharedPreferences.edit().putString(CleverCache.CC_DIR, cleverCacheSettingsFromJson.serializeToString()).apply();
            } else {
                downloader.setCacheEnabled(true);
            }
            final AdLoader adLoader = (AdLoader) serviceLocator.getService(AdLoader.class);
            ArrayList arrayList = new ArrayList();
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add(new Placement(it.next().getAsJsonObject()));
            }
            repository.setValidPlacements(arrayList);
            if (jsonObject.has("gdpr")) {
                Cookie cookie = (Cookie) repository.load(Cookie.CONSENT_COOKIE, Cookie.class).get();
                if (cookie == null) {
                    cookie = new Cookie(Cookie.CONSENT_COOKIE);
                    cookie.putValue("consent_status", "unknown");
                    cookie.putValue("consent_source", "no_interaction");
                    cookie.putValue("timestamp", 0L);
                }
                JsonObject asJsonObject = jsonObject.getAsJsonObject("gdpr");
                boolean z3 = JsonUtil.hasNonNull(asJsonObject, "is_country_data_protected") && asJsonObject.get("is_country_data_protected").getAsBoolean();
                String asString = JsonUtil.hasNonNull(asJsonObject, "consent_title") ? asJsonObject.get("consent_title").getAsString() : "";
                String asString2 = JsonUtil.hasNonNull(asJsonObject, "consent_message") ? asJsonObject.get("consent_message").getAsString() : "";
                String asString3 = JsonUtil.hasNonNull(asJsonObject, "consent_message_version") ? asJsonObject.get("consent_message_version").getAsString() : "";
                String asString4 = JsonUtil.hasNonNull(asJsonObject, "button_accept") ? asJsonObject.get("button_accept").getAsString() : "";
                String asString5 = JsonUtil.hasNonNull(asJsonObject, "button_deny") ? asJsonObject.get("button_deny").getAsString() : "";
                cookie.putValue("is_country_data_protected", Boolean.valueOf(z3));
                if (TextUtils.isEmpty(asString)) {
                    asString = "Targeted Ads";
                }
                cookie.putValue("consent_title", asString);
                if (TextUtils.isEmpty(asString2)) {
                    asString2 = "To receive more relevant ad content based on your interactions with our ads, click \"I Consent\" below. Either way, you will see the same amount of ads.";
                }
                cookie.putValue("consent_message", asString2);
                if (!"publisher".equalsIgnoreCase(cookie.getString("consent_source"))) {
                    if (TextUtils.isEmpty(asString3)) {
                        asString3 = "";
                    }
                    cookie.putValue("consent_message_version", asString3);
                }
                if (TextUtils.isEmpty(asString4)) {
                    asString4 = "I Consent";
                }
                cookie.putValue("button_accept", asString4);
                if (TextUtils.isEmpty(asString5)) {
                    asString5 = "I Do Not Consent";
                }
                cookie.putValue("button_deny", asString5);
                repository.save(cookie);
            }
            if (jsonObject.has("logging")) {
                LogManager logManager = (LogManager) serviceLocator.getService(LogManager.class);
                JsonObject asJsonObject2 = jsonObject.getAsJsonObject("logging");
                logManager.setLoggingEnabled(JsonUtil.hasNonNull(asJsonObject2, "enabled") ? asJsonObject2.get("enabled").getAsBoolean() : false);
            }
            if (jsonObject.has("crash_report")) {
                LogManager logManager2 = (LogManager) serviceLocator.getService(LogManager.class);
                JsonObject asJsonObject3 = jsonObject.getAsJsonObject("crash_report");
                logManager2.updateCrashReportConfig(JsonUtil.hasNonNull(asJsonObject3, "enabled") ? asJsonObject3.get("enabled").getAsBoolean() : false, JsonUtil.hasNonNull(asJsonObject3, "collect_filter") ? asJsonObject3.get("collect_filter").getAsString() : LogManager.sDefaultCollectFilter, JsonUtil.hasNonNull(asJsonObject3, "max_send_amount") ? asJsonObject3.get("max_send_amount").getAsInt() : 5);
            }
            int asInt = 900;
            if (jsonObject.has("session")) {
                JsonObject asJsonObject4 = jsonObject.getAsJsonObject("session");
                if (asJsonObject4.has("timeout")) {
                    asInt = asJsonObject4.get("timeout").getAsInt();
                }
            }
            if (jsonObject.has("ri")) {
                Cookie cookie2 = (Cookie) repository.load(Cookie.CONFIG_COOKIE, Cookie.class).get();
                if (cookie2 == null) {
                    cookie2 = new Cookie(Cookie.CONFIG_COOKIE);
                }
                cookie2.putValue("isReportIncentivizedEnabled", Boolean.valueOf(jsonObject.getAsJsonObject("ri").get("enabled").getAsBoolean()));
                repository.save(cookie2);
            }
            if (jsonObject.has("config")) {
                jobRunner = jobRunner2;
                jobRunner.execute(ReconfigJob.makeJobInfo(this.appID).setDelay(jsonObject.getAsJsonObject("config").get("refresh_time").getAsLong()));
            } else {
                jobRunner = jobRunner2;
            }
            try {
                ((VisionController) serviceLocator.getService(VisionController.class)).setConfig(JsonUtil.hasNonNull(jsonObject, "vision") ? (VisionConfig) this.gson.fromJson((JsonElement) jsonObject.getAsJsonObject("vision"), VisionConfig.class) : new VisionConfig());
            } catch (DatabaseHelper.DBException unused) {
                Log.e(TAG, "not able to apply vision data config");
            }
            isInitialized = true;
            initCallback.onSuccess();
            VungleLogger.debug("Vungle#init", "onSuccess");
            isInitializing.set(false);
            SessionData sessionData = new SessionData();
            sessionData.setInitTimeStamp(System.currentTimeMillis());
            sessionData.setTimeout(asInt);
            ((RuntimeValues) ServiceLocator.getInstance(this.context).getService(RuntimeValues.class)).sessionData.set(sessionData);
            ((AppSession) ServiceLocator.getInstance(this.context).getService(AppSession.class)).setSessionData(sessionData).setSessionCallback(new AppSession.SessionCallback() { // from class: com.vungle.warren.Vungle.4
                @Override // com.vungle.warren.utility.AppSession.SessionCallback
                public void onSessionTimeout() {
                    Vungle._instance.hbpOrdinalViewCount.set(0);
                }
            }).observe();
            Collection<Placement> collection = repository.loadValidPlacements().get();
            jobRunner.execute(CleanupJob.makeJobInfo());
            if (collection != null) {
                final ArrayList arrayList2 = new ArrayList(collection);
                Collections.sort(arrayList2, new Comparator<Placement>() { // from class: com.vungle.warren.Vungle.5
                    @Override // java.util.Comparator
                    public int compare(Placement placement, Placement placement2) {
                        return Integer.valueOf(placement.getAutoCachePriority()).compareTo(Integer.valueOf(placement2.getAutoCachePriority()));
                    }
                });
                Log.d(TAG, "starting jobs for autocached advs");
                ((Executors) serviceLocator.getService(Executors.class)).getUIExecutor().execute(new Runnable() { // from class: com.vungle.warren.Vungle.6
                    @Override // java.lang.Runnable
                    public void run() {
                        for (Placement placement : arrayList2) {
                            if (placement.isAutoCached()) {
                                adLoader.loadEndless(placement, 0L);
                            }
                        }
                    }
                });
            }
            jobRunner.execute(SendReportsJob.makeJobInfo(!z));
            jobRunner.execute(SendLogsJob.makeJobInfo());
        } catch (Throwable th) {
            isInitialized = false;
            isInitializing.set(false);
            Log.e(TAG, Log.getStackTraceString(th));
            if (th instanceof HttpException) {
                onInitError(initCallback, new VungleException(3));
                return;
            }
            if (th instanceof DatabaseHelper.DBException) {
                onInitError(initCallback, new VungleException(26));
            } else if ((th instanceof UnknownHostException) || (th instanceof SecurityException)) {
                onInitError(initCallback, new VungleException(33));
            } else {
                onInitError(initCallback, new VungleException(2));
            }
        }
    }

    public static boolean isInitialized() {
        return isInitialized && _instance.context != null;
    }

    public static void setIncentivizedFields(final String str, final String str2, final String str3, final String str4, final String str5) {
        Context context = _instance.context;
        if (context == null) {
            Log.e(TAG, "Vungle is not initialized, context is null");
        } else {
            final ServiceLocator serviceLocator = ServiceLocator.getInstance(context);
            ((Executors) serviceLocator.getService(Executors.class)).getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.Vungle.7
                @Override // java.lang.Runnable
                public void run() {
                    if (!Vungle.isInitialized()) {
                        Log.e(Vungle.TAG, "Vungle is not initialized");
                        return;
                    }
                    Repository repository = (Repository) serviceLocator.getService(Repository.class);
                    Cookie cookie = (Cookie) repository.load(Cookie.INCENTIVIZED_TEXT_COOKIE, Cookie.class).get();
                    if (cookie == null) {
                        cookie = new Cookie(Cookie.INCENTIVIZED_TEXT_COOKIE);
                    }
                    boolean z = false;
                    boolean z2 = true;
                    if (!TextUtils.isEmpty(str2)) {
                        cookie.putValue("title", str2);
                        z = true;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        cookie.putValue(TtmlNode.TAG_BODY, str3);
                        z = true;
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        cookie.putValue("continue", str4);
                        z = true;
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        cookie.putValue("close", str5);
                        z = true;
                    }
                    if (TextUtils.isEmpty(str)) {
                        z2 = z;
                    } else {
                        cookie.putValue("userID", str);
                    }
                    if (z2) {
                        try {
                            repository.save(cookie);
                        } catch (DatabaseHelper.DBException e) {
                            Log.e(Vungle.TAG, "Cannot save incentivized cookie", e);
                        }
                    }
                }
            });
        }
    }

    public static boolean canPlayAd(final String str) {
        final Context context = _instance.context;
        if (context == null) {
            Log.e(TAG, "Context is null");
            return false;
        }
        ServiceLocator serviceLocator = ServiceLocator.getInstance(context);
        Executors executors = (Executors) serviceLocator.getService(Executors.class);
        TimeoutProvider timeoutProvider = (TimeoutProvider) serviceLocator.getService(TimeoutProvider.class);
        return Boolean.TRUE.equals(new FutureResult(executors.getApiExecutor().submit(new Callable<Boolean>() { // from class: com.vungle.warren.Vungle.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() {
                Advertisement advertisement;
                if (!Vungle.isInitialized()) {
                    Log.e(Vungle.TAG, "Vungle is not initialized");
                    return false;
                }
                Repository repository = (Repository) ServiceLocator.getInstance(context).getService(Repository.class);
                Placement placement = (Placement) repository.load(str, Placement.class).get();
                if (placement == null || !placement.isValid() || (advertisement = repository.findValidAdvertisementForPlacement(str).get()) == null || placement.getPlacementAdType() == 1 || (!AdConfig.AdSize.isDefaultAdSize(placement.getAdSize()) && !placement.getAdSize().equals(advertisement.getAdConfig().getAdSize()))) {
                    return false;
                }
                return Boolean.valueOf(Vungle.canPlayAd(advertisement));
            }
        })).get(timeoutProvider.getTimeout(), TimeUnit.MILLISECONDS));
    }

    static boolean canPlayAd(Advertisement advertisement) {
        Context context = _instance.context;
        if (context == null) {
            return false;
        }
        return ((AdLoader) ServiceLocator.getInstance(context).getService(AdLoader.class)).canPlayAd(advertisement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onPlayError(String str, PlayAdCallback playAdCallback, VungleException vungleException) {
        if (playAdCallback != null) {
            playAdCallback.onError(str, vungleException);
        }
        if (vungleException != null) {
            VungleLogger.error("Vungle#playAd", (vungleException.getLocalizedMessage() == null || !vungleException.getLocalizedMessage().isEmpty()) ? Integer.toString(vungleException.getExceptionCode()) : vungleException.getLocalizedMessage());
        }
    }

    public static void playAd(String str, AdConfig adConfig, PlayAdCallback playAdCallback) {
        VungleLogger.debug("Vungle#playAd", "playAd call invoked");
        if (!isInitialized()) {
            Log.e(TAG, "Locator is not initialized");
            if (playAdCallback != null) {
                onPlayError(str, playAdCallback, new VungleException(9));
                return;
            }
            return;
        }
        ServiceLocator serviceLocator = ServiceLocator.getInstance(_instance.context);
        Executors executors = (Executors) serviceLocator.getService(Executors.class);
        Repository repository = (Repository) serviceLocator.getService(Repository.class);
        AdLoader adLoader = (AdLoader) serviceLocator.getService(AdLoader.class);
        VungleApiClient vungleApiClient = (VungleApiClient) serviceLocator.getService(VungleApiClient.class);
        executors.getBackgroundExecutor().execute(new AnonymousClass9(str, adLoader, new PlayAdCallbackWrapper(executors.getUIExecutor(), playAdCallback), repository, adConfig, vungleApiClient, executors));
    }

    /* JADX INFO: renamed from: com.vungle.warren.Vungle$9, reason: invalid class name */
    static class AnonymousClass9 implements Runnable {
        final /* synthetic */ AdLoader val$adLoader;
        final /* synthetic */ String val$id;
        final /* synthetic */ PlayAdCallback val$listener;
        final /* synthetic */ Repository val$repository;
        final /* synthetic */ Executors val$sdkExecutors;
        final /* synthetic */ AdConfig val$settings;
        final /* synthetic */ VungleApiClient val$vungleApiClient;

        AnonymousClass9(String str, AdLoader adLoader, PlayAdCallback playAdCallback, Repository repository, AdConfig adConfig, VungleApiClient vungleApiClient, Executors executors) {
            this.val$id = str;
            this.val$adLoader = adLoader;
            this.val$listener = playAdCallback;
            this.val$repository = repository;
            this.val$settings = adConfig;
            this.val$vungleApiClient = vungleApiClient;
            this.val$sdkExecutors = executors;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Boolean.TRUE.equals(Vungle._instance.playOperations.get(this.val$id)) || this.val$adLoader.isLoading(this.val$id)) {
                Vungle.onPlayError(this.val$id, this.val$listener, new VungleException(8));
                return;
            }
            final Placement placement = (Placement) this.val$repository.load(this.val$id, Placement.class).get();
            if (placement == null) {
                Vungle.onPlayError(this.val$id, this.val$listener, new VungleException(13));
                return;
            }
            if (AdConfig.AdSize.isBannerAdSize(placement.getAdSize())) {
                Vungle.onPlayError(this.val$id, this.val$listener, new VungleException(28));
                return;
            }
            final boolean z = false;
            final Advertisement advertisement = this.val$repository.findValidAdvertisementForPlacement(this.val$id).get();
            try {
                if (!Vungle.canPlayAd(advertisement)) {
                    if (advertisement != null && advertisement.getState() == 1) {
                        this.val$repository.saveAndApplyState(advertisement, this.val$id, 4);
                        if (placement.isAutoCached()) {
                            this.val$adLoader.loadEndless(placement, 0L);
                        }
                    }
                    z = true;
                } else {
                    advertisement.configure(this.val$settings);
                    this.val$repository.save(advertisement);
                }
                if (Vungle._instance.context != null) {
                    if (this.val$vungleApiClient.canCallWillPlayAd()) {
                        this.val$vungleApiClient.willPlayAd(placement.getId(), placement.isAutoCached(), z ? "" : advertisement.getAdToken()).enqueue(new Callback<JsonObject>() { // from class: com.vungle.warren.Vungle.9.1
                            @Override // com.vungle.warren.network.Callback
                            public void onResponse(Call<JsonObject> call, final Response<JsonObject> response) {
                                AnonymousClass9.this.val$sdkExecutors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.Vungle.9.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        JsonObject jsonObject;
                                        Advertisement advertisement2 = null;
                                        if (response.isSuccessful() && (jsonObject = (JsonObject) response.body()) != null && jsonObject.has("ad")) {
                                            try {
                                                Advertisement advertisement3 = new Advertisement(jsonObject.getAsJsonObject("ad"));
                                                try {
                                                    advertisement3.configure(AnonymousClass9.this.val$settings);
                                                    AnonymousClass9.this.val$repository.saveAndApplyState(advertisement3, AnonymousClass9.this.val$id, 0);
                                                    advertisement2 = advertisement3;
                                                } catch (IllegalArgumentException unused) {
                                                    advertisement2 = advertisement3;
                                                    VungleLogger.debug("Vungle#playAd", "streaming ads IllegalArgumentException");
                                                    Log.v(Vungle.TAG, "Will Play Ad did not respond with a replacement. Move on.");
                                                } catch (Exception e) {
                                                    e = e;
                                                    advertisement2 = advertisement3;
                                                    VungleLogger.error("Vungle#playAd", "streaming ads Exception :" + e.getLocalizedMessage());
                                                    Log.e(Vungle.TAG, "Error using will_play_ad!", e);
                                                }
                                            } catch (IllegalArgumentException unused2) {
                                            } catch (Exception e2) {
                                                e = e2;
                                            }
                                        }
                                        if (!z) {
                                            Vungle.renderAd(AnonymousClass9.this.val$id, AnonymousClass9.this.val$listener, placement, advertisement);
                                        } else if (advertisement2 == null) {
                                            Vungle.onPlayError(AnonymousClass9.this.val$id, AnonymousClass9.this.val$listener, new VungleException(1));
                                        } else {
                                            Vungle.renderAd(AnonymousClass9.this.val$id, AnonymousClass9.this.val$listener, placement, advertisement2);
                                        }
                                    }
                                });
                            }

                            @Override // com.vungle.warren.network.Callback
                            public void onFailure(Call<JsonObject> call, Throwable th) {
                                AnonymousClass9.this.val$sdkExecutors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.Vungle.9.1.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (z) {
                                            Vungle.onPlayError(AnonymousClass9.this.val$id, AnonymousClass9.this.val$listener, new VungleException(1));
                                        } else {
                                            Vungle.renderAd(AnonymousClass9.this.val$id, AnonymousClass9.this.val$listener, placement, advertisement);
                                        }
                                    }
                                });
                            }
                        });
                    } else if (z) {
                        Vungle.onPlayError(this.val$id, this.val$listener, new VungleException(1));
                    } else {
                        Vungle.renderAd(this.val$id, this.val$listener, placement, advertisement);
                    }
                }
            } catch (DatabaseHelper.DBException unused) {
                Vungle.onPlayError(this.val$id, this.val$listener, new VungleException(26));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void renderAd(String str, PlayAdCallback playAdCallback, Placement placement, Advertisement advertisement) {
        if (!isInitialized()) {
            Log.e(TAG, "Sdk is not initilized");
            return;
        }
        ServiceLocator serviceLocator = ServiceLocator.getInstance(_instance.context);
        VungleActivity.setEventListener(new AdEventListener(str, _instance.playOperations, playAdCallback, (Repository) serviceLocator.getService(Repository.class), (AdLoader) serviceLocator.getService(AdLoader.class), (JobRunner) serviceLocator.getService(JobRunner.class), (VisionController) serviceLocator.getService(VisionController.class), placement, advertisement) { // from class: com.vungle.warren.Vungle.10
            @Override // com.vungle.warren.AdEventListener
            protected void onFinished() {
                super.onFinished();
                VungleActivity.setEventListener(null);
            }
        });
        Intent intent = new Intent(_instance.context, (Class<?>) VungleActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("placement", str);
        if (Build.VERSION.SDK_INT >= 29) {
            _instance.context.startActivity(intent);
        } else {
            ActivityManager.startWhenForeground(_instance.context, intent, null);
        }
    }

    private static void onLoadError(String str, LoadAdCallback loadAdCallback, VungleException vungleException) {
        if (loadAdCallback != null) {
            loadAdCallback.onError(str, vungleException);
        }
        if (vungleException != null) {
            VungleLogger.error("Vungle#loadAd", (vungleException.getLocalizedMessage() == null || !vungleException.getLocalizedMessage().isEmpty()) ? Integer.toString(vungleException.getExceptionCode()) : vungleException.getLocalizedMessage());
        }
    }

    public static void loadAd(String str, LoadAdCallback loadAdCallback) {
        loadAd(str, new AdConfig(), loadAdCallback);
    }

    public static void loadAd(String str, AdConfig adConfig, LoadAdCallback loadAdCallback) {
        VungleLogger.debug("Vungle#loadAd", "loadAd API call invoked");
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized");
            if (loadAdCallback != null) {
                onLoadError(str, loadAdCallback, new VungleException(9));
                return;
            }
            return;
        }
        if (adConfig != null && !AdConfig.AdSize.isDefaultAdSize(adConfig.getAdSize()) && loadAdCallback != null) {
            onLoadError(str, loadAdCallback, new VungleException(29));
        }
        loadAdInternal(str, adConfig, loadAdCallback);
    }

    static void loadAdInternal(String str, AdConfig adConfig, LoadAdCallback loadAdCallback) {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized");
            if (loadAdCallback != null) {
                onLoadError(str, loadAdCallback, new VungleException(9));
                return;
            }
            return;
        }
        ServiceLocator serviceLocator = ServiceLocator.getInstance(_instance.context);
        LoadAdCallbackWrapper loadAdCallbackWrapper = new LoadAdCallbackWrapper(((Executors) serviceLocator.getService(Executors.class)).getUIExecutor(), loadAdCallback);
        AdLoader adLoader = (AdLoader) serviceLocator.getService(AdLoader.class);
        if (adConfig == null) {
            adConfig = new AdConfig();
        }
        adLoader.load(str, adConfig, loadAdCallbackWrapper);
    }

    private static void clearCache() {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized");
        } else {
            final ServiceLocator serviceLocator = ServiceLocator.getInstance(_instance.context);
            ((Executors) serviceLocator.getService(Executors.class)).getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.Vungle.11
                @Override // java.lang.Runnable
                public void run() {
                    ((Downloader) serviceLocator.getService(Downloader.class)).cancelAll();
                    ((AdLoader) serviceLocator.getService(AdLoader.class)).clear();
                    ((Repository) serviceLocator.getService(Repository.class)).clearAllData();
                    Vungle._instance.playOperations.clear();
                    Vungle._instance.ccpaStatus.set(null);
                    Vungle._instance.configure(((RuntimeValues) serviceLocator.getService(RuntimeValues.class)).initCallback.get(), true);
                }
            });
        }
    }

    private static void clearAdvertisements() {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized");
        } else {
            final ServiceLocator serviceLocator = ServiceLocator.getInstance(_instance.context);
            ((Executors) serviceLocator.getService(Executors.class)).getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.Vungle.12
                @Override // java.lang.Runnable
                public void run() {
                    ((Downloader) serviceLocator.getService(Downloader.class)).cancelAll();
                    ((AdLoader) serviceLocator.getService(AdLoader.class)).clear();
                    final Repository repository = (Repository) serviceLocator.getService(Repository.class);
                    ((Executors) serviceLocator.getService(Executors.class)).getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.Vungle.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            List list = (List) repository.loadAll(Advertisement.class).get();
                            if (list != null) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    try {
                                        repository.deleteAdvertisement(((Advertisement) it.next()).getId());
                                    } catch (DatabaseHelper.DBException unused) {
                                    }
                                }
                            }
                        }
                    });
                }
            });
        }
    }

    public static VungleNativeAd getNativeAd(String str, AdConfig adConfig, PlayAdCallback playAdCallback) {
        if (adConfig == null) {
            adConfig = new AdConfig();
        }
        if (AdConfig.AdSize.isDefaultAdSize(adConfig.getAdSize())) {
            return getNativeAdInternal(str, adConfig, playAdCallback);
        }
        if (playAdCallback == null) {
            return null;
        }
        Log.e(TAG, "Please use Banners.getBanner(... ) to retrieve Banner Ad");
        playAdCallback.onError(str, new VungleException(29));
        return null;
    }

    static VungleNativeView getNativeAdInternal(String str, AdConfig adConfig, PlayAdCallback playAdCallback) {
        Context context = _instance.context;
        if (context == null) {
            Log.e(TAG, "Vungle is not initialized, returned VungleNativeAd = null");
            if (playAdCallback != null) {
                playAdCallback.onError(str, new VungleException(9));
            }
            return null;
        }
        ServiceLocator serviceLocator = ServiceLocator.getInstance(context);
        AdLoader adLoader = (AdLoader) serviceLocator.getService(AdLoader.class);
        if (Boolean.TRUE.equals(_instance.playOperations.get(str)) || adLoader.isLoading(str)) {
            Log.e(TAG, "Playing or Loading operation ongoing. Playing " + _instance.playOperations.get(str) + " Loading: " + adLoader.isLoading(str));
            if (playAdCallback != null) {
                playAdCallback.onError(str, new VungleException(8));
            }
            return null;
        }
        return new VungleNativeView(_instance.context.getApplicationContext(), str, adConfig, (PresentationFactory) serviceLocator.getService(PresentationFactory.class), new AdEventListener(str, _instance.playOperations, playAdCallback, (Repository) serviceLocator.getService(Repository.class), adLoader, (JobRunner) serviceLocator.getService(JobRunner.class), (VisionController) serviceLocator.getService(VisionController.class), null, null));
    }

    public static Collection<String> getValidPlacements() {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized return empty placements list");
            return Collections.emptyList();
        }
        ServiceLocator serviceLocator = ServiceLocator.getInstance(_instance.context);
        Collection<String> collection = ((Repository) serviceLocator.getService(Repository.class)).getValidPlacementIds().get(((TimeoutProvider) serviceLocator.getService(TimeoutProvider.class)).getTimeout(), TimeUnit.MILLISECONDS);
        return collection == null ? Collections.emptyList() : collection;
    }

    static Collection<Placement> getValidPlacementModels() {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized return empty placements list");
            return Collections.emptyList();
        }
        ServiceLocator serviceLocator = ServiceLocator.getInstance(_instance.context);
        Collection<Placement> collection = ((Repository) serviceLocator.getService(Repository.class)).loadValidPlacements().get(((TimeoutProvider) serviceLocator.getService(TimeoutProvider.class)).getTimeout(), TimeUnit.MILLISECONDS);
        return collection == null ? Collections.emptyList() : collection;
    }

    public static void updateConsentStatus(Consent consent, String str) {
        if (consent == null) {
            Log.e(TAG, "Cannot set consent with a null consent, please check your code");
            return;
        }
        _instance.consent.set(consent);
        _instance.consentVersion = str;
        if (isInitialized() && isDepInit.get()) {
            saveGDPRConsent((Repository) ServiceLocator.getInstance(_instance.context).getService(Repository.class), _instance.consent.get(), _instance.consentVersion);
        } else {
            Log.e(TAG, "Vungle is not initialized");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveGDPRConsent(final Repository repository, final Consent consent, final String str) {
        repository.load(Cookie.CONSENT_COOKIE, Cookie.class, new Repository.LoadCallback<Cookie>() { // from class: com.vungle.warren.Vungle.13
            @Override // com.vungle.warren.persistence.Repository.LoadCallback
            public void onLoaded(Cookie cookie) {
                if (cookie == null) {
                    cookie = new Cookie(Cookie.CONSENT_COOKIE);
                }
                cookie.putValue("consent_status", consent == Consent.OPTED_IN ? Cookie.CONSENT_STATUS_OPTED_IN : Cookie.CONSENT_STATUS_OPTED_OUT);
                cookie.putValue("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
                cookie.putValue("consent_source", "publisher");
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                cookie.putValue("consent_message_version", str2);
                repository.save(cookie, null, false);
            }
        });
    }

    public static Consent getConsentStatus() {
        if (isInitialized() && isDepInit.get()) {
            ServiceLocator serviceLocator = ServiceLocator.getInstance(_instance.context);
            Cookie cookie = (Cookie) ((Repository) serviceLocator.getService(Repository.class)).load(Cookie.CONSENT_COOKIE, Cookie.class).get(((TimeoutProvider) serviceLocator.getService(TimeoutProvider.class)).getTimeout(), TimeUnit.MILLISECONDS);
            if (cookie == null) {
                return null;
            }
            String string = cookie.getString("consent_status");
            byte b = -1;
            int iHashCode = string.hashCode();
            if (iHashCode != -83053070) {
                if (iHashCode != 1230717015) {
                    if (iHashCode == 1720328225 && string.equals(Cookie.CONSENT_STATUS_OPTED_OUT)) {
                        b = 1;
                    }
                } else if (string.equals("opted_out_by_timeout")) {
                    b = 0;
                }
            } else if (string.equals(Cookie.CONSENT_STATUS_OPTED_IN)) {
                b = 2;
            }
            if (b == 0 || b == 1) {
                _instance.consent.set(Consent.OPTED_OUT);
                return Consent.OPTED_OUT;
            }
            if (b != 2) {
                return null;
            }
            _instance.consent.set(Consent.OPTED_IN);
            return Consent.OPTED_IN;
        }
        return _instance.consent.get();
    }

    public static String getConsentMessageVersion() {
        return _instance.consentVersion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Consent getConsent(Cookie cookie) {
        if (cookie == null) {
            return null;
        }
        return Cookie.CONSENT_STATUS_OPTED_IN.equals(cookie.getString("consent_status")) ? Consent.OPTED_IN : Consent.OPTED_OUT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getConsentMessageVersion(Cookie cookie) {
        if (cookie == null) {
            return null;
        }
        return cookie.getString("consent_message_version");
    }

    public static void updateCCPAStatus(Consent consent) {
        if (consent == null) {
            Log.e(TAG, "Unable to update CCPA status, Invalid input parameter.");
            return;
        }
        _instance.ccpaStatus.set(consent);
        if (!isInitialized() || !isDepInit.get()) {
            Log.e(TAG, "Vungle is not initialized");
        } else {
            updateCCPAStatus((Repository) ServiceLocator.getInstance(_instance.context).getService(Repository.class), consent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateCCPAStatus(final Repository repository, final Consent consent) {
        repository.load(Cookie.CCPA_COOKIE, Cookie.class, new Repository.LoadCallback<Cookie>() { // from class: com.vungle.warren.Vungle.14
            @Override // com.vungle.warren.persistence.Repository.LoadCallback
            public void onLoaded(Cookie cookie) {
                if (cookie == null) {
                    cookie = new Cookie(Cookie.CCPA_COOKIE);
                }
                cookie.putValue(Cookie.CCPA_CONSENT_STATUS, consent == Consent.OPTED_OUT ? Cookie.CONSENT_STATUS_OPTED_OUT : Cookie.CONSENT_STATUS_OPTED_IN);
                repository.save(cookie, null, false);
            }
        });
    }

    public static Consent getCCPAStatus() {
        return _instance.ccpaStatus.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Consent getCCPAStatus(Cookie cookie) {
        if (cookie == null) {
            return null;
        }
        return Cookie.CONSENT_STATUS_OPTED_OUT.equals(cookie.getString(Cookie.CCPA_CONSENT_STATUS)) ? Consent.OPTED_OUT : Consent.OPTED_IN;
    }

    public static void setHeaderBiddingCallback(HeaderBiddingCallback headerBiddingCallback) {
        Context context = _instance.context;
        if (context == null) {
            return;
        }
        ServiceLocator serviceLocator = ServiceLocator.getInstance(context);
        ((RuntimeValues) serviceLocator.getService(RuntimeValues.class)).headerBiddingCallback.set(new HeaderBiddingCallbackWrapper(((Executors) serviceLocator.getService(Executors.class)).getUIExecutor(), headerBiddingCallback));
    }

    public static String getAvailableBidTokens(final Context context, final int i) {
        if (context == null) {
            Log.e(TAG, "Context is null");
            return null;
        }
        ServiceLocator serviceLocator = ServiceLocator.getInstance(context);
        return (String) new FutureResult(((Executors) serviceLocator.getService(Executors.class)).getApiExecutor().submit(new Callable<String>() { // from class: com.vungle.warren.Vungle.15
            @Override // java.util.concurrent.Callable
            public String call() throws Exception {
                Vungle._instance.hbpOrdinalViewCount.incrementAndGet();
                List<String> list = ((Repository) ServiceLocator.getInstance(context).getService(Repository.class)).getAvailableBidTokens(i).get();
                return "2:" + new String(Base64.encode((((list == null || list.isEmpty()) ? "" : TextUtils.join(",", list)) + ":" + Vungle._instance.hbpOrdinalViewCount.toString()).getBytes(), 2), Charset.defaultCharset());
            }
        })).get(((TimeoutProvider) serviceLocator.getService(TimeoutProvider.class)).getTimeout(), TimeUnit.MILLISECONDS);
    }

    protected static void deInit() {
        Context context = _instance.context;
        if (context != null) {
            ServiceLocator serviceLocator = ServiceLocator.getInstance(context);
            if (serviceLocator.isCreated(CacheManager.class)) {
                ((CacheManager) serviceLocator.getService(CacheManager.class)).removeListener(cacheListener);
            }
            if (serviceLocator.isCreated(Downloader.class)) {
                ((Downloader) serviceLocator.getService(Downloader.class)).cancelAll();
            }
            if (serviceLocator.isCreated(AdLoader.class)) {
                ((AdLoader) serviceLocator.getService(AdLoader.class)).clear();
            }
            _instance.playOperations.clear();
        }
        ServiceLocator.deInit();
        isInitialized = false;
        isDepInit.set(false);
        isInitializing.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void stopPlaying() {
        if (_instance.context == null) {
            return;
        }
        Intent intent = new Intent(AdContract.AdvertisementBus.ACTION);
        intent.putExtra("command", AdContract.AdvertisementBus.STOP_ALL);
        LocalBroadcastManager.getInstance(_instance.context).sendBroadcast(intent);
    }

    static Context appContext() {
        Vungle vungle = _instance;
        if (vungle != null) {
            return vungle.context;
        }
        return null;
    }
}
