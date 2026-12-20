package com.vungle.warren;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.vungle.warren.downloader.AssetDownloadListener;
import com.vungle.warren.downloader.DownloadRequest;
import com.vungle.warren.downloader.Downloader;
import com.vungle.warren.error.VungleException;
import com.vungle.warren.model.AdAsset;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.JsonUtil;
import com.vungle.warren.model.Placement;
import com.vungle.warren.network.Call;
import com.vungle.warren.network.Callback;
import com.vungle.warren.network.Response;
import com.vungle.warren.omsdk.OMInjector;
import com.vungle.warren.persistence.CacheManager;
import com.vungle.warren.persistence.DatabaseHelper;
import com.vungle.warren.persistence.Repository;
import com.vungle.warren.tasks.DownloadJob;
import com.vungle.warren.tasks.JobRunner;
import com.vungle.warren.ui.HackMraid;
import com.vungle.warren.utility.Executors;
import com.vungle.warren.utility.FileUtility;
import com.vungle.warren.utility.UnzipUtility;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class AdLoader {
    private static final String DOWNLOAD_AD_CALLBACK_ON_DOWNLOAD_COMPLETED_CONTEXT = "AdLoader#DownloadAdCallback#onDownloadCompleted; loadAd sequence";
    private static final String DOWNNLOAD_AD_ASSETS_CONTEXT = "AdLoader#downnloadAdAssets; loadAd sequence";
    public static final long EXPONENTIAL_RATE = 2;
    private static final String FETCH_AD_METADATA_CONTEXT = "AdLoader#fetchAdMetadata; loadAd sequence";
    private static final String GET_ASSET_DOWNLOAD_LISTENER_CONTEXT = "AdLoader#getAssetDownloadListener; loadAd sequence";
    private static final String LOAD_AD_EXECUTE_CONTEXT = "AdLoader#loadAd#execute; loadAd sequence";
    private static final String NOT_A_DIR = "not a dir";
    private static final String ON_ASSET_DOWNLOAD_FINISHED_CONTEXT = "AdLoader#onAssetDownloadFinished; loadAd sequence";
    private static final String OP_ID_AND_ADVERTISEMENT_FORMAT = "op.id = %1$s; advertisement = %2$s";
    private static final String PLACEMENT_ID_AND_ADVERTISEMENT_FORMAT_2_3 = "placementId = %2$s; advertisement = %3$s";
    private static final String PLACEMENT_ID_AND_ADVERTISEMENT_FORMAT_3_4 = "placementId = %3$s; advertisement = %4$s";
    public static final int RETRY_COUNT = 5;
    public static final long RETRY_DELAY = 2000;
    private static final String STRING_AND_OP_ID_FORMAT = "%1$s; op.id = %2$s";
    private static final String TAG = AdLoader.class.getCanonicalName();
    private final CacheManager cacheManager;
    private final Downloader downloader;
    private final OMInjector omInjector;
    private final Repository repository;
    private final RuntimeValues runtimeValues;
    private final Executors sdkExecutors;
    private final OperationSequence sequence;
    private final VisionController visionController;
    private final VungleStaticApi vungleApi;
    private final VungleApiClient vungleApiClient;
    private final Map<String, Operation> loadOperations = new ConcurrentHashMap();
    private final Map<String, Operation> pendingOperations = new ConcurrentHashMap();
    private final List<Operation> startingOperations = new CopyOnWriteArrayList();
    private String sequenceLoadingId = null;
    private AtomicReference<JobRunner> jobRunnerRef = new AtomicReference<>();

    interface DownloadCallback {
        void onDownloadCompleted(String str, String str2);

        void onDownloadFailed(VungleException vungleException, String str, String str2);

        void onReady(String str, Placement placement, Advertisement advertisement);
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    public @interface Priority {
        public static final int HIGH = 1;
        public static final int HIGHEST = 0;
        public static final int LOWEST = Integer.MAX_VALUE;
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ReschedulePolicy {
        public static final int EXPONENTIAL = 0;
        public static final int EXPONENTIAL_ENDLESS_AD = 1;
    }

    private boolean recoverableServerCode(int i) {
        return i == 408 || (500 <= i && i < 600);
    }

    public static class Operation {
        long delay;
        final String id;
        boolean logError;
        int policy;
        int priority;
        int retry;
        long retryDelay;
        int retryLimit;
        final AdConfig.AdSize size;
        final Set<LoadAdCallback> loadAdCallbacks = new CopyOnWriteArraySet();
        List<DownloadRequest> requests = new CopyOnWriteArrayList();
        final AtomicBoolean loading = new AtomicBoolean();

        Operation(String str, AdConfig.AdSize adSize, long j, long j2, int i, int i2, int i3, boolean z, int i4, LoadAdCallback... loadAdCallbackArr) {
            this.id = str;
            this.delay = j;
            this.retryDelay = j2;
            this.retryLimit = i;
            this.policy = i2;
            this.retry = i3;
            this.size = adSize;
            this.logError = z;
            this.priority = i4;
            if (loadAdCallbackArr != null) {
                this.loadAdCallbacks.addAll(Arrays.asList(loadAdCallbackArr));
            }
        }

        Operation delay(long j) {
            return new Operation(this.id, this.size, j, this.retryDelay, this.retryLimit, this.policy, this.retry, this.logError, this.priority, (LoadAdCallback[]) this.loadAdCallbacks.toArray(new LoadAdCallback[0]));
        }

        Operation retryDelay(long j) {
            return new Operation(this.id, this.size, this.delay, j, this.retryLimit, this.policy, this.retry, this.logError, this.priority, (LoadAdCallback[]) this.loadAdCallbacks.toArray(new LoadAdCallback[0]));
        }

        Operation retry(int i) {
            return new Operation(this.id, this.size, this.delay, this.retryDelay, this.retryLimit, this.policy, i, this.logError, this.priority, (LoadAdCallback[]) this.loadAdCallbacks.toArray(new LoadAdCallback[0]));
        }

        void merge(Operation operation) {
            this.delay = Math.min(this.delay, operation.delay);
            this.retryDelay = Math.min(this.retryDelay, operation.retryDelay);
            this.retryLimit = Math.min(this.retryLimit, operation.retryLimit);
            int i = operation.policy;
            if (i != 0) {
                i = this.policy;
            }
            this.policy = i;
            this.retry = Math.min(this.retry, operation.retry);
            this.logError |= operation.logError;
            this.priority = Math.min(this.priority, operation.priority);
            this.loadAdCallbacks.addAll(operation.loadAdCallbacks);
        }

        public String toString() {
            return "id=" + this.id + " size=" + this.size.toString() + " priority=" + this.priority + " policy=" + this.policy + " retry=" + this.retry + "/" + this.retryLimit + " delay=" + this.delay + "->" + this.retryDelay + " log=" + this.logError;
        }
    }

    public AdLoader(Executors executors, Repository repository, VungleApiClient vungleApiClient, CacheManager cacheManager, Downloader downloader, RuntimeValues runtimeValues, VungleStaticApi vungleStaticApi, VisionController visionController, OperationSequence operationSequence, OMInjector oMInjector) {
        this.sdkExecutors = executors;
        this.repository = repository;
        this.vungleApiClient = vungleApiClient;
        this.cacheManager = cacheManager;
        this.downloader = downloader;
        this.runtimeValues = runtimeValues;
        this.vungleApi = vungleStaticApi;
        this.visionController = visionController;
        this.sequence = operationSequence;
        this.omInjector = oMInjector;
    }

    public void init(JobRunner jobRunner) {
        this.jobRunnerRef.set(jobRunner);
        this.downloader.init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canReDownload(Advertisement advertisement) {
        List<AdAsset> list;
        if (advertisement == null || (!(advertisement.getState() == 0 || advertisement.getState() == 1) || (list = this.repository.loadAllAdAssets(advertisement.getId()).get()) == null || list.size() == 0)) {
            return false;
        }
        for (AdAsset adAsset : list) {
            if (adAsset.fileType == 1) {
                if (!fileIsValid(new File(adAsset.localPath), adAsset)) {
                    return false;
                }
            } else if (TextUtils.isEmpty(adAsset.serverPath)) {
                return false;
            }
        }
        return true;
    }

    public boolean canPlayAd(Advertisement advertisement) {
        if (advertisement == null || advertisement.getState() != 1) {
            return false;
        }
        return hasAssetsFor(advertisement.getId());
    }

    public boolean canRenderAd(Advertisement advertisement) {
        if (advertisement == null) {
            return false;
        }
        if (advertisement.getState() == 1 || advertisement.getState() == 2) {
            return hasAssetsFor(advertisement.getId());
        }
        return false;
    }

    public void clear() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(this.loadOperations.keySet());
        hashSet.addAll(this.pendingOperations.keySet());
        for (String str : hashSet) {
            Operation operationRemove = this.loadOperations.remove(str);
            this.startingOperations.remove(operationRemove);
            onError(operationRemove, 25);
            onError(this.pendingOperations.remove(str), 25);
        }
        for (Operation operation : this.startingOperations) {
            this.startingOperations.remove(operation);
            onError(operation, 25);
        }
        this.sdkExecutors.getBackgroundExecutor().submit(new Runnable() { // from class: com.vungle.warren.AdLoader.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator<OperationSequence.Entry> it = AdLoader.this.sequence.removeAll().iterator();
                while (it.hasNext()) {
                    AdLoader.this.onError(it.next().operation, 25);
                }
            }
        });
    }

    public boolean isLoading(String str) {
        Operation operation = this.loadOperations.get(str);
        return operation != null && operation.loading.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLoading(String str, boolean z) {
        Operation operation = this.loadOperations.get(str);
        if (operation != null) {
            operation.loading.set(z);
        }
    }

    public void loadPendingInternal(String str) {
        Operation operationRemove = this.pendingOperations.remove(str);
        if (operationRemove == null) {
            return;
        }
        load(operationRemove.delay(0L));
    }

    public void load(final Operation operation) {
        JobRunner jobRunner = this.jobRunnerRef.get();
        if (jobRunner == null) {
            VungleLogger.error("AdLoader#load; loadAd sequence", String.format("Cannot load operation %s; job runner is null", operation));
            onError(operation, 9);
            return;
        }
        Operation operationRemove = this.pendingOperations.remove(operation.id);
        if (operationRemove != null) {
            operation.merge(operationRemove);
        }
        if (operation.delay <= 0) {
            this.startingOperations.add(operation);
            this.sdkExecutors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.AdLoader.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AdLoader.this.startingOperations.contains(operation)) {
                        Operation operation2 = operation;
                        Operation operation3 = (Operation) AdLoader.this.loadOperations.get(operation2.id);
                        if (operation3 == null) {
                            OperationSequence.Entry entryRemove = AdLoader.this.sequence.remove(operation2.id);
                            if (entryRemove != null) {
                                entryRemove.operation.merge(operation2);
                                operation2 = entryRemove.operation;
                            }
                            if (operation2.priority <= 0) {
                                AdLoader.this.startLoading(operation2);
                            } else {
                                OperationSequence operationSequence = AdLoader.this.sequence;
                                if (entryRemove == null) {
                                    entryRemove = new OperationSequence.Entry(operation2);
                                }
                                operationSequence.offer(entryRemove);
                                AdLoader.this.tryLoadNextInQueue(null);
                            }
                        } else {
                            int i = operation3.priority;
                            operation3.merge(operation2);
                            if (operation3.priority < i) {
                                AdLoader.this.onChangePriority(operation3);
                            }
                        }
                        AdLoader.this.startingOperations.remove(operation2);
                    }
                }
            });
        } else {
            this.pendingOperations.put(operation.id, operation);
            jobRunner.execute(DownloadJob.makeJobInfo(operation.id).setDelay(operation.delay).setUpdateCurrent(true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoading(Operation operation) {
        this.loadOperations.put(operation.id, operation);
        loadAd(operation, new DownloadCallbackWrapper(this.sdkExecutors.getBackgroundExecutor(), new DownloadAdCallback()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryLoadNextInQueue(String str) {
        String str2 = this.sequenceLoadingId;
        if (str2 == null || str2.equals(str)) {
            this.sequenceLoadingId = null;
            OperationSequence.Entry entryPoll = this.sequence.poll();
            if (entryPoll != null) {
                this.sequenceLoadingId = entryPoll.operation.id;
                startLoading(entryPoll.operation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onChangePriority(Operation operation) {
        for (DownloadRequest downloadRequest : operation.requests) {
            downloadRequest.setPriority(getAssetPriority(operation.priority));
            this.downloader.updatePriority(downloadRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(Operation operation, int i) {
        Object[] objArr = new Object[2];
        objArr[0] = new VungleException(i);
        objArr[1] = operation != null ? operation : "null";
        VungleLogger.error("AdLoader#onError; loadAd sequence", String.format("Error %1$s occured; operation is %2$s", objArr));
        if (operation != null) {
            Iterator<LoadAdCallback> it = operation.loadAdCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onError(operation.id, new VungleException(i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VungleException reposeCodeToVungleException(int i) {
        if (recoverableServerCode(i)) {
            return new VungleException(22);
        }
        return new VungleException(21);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VungleException retrofitToVungleException(Throwable th) {
        if (th instanceof UnknownHostException) {
            return new VungleException(11);
        }
        if (th instanceof IOException) {
            return new VungleException(20);
        }
        return new VungleException(11);
    }

    private void loadAd(final Operation operation, final DownloadCallbackWrapper downloadCallbackWrapper) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.sdkExecutors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.AdLoader.3
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (AdLoader.this.vungleApi.isInitialized()) {
                    Placement placement = (Placement) AdLoader.this.repository.load(operation.id, Placement.class).get();
                    if (placement == null) {
                        VungleLogger.error(AdLoader.LOAD_AD_EXECUTE_CONTEXT, "placement not found for id" + operation.id);
                        downloadCallbackWrapper.onDownloadFailed(new VungleException(13), operation.id, null);
                        return;
                    }
                    if (placement.isValid()) {
                        if (!AdLoader.this.isSizeInvalid(placement, operation.size)) {
                            Advertisement advertisement = AdLoader.this.repository.findValidAdvertisementForPlacement(placement.getId()).get();
                            if (placement.getPlacementAdType() == 1 && advertisement != null && advertisement.getAdConfig().getAdSize() != operation.size) {
                                try {
                                    AdLoader.this.repository.deleteAdvertisement(advertisement.getId());
                                } catch (DatabaseHelper.DBException unused) {
                                    VungleLogger.error(AdLoader.LOAD_AD_EXECUTE_CONTEXT, "cannot delete advertisement, id = " + operation.id);
                                    downloadCallbackWrapper.onDownloadFailed(new VungleException(26), operation.id, null);
                                    return;
                                }
                            }
                            if (advertisement == null || !AdLoader.this.canPlayAd(advertisement)) {
                                if (AdLoader.this.canReDownload(advertisement)) {
                                    Log.d(AdLoader.TAG, "Found valid adv but not ready - downloading content");
                                    VungleSettings vungleSettings = AdLoader.this.runtimeValues.settings.get();
                                    if (vungleSettings != null && AdLoader.this.cacheManager.getBytesAvailable() >= vungleSettings.getMinimumSpaceForAd()) {
                                        AdLoader.this.setLoading(operation.id, true);
                                        if (advertisement.getState() != 0) {
                                            try {
                                                AdLoader.this.repository.saveAndApplyState(advertisement, operation.id, 0);
                                            } catch (DatabaseHelper.DBException unused2) {
                                                VungleLogger.error("AdLoader#loadAd#execute; loadAd sequence; canReDownload branch", "cannot save/apply NEW state, id = " + operation.id);
                                                downloadCallbackWrapper.onDownloadFailed(new VungleException(26), operation.id, null);
                                                return;
                                            }
                                        }
                                        advertisement.setAdRequestStartTime(jCurrentTimeMillis);
                                        advertisement.setAssetDownloadStartTime(System.currentTimeMillis());
                                        AdLoader.this.downloadAdAssets(operation, advertisement, downloadCallbackWrapper);
                                        return;
                                    }
                                    if (advertisement.getState() != 4) {
                                        try {
                                            AdLoader.this.repository.saveAndApplyState(advertisement, operation.id, 4);
                                        } catch (DatabaseHelper.DBException unused3) {
                                            VungleLogger.error("AdLoader#loadAd#execute; loadAd sequence; canReDownload branch", "cannot save/apply ERROR state, id = " + operation.id);
                                            downloadCallbackWrapper.onDownloadFailed(new VungleException(26), operation.id, null);
                                            return;
                                        }
                                    }
                                    VungleLogger.error(AdLoader.LOAD_AD_EXECUTE_CONTEXT, "failed to download assets, no space; id = " + operation.id);
                                    downloadCallbackWrapper.onDownloadFailed(new VungleException(19), operation.id, null);
                                    return;
                                }
                                if (placement.getWakeupTime() <= System.currentTimeMillis()) {
                                    Log.i(AdLoader.TAG, "didn't find cached adv for " + operation.id + " downloading ");
                                    if (advertisement != null) {
                                        try {
                                            AdLoader.this.repository.saveAndApplyState(advertisement, operation.id, 4);
                                        } catch (DatabaseHelper.DBException unused4) {
                                            VungleLogger.error("AdLoader#loadAd#execute; loadAd sequence; last else branch", "cannot save/apply ERROR state, id = " + operation.id);
                                            downloadCallbackWrapper.onDownloadFailed(new VungleException(26), operation.id, null);
                                            return;
                                        }
                                    }
                                    VungleSettings vungleSettings2 = AdLoader.this.runtimeValues.settings.get();
                                    if (vungleSettings2 == null || AdLoader.this.cacheManager.getBytesAvailable() >= vungleSettings2.getMinimumSpaceForAd()) {
                                        Log.d(AdLoader.TAG, "No adv for placement " + placement.getId() + " getting new data ");
                                        AdLoader.this.setLoading(operation.id, true);
                                        AdLoader.this.fetchAdMetadata(operation, placement, downloadCallbackWrapper);
                                        return;
                                    }
                                    VungleLogger.error("AdLoader#loadAd#execute; loadAd sequence; last else branch", String.format("no space to load, isAutoCached = %1$s, id = %2$s", Boolean.valueOf(placement.isAutoCached()), operation.id));
                                    downloadCallbackWrapper.onDownloadFailed(new VungleException(placement.isAutoCached() ? 18 : 17), operation.id, null);
                                    return;
                                }
                                downloadCallbackWrapper.onDownloadFailed(new VungleException(1), operation.id, null);
                                VungleLogger.warn("AdLoader#loadAd#execute; loadAd sequence; snoozed branch", String.format("Placement with id %s is snoozed ", placement.getId()));
                                Log.w(AdLoader.TAG, "Placement " + placement.getId() + " is  snoozed");
                                if (placement.isAutoCached()) {
                                    Log.d(AdLoader.TAG, "Placement " + placement.getId() + " is sleeping rescheduling it ");
                                    AdLoader.this.loadEndless(placement, operation.size, placement.getWakeupTime() - System.currentTimeMillis());
                                    return;
                                }
                                return;
                            }
                            AdLoader.this.tryLoadNextInQueue(operation.id);
                            downloadCallbackWrapper.onReady(operation.id, placement, advertisement);
                            return;
                        }
                        VungleLogger.error(AdLoader.LOAD_AD_EXECUTE_CONTEXT, "size is invalid, size = " + operation.size);
                        downloadCallbackWrapper.onDownloadFailed(new VungleException(28), operation.id, null);
                        return;
                    }
                    downloadCallbackWrapper.onDownloadFailed(new VungleException(5), operation.id, null);
                    return;
                }
                VungleLogger.error(AdLoader.LOAD_AD_EXECUTE_CONTEXT, "Vungle is not initialized");
                downloadCallbackWrapper.onDownloadFailed(new VungleException(9), operation.id, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSizeInvalid(Placement placement, AdConfig.AdSize adSize) {
        if (placement.getPlacementAdType() != 1 || AdConfig.AdSize.isBannerAdSize(adSize)) {
            return placement.getPlacementAdType() == 0 && AdConfig.AdSize.isBannerAdSize(adSize);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchAdMetadata(final Operation operation, Placement placement, final DownloadCallback downloadCallback) {
        final HeaderBiddingCallback headerBiddingCallback = this.runtimeValues.headerBiddingCallback.get();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.vungleApiClient.requestAd(operation.id, AdConfig.AdSize.isBannerAdSize(operation.size) ? operation.size.getName() : "", placement.isHeaderBidding(), this.visionController.isEnabled() ? this.visionController.getPayload() : null).enqueue(new Callback<JsonObject>() { // from class: com.vungle.warren.AdLoader.4
            @Override // com.vungle.warren.network.Callback
            public void onFailure(Call<JsonObject> call, Throwable th) {
                VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, String.format("failed to request ad, id = %1$s, throwable = %2$s", operation.id, th));
                downloadCallback.onDownloadFailed(AdLoader.this.retrofitToVungleException(th), operation.id, null);
            }

            @Override // com.vungle.warren.network.Callback
            public void onResponse(Call<JsonObject> call, final Response<JsonObject> response) {
                AdLoader.this.sdkExecutors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.AdLoader.4.1
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        int state;
                        Placement placement2 = (Placement) AdLoader.this.repository.load(operation.id, Placement.class).get();
                        if (placement2 == null) {
                            Log.e(AdLoader.TAG, "Placement metadata not found for requested advertisement.");
                            VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, "Placement metadata not found for requested advertisement. id = " + operation.id);
                            downloadCallback.onDownloadFailed(new VungleException(2), operation.id, null);
                            return;
                        }
                        if (!response.isSuccessful()) {
                            long retryAfterHeaderValue = AdLoader.this.vungleApiClient.getRetryAfterHeaderValue(response);
                            if (retryAfterHeaderValue <= 0 || !placement2.isAutoCached()) {
                                Log.e(AdLoader.TAG, "Failed to retrieve advertisement information");
                                VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, String.format("Response was not successful, not retrying;id = %1$s; responseCode = %2$s", operation.id, Integer.valueOf(response.code())));
                                downloadCallback.onDownloadFailed(AdLoader.this.reposeCodeToVungleException(response.code()), operation.id, null);
                                return;
                            } else {
                                AdLoader.this.loadEndless(placement2, operation.size, retryAfterHeaderValue);
                                VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, "Response was not successful, retrying; id = " + operation.id);
                                downloadCallback.onDownloadFailed(new VungleException(14), operation.id, null);
                                return;
                            }
                        }
                        JsonObject jsonObject = (JsonObject) response.body();
                        Log.d(AdLoader.TAG, "Ads Response: " + jsonObject);
                        if (jsonObject != null && jsonObject.has("ads") && !jsonObject.get("ads").isJsonNull()) {
                            JsonArray asJsonArray = jsonObject.getAsJsonArray("ads");
                            if (asJsonArray == null || asJsonArray.size() == 0) {
                                VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, "Response was successful, but no ads; id = " + operation.id);
                                downloadCallback.onDownloadFailed(new VungleException(1), operation.id, null);
                                return;
                            }
                            JsonObject asJsonObject = asJsonArray.get(0).getAsJsonObject();
                            try {
                                Advertisement advertisement = new Advertisement(asJsonObject);
                                if (AdLoader.this.visionController.isEnabled()) {
                                    JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("ad_markup");
                                    if (JsonUtil.hasNonNull(asJsonObject2, "data_science_cache")) {
                                        AdLoader.this.visionController.setDataScienceCache(asJsonObject2.get("data_science_cache").getAsString());
                                    } else {
                                        AdLoader.this.visionController.setDataScienceCache(null);
                                    }
                                }
                                Advertisement advertisement2 = (Advertisement) AdLoader.this.repository.load(advertisement.getId(), Advertisement.class).get();
                                if (advertisement2 != null && ((state = advertisement2.getState()) == 0 || state == 1 || state == 2)) {
                                    Log.d(AdLoader.TAG, "Operation Cancelled");
                                    downloadCallback.onDownloadFailed(new VungleException(25), operation.id, null);
                                    return;
                                }
                                if (placement2.isHeaderBidding() && headerBiddingCallback != null) {
                                    headerBiddingCallback.onBidTokenAvailable(operation.id, advertisement.getBidToken());
                                }
                                AdLoader.this.repository.deleteAdvertisement(advertisement.getId());
                                Set<Map.Entry<String, String>> setEntrySet = advertisement.getDownloadableUrls().entrySet();
                                File destinationDir = AdLoader.this.getDestinationDir(advertisement);
                                if (destinationDir != null && destinationDir.isDirectory()) {
                                    for (Map.Entry<String, String> entry : setEntrySet) {
                                        if (!URLUtil.isHttpsUrl(entry.getValue()) && !URLUtil.isHttpUrl(entry.getValue())) {
                                            VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, String.format("Response was successful, but one of downloadable urls is neither http nor https : url = %1$s; op.id = %2$s, ad.getId() = %3$s", entry.getValue(), operation.id, advertisement.getId()));
                                            downloadCallback.onDownloadFailed(new VungleException(11), operation.id, advertisement.getId());
                                            return;
                                        }
                                        AdLoader.this.saveAsset(advertisement, destinationDir, entry.getKey(), entry.getValue());
                                    }
                                    if (placement2.getPlacementAdType() == 1 && (advertisement.getAdType() != 1 || !"banner".equals(advertisement.getTemplateType()))) {
                                        Object[] objArr = new Object[3];
                                        objArr[0] = advertisement.getAdType() != 1 ? "ad type is not MRAID" : "advertisement template type is not banner";
                                        objArr[1] = operation.id;
                                        objArr[2] = advertisement.getId();
                                        VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, String.format("Response was successful, but placement is banner while %1$s; op.id = %2$s, ad.getId() = %3$s", objArr));
                                        downloadCallback.onDownloadFailed(new VungleException(1), operation.id, advertisement.getId());
                                        return;
                                    }
                                    advertisement.getAdConfig().setAdSize(operation.size);
                                    advertisement.setAdRequestStartTime(jCurrentTimeMillis);
                                    advertisement.setAssetDownloadStartTime(System.currentTimeMillis());
                                    AdLoader.this.repository.saveAndApplyState(advertisement, operation.id, 0);
                                    AdLoader.this.downloadAdAssets(operation, advertisement, downloadCallback);
                                    return;
                                }
                                Object[] objArr2 = new Object[3];
                                objArr2[0] = destinationDir == null ? "null" : AdLoader.NOT_A_DIR;
                                objArr2[1] = operation.id;
                                objArr2[2] = advertisement.getId();
                                VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, String.format("Response was successful, but adv directory is %1$s; op.id = %2$s, ad.getId() = %3$s", objArr2));
                                downloadCallback.onDownloadFailed(new VungleException(26), operation.id, advertisement.getId());
                                return;
                            } catch (DatabaseHelper.DBException e) {
                                VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, String.format("BadAd - DBException; can't proceed; placement = %1$s; op.id = %2$s; exception = %3$s", placement2, operation.id, e));
                                downloadCallback.onDownloadFailed(new VungleException(26), operation.id, null);
                                return;
                            } catch (IllegalArgumentException unused) {
                                JsonObject asJsonObject3 = asJsonObject.getAsJsonObject("ad_markup");
                                if (asJsonObject3.has("sleep")) {
                                    long asInt = asJsonObject3.get("sleep").getAsInt();
                                    placement2.snooze(asInt);
                                    try {
                                        VungleLogger.warn(AdLoader.FETCH_AD_METADATA_CONTEXT, String.format("badAd - snoozed placement %1$s; op.id = %2$s", placement2, operation.id));
                                        AdLoader.this.repository.save(placement2);
                                        if (placement2.isAutoCached()) {
                                            AdLoader.this.loadEndless(placement2, operation.size, asInt * 1000);
                                        }
                                    } catch (DatabaseHelper.DBException unused2) {
                                        VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, String.format("badAd - can't save snoozed placement %1$s; op.id = %2$s", placement2, operation.id));
                                        downloadCallback.onDownloadFailed(new VungleException(26), operation.id, null);
                                        return;
                                    }
                                }
                                VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, String.format("badAd; can't proceed %1$s; op.id = %2$s", placement2, operation.id));
                                downloadCallback.onDownloadFailed(new VungleException(1), operation.id, null);
                                return;
                            }
                        }
                        VungleLogger.error(AdLoader.FETCH_AD_METADATA_CONTEXT, String.format("Response has no ads; placement = %1$s;op.id = %2$s; response = %3$s", placement2, operation.id, jsonObject));
                        downloadCallback.onDownloadFailed(new VungleException(1), operation.id, null);
                    }
                });
            }
        });
    }

    File getDestinationDir(Advertisement advertisement) {
        return this.repository.getAdvertisementAssetDirectory(advertisement.getId()).get();
    }

    void saveAsset(Advertisement advertisement, File file, String str, String str2) throws DatabaseHelper.DBException {
        String str3 = file.getPath() + File.separator + str;
        int i = (str3.endsWith("postroll") || str3.endsWith(Advertisement.KEY_TEMPLATE)) ? 0 : 2;
        AdAsset adAsset = new AdAsset(advertisement.getId(), str2, str3);
        adAsset.status = 0;
        adAsset.fileType = i;
        try {
            this.repository.save(adAsset);
        } catch (DatabaseHelper.DBException e) {
            VungleLogger.error("AdLoader#saveAsset; loadAd sequence", String.format("Can't save adAsset %1$s; exception = %2$s", adAsset, e));
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadAdAssets(Operation operation, Advertisement advertisement, DownloadCallback downloadCallback) throws Throwable {
        tryLoadNextInQueue(operation.id);
        operation.requests.clear();
        for (Map.Entry<String, String> entry : advertisement.getDownloadableUrls().entrySet()) {
            if (TextUtils.isEmpty(entry.getKey()) || TextUtils.isEmpty(entry.getValue()) || !URLUtil.isValidUrl(entry.getValue())) {
                VungleLogger.error(DOWNNLOAD_AD_ASSETS_CONTEXT, String.format("One or more ad asset URLs is empty or not valid;op.id = %1$s; advertisement = %2$s", operation.id, advertisement));
                downloadCallback.onDownloadFailed(new VungleException(11), operation.id, null);
                Log.e(TAG, "Aborting, Failed to download Ad assets for: " + advertisement.getId());
                return;
            }
        }
        DownloadCallbackWrapper downloadCallbackWrapper = new DownloadCallbackWrapper(this.sdkExecutors.getUIExecutor(), downloadCallback);
        try {
            this.repository.save(advertisement);
            List<AdAsset> list = this.repository.loadAllAdAssets(advertisement.getId()).get();
            if (list == null) {
                VungleLogger.error(DOWNNLOAD_AD_ASSETS_CONTEXT, String.format("Cannot load all ad assets; op.id = %1$s; advertisement = %2$s", operation.id, advertisement));
                downloadCallbackWrapper.onDownloadFailed(new VungleException(26), operation.id, advertisement.getId());
                return;
            }
            for (AdAsset adAsset : list) {
                if (adAsset.status == 3) {
                    if (fileIsValid(new File(adAsset.localPath), adAsset)) {
                        continue;
                    } else if (adAsset.fileType == 1) {
                        VungleLogger.error(DOWNNLOAD_AD_ASSETS_CONTEXT, String.format("Cannot download ad assets - asset filetype is zip_asset;op.id = %1$s; advertisement = %2$s", operation.id, advertisement));
                        downloadCallbackWrapper.onDownloadFailed(new VungleException(24), operation.id, advertisement.getId());
                        return;
                    }
                }
                if (adAsset.status != 4 || adAsset.fileType != 0) {
                    if (TextUtils.isEmpty(adAsset.serverPath)) {
                        VungleLogger.error(DOWNNLOAD_AD_ASSETS_CONTEXT, String.format("Cannot download ad assets - empty ;op.id = %1$s; advertisement = %2$s", operation.id, advertisement));
                        downloadCallbackWrapper.onDownloadFailed(new VungleException(24), operation.id, advertisement.getId());
                        return;
                    }
                    DownloadRequest downloadRequest = getDownloadRequest(adAsset, operation.priority);
                    if (adAsset.status == 1) {
                        this.downloader.cancelAndAwait(downloadRequest, 1000L);
                        downloadRequest = getDownloadRequest(adAsset, operation.priority);
                    }
                    Log.d(TAG, "Starting download for " + adAsset);
                    adAsset.status = 1;
                    try {
                        this.repository.save(adAsset);
                        operation.requests.add(downloadRequest);
                    } catch (DatabaseHelper.DBException e) {
                        VungleLogger.error("AdLoader#downloadAdAssets; loadAd sequence", String.format("Can't save asset %1$s; exception = %2$s", adAsset, e));
                        downloadCallbackWrapper.onDownloadFailed(new VungleException(26), operation.id, advertisement.getId());
                        return;
                    }
                }
            }
            if (operation.requests.size() == 0) {
                onAssetDownloadFinished(operation.id, downloadCallbackWrapper, advertisement, Collections.EMPTY_LIST);
                return;
            }
            AssetDownloadListener assetDownloadListener = getAssetDownloadListener(advertisement, operation, downloadCallbackWrapper);
            Iterator<DownloadRequest> it = operation.requests.iterator();
            while (it.hasNext()) {
                this.downloader.download(it.next(), assetDownloadListener);
            }
        } catch (DatabaseHelper.DBException unused) {
            VungleLogger.error(DOWNNLOAD_AD_ASSETS_CONTEXT, String.format("Cannot save advertisement op.id = %1$s; advertisement = %2$s", operation.id, advertisement));
            downloadCallback.onDownloadFailed(new VungleException(26), operation.id, advertisement.getId());
        }
    }

    private DownloadRequest getDownloadRequest(AdAsset adAsset, int i) {
        return new DownloadRequest(3, getAssetPriority(i), adAsset.serverPath, adAsset.localPath, false, adAsset.identifier);
    }

    private int getAssetPriority(int i) {
        return Math.max(-2147483646, i);
    }

    /* JADX INFO: renamed from: com.vungle.warren.AdLoader$5, reason: invalid class name */
    class AnonymousClass5 implements AssetDownloadListener {
        AtomicLong downloadCount;
        List<AssetDownloadListener.DownloadError> errors = Collections.synchronizedList(new ArrayList());
        final /* synthetic */ Advertisement val$advertisement;
        final /* synthetic */ DownloadCallback val$callback;
        final /* synthetic */ Operation val$op;

        @Override // com.vungle.warren.downloader.AssetDownloadListener
        public void onProgress(AssetDownloadListener.Progress progress, DownloadRequest downloadRequest) {
        }

        AnonymousClass5(Operation operation, DownloadCallback downloadCallback, Advertisement advertisement) {
            this.val$op = operation;
            this.val$callback = downloadCallback;
            this.val$advertisement = advertisement;
            this.downloadCount = new AtomicLong(this.val$op.requests.size());
        }

        @Override // com.vungle.warren.downloader.AssetDownloadListener
        public void onError(final AssetDownloadListener.DownloadError downloadError, final DownloadRequest downloadRequest) {
            AdLoader.this.sdkExecutors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.AdLoader.5.1
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    Log.e(AdLoader.TAG, "Download Failed");
                    DownloadRequest downloadRequest2 = downloadRequest;
                    if (downloadRequest2 != null) {
                        String str = downloadRequest2.cookieString;
                        AdAsset adAsset = TextUtils.isEmpty(str) ? null : (AdAsset) AdLoader.this.repository.load(str, AdAsset.class).get();
                        if (adAsset != null) {
                            AnonymousClass5.this.errors.add(downloadError);
                            adAsset.status = 2;
                            try {
                                AdLoader.this.repository.save(adAsset);
                            } catch (DatabaseHelper.DBException unused) {
                                AnonymousClass5.this.errors.add(new AssetDownloadListener.DownloadError(-1, new VungleException(26), 4));
                            }
                        } else {
                            AnonymousClass5.this.errors.add(new AssetDownloadListener.DownloadError(-1, new IOException("Downloaded file not found!"), 1));
                        }
                    } else {
                        AnonymousClass5.this.errors.add(new AssetDownloadListener.DownloadError(-1, new RuntimeException("error in request"), 4));
                    }
                    if (AnonymousClass5.this.downloadCount.decrementAndGet() <= 0) {
                        AdLoader.this.onAssetDownloadFinished(AnonymousClass5.this.val$op.id, AnonymousClass5.this.val$callback, AnonymousClass5.this.val$advertisement, AnonymousClass5.this.errors);
                    }
                }
            });
        }

        @Override // com.vungle.warren.downloader.AssetDownloadListener
        public void onSuccess(final File file, final DownloadRequest downloadRequest) {
            AdLoader.this.sdkExecutors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.AdLoader.5.2
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    if (!file.exists()) {
                        VungleLogger.error(AdLoader.GET_ASSET_DOWNLOAD_LISTENER_CONTEXT, String.format("Downloaded file %1$s doesn't exist", file.getPath()));
                        AnonymousClass5.this.onError(new AssetDownloadListener.DownloadError(-1, new IOException("Downloaded file not found!"), 3), downloadRequest);
                        return;
                    }
                    String str = downloadRequest.cookieString;
                    AdAsset adAsset = str == null ? null : (AdAsset) AdLoader.this.repository.load(str, AdAsset.class).get();
                    if (adAsset != null) {
                        adAsset.fileType = AdLoader.this.isZip(file) ? 0 : 2;
                        adAsset.fileSize = file.length();
                        adAsset.status = 3;
                        try {
                            AdLoader.this.repository.save(adAsset);
                            if (AnonymousClass5.this.downloadCount.decrementAndGet() <= 0) {
                                AdLoader.this.onAssetDownloadFinished(AnonymousClass5.this.val$op.id, AnonymousClass5.this.val$callback, AnonymousClass5.this.val$advertisement, AnonymousClass5.this.errors);
                                return;
                            }
                            return;
                        } catch (DatabaseHelper.DBException e) {
                            VungleLogger.error(AdLoader.GET_ASSET_DOWNLOAD_LISTENER_CONTEXT, String.format("Can't save adAsset %1$s; exception = %2$s", adAsset, e));
                            AnonymousClass5.this.onError(new AssetDownloadListener.DownloadError(-1, new VungleException(26), 4), downloadRequest);
                            return;
                        }
                    }
                    Object[] objArr = new Object[2];
                    objArr[0] = str == null ? "id is null" : "repository returned null";
                    objArr[1] = downloadRequest;
                    VungleLogger.error(AdLoader.GET_ASSET_DOWNLOAD_LISTENER_CONTEXT, String.format("adAsset is null because %1$s, downloadRequest = %2$s", objArr));
                    AnonymousClass5.this.onError(new AssetDownloadListener.DownloadError(-1, new IOException("Downloaded file not found!"), 1), downloadRequest);
                }
            });
        }
    }

    private AssetDownloadListener getAssetDownloadListener(Advertisement advertisement, Operation operation, DownloadCallback downloadCallback) {
        return new AnonymousClass5(operation, downloadCallback, advertisement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isZip(File file) {
        return file.getName().equals("postroll") || file.getName().equals(Advertisement.KEY_TEMPLATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x0261 A[EDGE_INSN: B:111:0x0261->B:89:0x0261 BREAK  A[LOOP:2: B:71:0x0216->B:112:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[LOOP:2: B:71:0x0216->B:112:?, LOOP_END, SYNTHETIC] */
    public void onAssetDownloadFinished(String str, DownloadCallback downloadCallback, Advertisement advertisement, List<AssetDownloadListener.DownloadError> list) throws Throwable {
        int i;
        if (list.isEmpty()) {
            List<AdAsset> list2 = this.repository.loadAllAdAssets(advertisement.getId()).get();
            if (list2 == null || list2.size() == 0) {
                Object[] objArr = new Object[3];
                objArr[0] = list2 != null ? "empty" : "null";
                objArr[1] = str;
                objArr[2] = advertisement;
                VungleLogger.error(ON_ASSET_DOWNLOAD_FINISHED_CONTEXT, String.format("Assets are %1$s; placementId = %2$s; advertisement = %3$s", objArr));
                downloadCallback.onDownloadFailed(new VungleException(24), str, advertisement.getId());
                return;
            }
            for (AdAsset adAsset : list2) {
                if (adAsset.status == 3) {
                    File file = new File(adAsset.localPath);
                    if (!fileIsValid(file, adAsset)) {
                        VungleLogger.error(ON_ASSET_DOWNLOAD_FINISHED_CONTEXT, String.format("Assets file not valid %1$s; asset = %2$s,placementId = %3$s; advertisement = %4$s", file.getPath(), adAsset.toString(), str, advertisement));
                        downloadCallback.onDownloadFailed(new VungleException(24), str, advertisement.getId());
                        return;
                    } else if (adAsset.fileType == 0) {
                        try {
                            unzipFile(advertisement, adAsset, file, list2);
                        } catch (DatabaseHelper.DBException e) {
                            VungleLogger.error(ON_ASSET_DOWNLOAD_FINISHED_CONTEXT, String.format("Issue(s) with database: exception = %1$s; asset = %2$s,placementId = %3$s; advertisement = %4$s", e, adAsset.toString(), str, advertisement));
                            downloadCallback.onDownloadFailed(new VungleException(26), str, advertisement.getId());
                            return;
                        } catch (IOException unused) {
                            VungleLogger.error(ON_ASSET_DOWNLOAD_FINISHED_CONTEXT, String.format("Unzip failed %1$s; asset = %2$s,placementId = %3$s; advertisement = %4$s", file.getPath(), adAsset.toString(), str, advertisement));
                            this.downloader.dropCache(adAsset.serverPath);
                            downloadCallback.onDownloadFailed(new VungleException(24), str, advertisement.getId());
                            return;
                        }
                    } else {
                        continue;
                    }
                } else if (adAsset.fileType == 0 && adAsset.status != 4) {
                    VungleLogger.error(ON_ASSET_DOWNLOAD_FINISHED_CONTEXT, String.format("Zip asset left unprocessed asset = %1$s,placementId = %2$s; advertisement = %3$s", adAsset.toString(), str, advertisement));
                    downloadCallback.onDownloadFailed(new VungleException(24), str, advertisement.getId());
                    return;
                }
            }
            if (advertisement.getAdType() == 1) {
                File destinationDir = getDestinationDir(advertisement);
                if (destinationDir == null || !destinationDir.isDirectory()) {
                    Object[] objArr2 = new Object[3];
                    objArr2[0] = destinationDir != null ? NOT_A_DIR : "null";
                    objArr2[1] = str;
                    objArr2[2] = advertisement;
                    VungleLogger.error(ON_ASSET_DOWNLOAD_FINISHED_CONTEXT, String.format("Mraid ad; bad destinationDir - %1$splacementId = %2$s; advertisement = %3$s", objArr2));
                    downloadCallback.onDownloadFailed(new VungleException(26), str, advertisement.getId());
                    return;
                }
                if (advertisement.getOmEnabled()) {
                    try {
                        for (File file2 : this.omInjector.injectJsFiles(destinationDir)) {
                            AdAsset adAsset2 = new AdAsset(advertisement.getId(), null, file2.getPath());
                            adAsset2.fileSize = file2.length();
                            adAsset2.fileType = 2;
                            adAsset2.status = 3;
                            this.repository.save(adAsset2);
                        }
                    } catch (DatabaseHelper.DBException unused2) {
                        downloadCallback.onDownloadFailed(new VungleException(26), str, advertisement.getId());
                        return;
                    } catch (IOException unused3) {
                        downloadCallback.onDownloadFailed(new VungleException(24), str, advertisement.getId());
                        return;
                    }
                }
                Log.d(TAG, "saving MRAID for " + advertisement.getId());
                advertisement.setMraidAssetDir(destinationDir);
                try {
                    this.repository.save(advertisement);
                } catch (DatabaseHelper.DBException e2) {
                    VungleLogger.error(ON_ASSET_DOWNLOAD_FINISHED_CONTEXT, String.format("Issue(s) with database: can't save advertisement;exception = %1$s; placementId = %2$s; advertisement = %3$s", e2, str, advertisement));
                    downloadCallback.onDownloadFailed(new VungleException(26), str, advertisement.getId());
                    return;
                }
            }
            downloadCallback.onDownloadCompleted(str, advertisement.getId());
            return;
        }
        VungleException vungleException = null;
        for (AssetDownloadListener.DownloadError downloadError : list) {
            if (VungleException.getExceptionCode(downloadError.cause) == 26) {
                vungleException = new VungleException(26);
                break;
            }
            if (recoverableServerCode(downloadError.serverCode) && downloadError.reason == 1) {
                vungleException = new VungleException(23);
            } else {
                if (downloadError.reason == 0) {
                    vungleException = new VungleException(23);
                } else {
                    i = 24;
                    vungleException = new VungleException(24);
                }
                if (vungleException.getExceptionCode() == i) {
                    break;
                }
            }
            i = 24;
            if (vungleException.getExceptionCode() == i) {
                break;
                break;
            }
        }
        downloadCallback.onDownloadFailed(vungleException, str, advertisement.getId());
    }

    private class DownloadAdCallback implements DownloadCallback {
        private DownloadAdCallback() {
        }

        @Override // com.vungle.warren.AdLoader.DownloadCallback
        public void onDownloadCompleted(String str, String str2) {
            Log.d(AdLoader.TAG, "download completed " + str);
            Placement placement = (Placement) AdLoader.this.repository.load(str, Placement.class).get();
            if (placement == null) {
                VungleLogger.error(AdLoader.DOWNLOAD_AD_CALLBACK_ON_DOWNLOAD_COMPLETED_CONTEXT, String.format("loaded placement is null: placementId = %1$s; advertisementId = %2$s", str, str2));
                onDownloadFailed(new VungleException(13), str, str2);
                return;
            }
            Advertisement advertisement = TextUtils.isEmpty(str2) ? null : (Advertisement) AdLoader.this.repository.load(str2, Advertisement.class).get();
            if (advertisement == null) {
                VungleLogger.error(AdLoader.DOWNLOAD_AD_CALLBACK_ON_DOWNLOAD_COMPLETED_CONTEXT, String.format("advertisement is null: placementId = %1$s; advertisementId = %2$s", str, str2));
                onDownloadFailed(new VungleException(11), str, str2);
                return;
            }
            advertisement.setFinishedDownloadingTime(System.currentTimeMillis());
            try {
                AdLoader.this.repository.saveAndApplyState(advertisement, str, 1);
                onReady(str, placement, advertisement);
            } catch (DatabaseHelper.DBException e) {
                VungleLogger.error(AdLoader.DOWNLOAD_AD_CALLBACK_ON_DOWNLOAD_COMPLETED_CONTEXT, String.format("Can't save/apply state READY: exception = %1$s;placementId = %2$s; advertisement = %3$s", e, str, advertisement));
                onDownloadFailed(new VungleException(26), str, str2);
            }
        }

        @Override // com.vungle.warren.AdLoader.DownloadCallback
        public void onReady(String str, Placement placement, Advertisement advertisement) {
            AdLoader.this.setLoading(str, false);
            HeaderBiddingCallback headerBiddingCallback = AdLoader.this.runtimeValues.headerBiddingCallback.get();
            if (placement.isHeaderBidding() && headerBiddingCallback != null) {
                headerBiddingCallback.adAvailableForBidToken(str, advertisement.getBidToken());
            }
            Log.i(AdLoader.TAG, "found already cached valid adv, calling onAdLoad " + str + " callback ");
            InitCallback initCallback = AdLoader.this.runtimeValues.initCallback.get();
            if (placement.isAutoCached() && initCallback != null) {
                initCallback.onAutoCacheAdAvailable(str);
            }
            Operation operation = (Operation) AdLoader.this.loadOperations.remove(str);
            if (operation != null) {
                placement.setAdSize(operation.size);
                try {
                    AdLoader.this.repository.save(placement);
                } catch (DatabaseHelper.DBException e) {
                    VungleLogger.error("AdLoader#DownloadAdCallback#onReady; loadAd sequence", String.format("Can't save placement: exception = %1$s;placement = %2$s; advertisement = %3$s", e, placement, advertisement));
                    onDownloadFailed(new VungleException(26), str, advertisement.getId());
                }
                Iterator<LoadAdCallback> it = operation.loadAdCallbacks.iterator();
                while (it.hasNext()) {
                    it.next().onAdLoad(str);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0097  */
        @Override // com.vungle.warren.AdLoader.DownloadCallback
        public void onDownloadFailed(VungleException vungleException, String str, String str2) {
            boolean z;
            boolean z2;
            int i;
            Operation operation = (Operation) AdLoader.this.loadOperations.remove(str);
            AdLoader.this.tryLoadNextInQueue(str);
            Placement placement = (Placement) AdLoader.this.repository.load(str, Placement.class).get();
            Advertisement advertisement = str2 == null ? null : (Advertisement) AdLoader.this.repository.load(str2, Advertisement.class).get();
            int i2 = 4;
            int i3 = 0;
            if (placement == null) {
                if (advertisement != null) {
                    try {
                        AdLoader.this.repository.saveAndApplyState(advertisement, str, 4);
                    } catch (DatabaseHelper.DBException unused) {
                        vungleException = new VungleException(26);
                    }
                }
                if (operation != null) {
                    Iterator<LoadAdCallback> it = operation.loadAdCallbacks.iterator();
                    while (it.hasNext()) {
                        it.next().onError(str, vungleException);
                    }
                }
                AdLoader.this.setLoading(str, false);
                return;
            }
            int exceptionCode = vungleException.getExceptionCode();
            if (exceptionCode == 1 || exceptionCode == 14) {
                z = true;
                z2 = false;
                i = 4;
            } else {
                if (exceptionCode != 20) {
                    if (exceptionCode == 25) {
                        z = true;
                    } else if (exceptionCode != 22) {
                        if (exceptionCode == 23 && advertisement != null) {
                            z = false;
                            z2 = true;
                            i = 0;
                        } else {
                            z = false;
                        }
                    }
                    z2 = false;
                    i = 4;
                }
                z = false;
                z2 = true;
                i = 4;
            }
            if (operation == null || operation.logError) {
                Log.e(AdLoader.TAG, "Failed to load Ad/Assets for " + str + ". Cause : ", vungleException);
            }
            AdLoader.this.setLoading(str, false);
            if (operation != null) {
                try {
                    if (operation.policy == 0) {
                        if (operation.retry < operation.retryLimit && z2) {
                            if (advertisement != null) {
                                AdLoader.this.repository.saveAndApplyState(advertisement, str, i);
                            }
                            AdLoader.this.load(operation.delay(operation.retryDelay).retryDelay(operation.retryDelay * 2).retry(operation.retry + 1));
                            return;
                        }
                    } else if (operation.policy == 1 && !z) {
                        int i4 = operation.retry;
                        if (i4 < operation.retryLimit && z2) {
                            i3 = i4 + 1;
                            i2 = i;
                        }
                        if (advertisement != null) {
                            AdLoader.this.repository.saveAndApplyState(advertisement, str, i2);
                        }
                        AdLoader.this.load(operation.delay(operation.retryDelay).retryDelay(operation.retryDelay * 2).retry(i3));
                        return;
                    }
                    if (advertisement != null) {
                        AdLoader.this.repository.saveAndApplyState(advertisement, str, 4);
                    }
                } catch (DatabaseHelper.DBException unused2) {
                    vungleException = new VungleException(26);
                }
                Iterator<LoadAdCallback> it2 = operation.loadAdCallbacks.iterator();
                while (it2.hasNext()) {
                    it2.next().onError(str, vungleException);
                }
            }
        }
    }

    public void load(String str, LoadAdCallback loadAdCallback) {
        load(new Operation(str, AdConfig.AdSize.VUNGLE_DEFAULT, 0L, 2000L, 5, 0, 0, true, 0, loadAdCallback));
    }

    public void load(String str, AdConfig adConfig, LoadAdCallback loadAdCallback) {
        load(new Operation(str, adConfig.getAdSize(), 0L, 2000L, 5, 0, 0, true, 0, loadAdCallback));
    }

    public void loadEndless(Placement placement, AdConfig.AdSize adSize, long j) {
        if (isSizeInvalid(placement, adSize)) {
            return;
        }
        load(new Operation(placement.getId(), adSize, j, 2000L, 5, 1, 0, false, placement.getAutoCachePriority(), new LoadAdCallback[0]));
    }

    public void loadEndless(Placement placement, long j) {
        loadEndless(placement, placement.getAdSize(), j);
    }

    private void unzipFile(Advertisement advertisement, AdAsset adAsset, final File file, List<AdAsset> list) throws Throwable {
        final ArrayList arrayList = new ArrayList();
        for (AdAsset adAsset2 : list) {
            if (adAsset2.fileType == 2) {
                arrayList.add(adAsset2.localPath);
            }
        }
        File destinationDir = getDestinationDir(advertisement);
        if (destinationDir == null || !destinationDir.isDirectory()) {
            Object[] objArr = new Object[2];
            objArr[0] = destinationDir == null ? "null" : NOT_A_DIR;
            objArr[1] = advertisement;
            VungleLogger.error("AdLoader#unzipFile; loadAd sequence", String.format("Can't unzip file: destination dir is %1$s; advertisement = %2$s", objArr));
            throw new IOException("Unable to access Destination Directory");
        }
        List<File> listUnzip = UnzipUtility.unzip(file.getPath(), destinationDir.getPath(), new UnzipUtility.Filter() { // from class: com.vungle.warren.AdLoader.6
            @Override // com.vungle.warren.utility.UnzipUtility.Filter
            public boolean matches(String str) {
                File file2 = new File(str);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    File file3 = new File((String) it.next());
                    if (file3.equals(file2)) {
                        return false;
                    }
                    if (file2.getPath().startsWith(file3.getPath() + File.separator)) {
                        return false;
                    }
                }
                return true;
            }
        });
        if (file.getName().equals(Advertisement.KEY_TEMPLATE)) {
            File file2 = new File(destinationDir.getPath() + File.separator + "mraid.js");
            if (file2.exists()) {
                PrintWriter printWriter = new PrintWriter(new BufferedWriter(new FileWriter(file2, true)));
                HackMraid.apply(printWriter);
                printWriter.close();
            }
        }
        for (File file3 : listUnzip) {
            AdAsset adAsset3 = new AdAsset(advertisement.getId(), null, file3.getPath());
            adAsset3.fileSize = file3.length();
            adAsset3.fileType = 1;
            adAsset3.parentId = adAsset.identifier;
            adAsset3.status = 3;
            this.repository.save(adAsset3);
        }
        Log.d(TAG, "Uzipped " + destinationDir);
        FileUtility.printDirectoryTree(destinationDir);
        adAsset.status = 4;
        this.repository.save(adAsset, new Repository.SaveCallback() { // from class: com.vungle.warren.AdLoader.7
            @Override // com.vungle.warren.persistence.Repository.SaveCallback
            public void onError(Exception exc) {
            }

            @Override // com.vungle.warren.persistence.Repository.SaveCallback
            public void onSaved() {
                AdLoader.this.sdkExecutors.getBackgroundExecutor().execute(new Runnable() { // from class: com.vungle.warren.AdLoader.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            FileUtility.delete(file);
                        } catch (IOException e) {
                            Log.e(AdLoader.TAG, "Error on deleting zip assets archive", e);
                        }
                    }
                });
            }
        });
    }

    boolean hasAssetsFor(String str) throws IllegalStateException {
        List<AdAsset> list = this.repository.loadAllAdAssets(str).get();
        if (list == null || list.size() == 0) {
            return false;
        }
        for (AdAsset adAsset : list) {
            if (adAsset.fileType == 0) {
                if (adAsset.status != 4) {
                    return false;
                }
            } else if (adAsset.status != 3 || !fileIsValid(new File(adAsset.localPath), adAsset)) {
                return false;
            }
        }
        return true;
    }

    private boolean fileIsValid(File file, AdAsset adAsset) {
        return file.exists() && file.length() == adAsset.fileSize;
    }

    Collection<Operation> getPendingOperations() {
        return this.pendingOperations.values();
    }

    Collection<Operation> getRunningOperations() {
        return this.loadOperations.values();
    }

    public void dropCache(String str) {
        List<AdAsset> list = this.repository.loadAllAdAssets(str).get();
        if (list == null) {
            Log.w(TAG, "No assets found in ad cache to cleanup");
            return;
        }
        Iterator<AdAsset> it = list.iterator();
        while (it.hasNext()) {
            this.downloader.dropCache(it.next().serverPath);
        }
    }
}
