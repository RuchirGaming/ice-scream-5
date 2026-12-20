package com.ironsource.sdk.controller;

import com.ironsource.sdk.Events.ISNEventParams;
import com.ironsource.sdk.Events.ISNEventsTracker;
import com.ironsource.sdk.Events.SDK5Events;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.constants.Events;
import com.ironsource.sdk.data.SSAFile;
import com.ironsource.sdk.precache.DownloadManager;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class ControllerHtmlFile {
    private static final String CONTROLLER_SOURCE_CODE = "controllerSourceCode";
    static final String CONTROLLER_SOURCE_DATA = "controllerSourceData";
    private static final String FALLBACK_PREFIX_FOR_FILES = "fallback_";
    private static final String NEXT_PREFIX_FOR_FILES = "next_";
    private String mCacheRootDir;
    private ControllerSourceStrategy mControllerSourceStrategy;
    private int mControllerSourceStrategyCode;
    private String mControllerUrl;
    private DownloadManager mDownloadManager;
    private long mLoadControllerStartTime;
    private LoadedControllerSource mLoadedControllerSource = LoadedControllerSource.NONE;

    public enum ControllerSourceStrategy {
        FETCH_FROM_SERVER_NO_FALLBACK,
        FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK,
        FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL
    }

    ControllerHtmlFile(JSONObject jSONObject, String str, String str2, DownloadManager downloadManager) {
        int iOptInt = jSONObject.optInt(Constants.ControllerConfigurationKeys.CONTROLLER_SOURCE_STRATEGY_KEY, -1);
        this.mControllerSourceStrategyCode = iOptInt;
        this.mControllerSourceStrategy = getSourceStrategyByCode(iOptInt);
        this.mCacheRootDir = str;
        this.mControllerUrl = str2;
        this.mDownloadManager = downloadManager;
    }

    private ControllerSourceStrategy getSourceStrategyByCode(int i) {
        if (i == 1) {
            return ControllerSourceStrategy.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK;
        }
        if (i == 2) {
            return ControllerSourceStrategy.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL;
        }
        return ControllerSourceStrategy.FETCH_FROM_SERVER_NO_FALLBACK;
    }

    private boolean wasControllerLoaded() {
        return this.mLoadedControllerSource != LoadedControllerSource.NONE;
    }

    void handleDownloadSuccess(Runnable runnable) {
        if (wasControllerLoaded()) {
            return;
        }
        if (this.mControllerSourceStrategy == ControllerSourceStrategy.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK) {
            deleteFallbackController();
        }
        LoadedControllerSource loadedControllerSource = LoadedControllerSource.CONTROLLER_FROM_SERVER;
        this.mLoadedControllerSource = loadedControllerSource;
        sendControllerHtmlSuccessEvent(loadedControllerSource);
        runnable.run();
    }

    void handleDownloadFailed(Runnable runnable, Runnable runnable2) {
        if (wasControllerLoaded()) {
            return;
        }
        if (this.mControllerSourceStrategy == ControllerSourceStrategy.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK && createControllerFromFallback()) {
            LoadedControllerSource loadedControllerSource = LoadedControllerSource.FALLBACK_CONTROLLER_RECOVERY;
            this.mLoadedControllerSource = loadedControllerSource;
            sendControllerHtmlSuccessEvent(loadedControllerSource);
            runnable.run();
            return;
        }
        sendControllerHtmlFailedEvent();
        runnable2.run();
    }

    boolean prepareControllerFile() {
        SSAFile sSAFile = new SSAFile(this.mControllerUrl, "");
        int i = AnonymousClass2.$SwitchMap$com$ironsource$sdk$controller$ControllerHtmlFile$ControllerSourceStrategy[this.mControllerSourceStrategy.ordinal()];
        if (i == 1) {
            deleteLastUsedController();
            downloadController(sSAFile, SDKUtils.getFileName(this.mControllerUrl));
            return false;
        }
        if (i == 2) {
            createFallbackController();
            downloadController(sSAFile, SDKUtils.getFileName(this.mControllerUrl));
            return false;
        }
        if (i == 3) {
            try {
                File controllerToLoad = getControllerToLoad();
                File fileForNextSession = getFileForNextSession();
                if (!fileForNextSession.exists() && !controllerToLoad.exists()) {
                    downloadController(sSAFile, SDKUtils.getFileName(this.mControllerUrl));
                    return false;
                }
                if (!fileForNextSession.exists() && controllerToLoad.exists()) {
                    LoadedControllerSource loadedControllerSource = LoadedControllerSource.MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                    this.mLoadedControllerSource = loadedControllerSource;
                    sendControllerHtmlSuccessEvent(loadedControllerSource);
                    downloadController(sSAFile, fileForNextSession.getName());
                    return true;
                }
                createFallbackController();
                if (createControllerFromPreviousSession()) {
                    LoadedControllerSource loadedControllerSource2 = LoadedControllerSource.PREPARED_CONTROLLER_LOADED;
                    this.mLoadedControllerSource = loadedControllerSource2;
                    sendControllerHtmlSuccessEvent(loadedControllerSource2);
                    deleteFallbackController();
                    downloadController(sSAFile, fileForNextSession.getName());
                    return true;
                }
                if (createControllerFromFallback()) {
                    LoadedControllerSource loadedControllerSource3 = LoadedControllerSource.FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                    this.mLoadedControllerSource = loadedControllerSource3;
                    sendControllerHtmlSuccessEvent(loadedControllerSource3);
                    downloadController(sSAFile, fileForNextSession.getName());
                    return true;
                }
                downloadController(sSAFile, SDKUtils.getFileName(this.mControllerUrl));
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.ControllerHtmlFile$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$ironsource$sdk$controller$ControllerHtmlFile$ControllerSourceStrategy;

        static {
            int[] iArr = new int[ControllerSourceStrategy.values().length];
            $SwitchMap$com$ironsource$sdk$controller$ControllerHtmlFile$ControllerSourceStrategy = iArr;
            try {
                iArr[ControllerSourceStrategy.FETCH_FROM_SERVER_NO_FALLBACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ironsource$sdk$controller$ControllerHtmlFile$ControllerSourceStrategy[ControllerSourceStrategy.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ironsource$sdk$controller$ControllerHtmlFile$ControllerSourceStrategy[ControllerSourceStrategy.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void downloadController(SSAFile sSAFile, String str) {
        if (this.mDownloadManager.isMobileControllerThreadLive()) {
            return;
        }
        this.mDownloadManager.downloadMobileControllerFile(sSAFile, str);
    }

    private void deleteLastUsedController() {
        IronSourceStorageUtils.deleteFile(getControllerToLoad());
    }

    private void deleteFallbackController() {
        IronSourceStorageUtils.deleteFile(getFallbackController());
    }

    private File getControllerToLoad() {
        return new File(this.mCacheRootDir, Constants.MOBILE_CONTROLLER_HTML);
    }

    private File getFileForNextSession() {
        return new File(this.mCacheRootDir, "next_mobileController.html");
    }

    private File getFallbackController() {
        return new File(this.mCacheRootDir, "fallback_mobileController.html");
    }

    private boolean isFallbackControllerExists() {
        return getFallbackController().exists();
    }

    void sendLoadControllerHtmlEvent() {
        ISNEventsTracker.logEvent(SDK5Events.loadControllerHtml, new ISNEventParams().addPair(Events.GENERAL_MSG, Integer.valueOf(this.mControllerSourceStrategyCode)).getData());
        this.mLoadControllerStartTime = System.currentTimeMillis();
    }

    private void sendControllerHtmlFailedEvent() {
        ISNEventParams iSNEventParamsAddPair = new ISNEventParams().addPair(Events.GENERAL_MSG, Integer.valueOf(this.mControllerSourceStrategyCode));
        if (this.mLoadControllerStartTime > 0) {
            iSNEventParamsAddPair.addPair(Events.TIMING_VALUE, Long.valueOf(System.currentTimeMillis() - this.mLoadControllerStartTime));
        }
        ISNEventsTracker.logEvent(SDK5Events.controllerHtmlFailed, iSNEventParamsAddPair.getData());
    }

    private void sendControllerHtmlSuccessEvent(LoadedControllerSource loadedControllerSource) {
        ISNEventParams iSNEventParamsAddPair = new ISNEventParams().addPair(Events.GENERAL_MSG, Integer.valueOf(this.mControllerSourceStrategyCode)).addPair(Events.CONTROLLER_SOURCE, Integer.valueOf(loadedControllerSource.getCode()));
        if (this.mLoadControllerStartTime > 0) {
            iSNEventParamsAddPair.addPair(Events.TIMING_VALUE, Long.valueOf(System.currentTimeMillis() - this.mLoadControllerStartTime));
        }
        ISNEventsTracker.logEvent(SDK5Events.controllerHtmlSuccess, iSNEventParamsAddPair.getData());
    }

    private void createFallbackController() {
        try {
            File controllerToLoad = getControllerToLoad();
            if (controllerToLoad.exists()) {
                File fallbackController = getFallbackController();
                if (fallbackController.exists()) {
                    fallbackController.delete();
                }
                IronSourceStorageUtils.renameFile(controllerToLoad.getPath(), fallbackController.getPath());
            }
        } catch (Exception unused) {
        }
    }

    private boolean createControllerFromPreviousSession() throws Exception {
        return IronSourceStorageUtils.renameFile(getFileForNextSession().getPath(), getControllerToLoad().getPath());
    }

    private boolean createControllerFromFallback() {
        try {
            if (isFallbackControllerExists()) {
                return IronSourceStorageUtils.renameFile(getFallbackController().getPath(), getControllerToLoad().getPath());
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    JSONObject getControllerSourceData() throws JSONException {
        return new JSONObject() { // from class: com.ironsource.sdk.controller.ControllerHtmlFile.1
            {
                putOpt(Constants.ControllerConfigurationKeys.CONTROLLER_SOURCE_STRATEGY_KEY, Integer.valueOf(ControllerHtmlFile.this.mControllerSourceStrategyCode));
                putOpt(ControllerHtmlFile.CONTROLLER_SOURCE_CODE, Integer.valueOf(ControllerHtmlFile.this.mLoadedControllerSource.getCode()));
            }
        };
    }

    public enum LoadedControllerSource {
        NONE(0),
        PREPARED_CONTROLLER_LOADED(1),
        CONTROLLER_FROM_SERVER(2),
        MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(3),
        FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(4),
        FALLBACK_CONTROLLER_RECOVERY(5);

        private int mControllerSourceCode;

        LoadedControllerSource(int i) {
            this.mControllerSourceCode = i;
        }

        public int getCode() {
            return this.mControllerSourceCode;
        }
    }
}
