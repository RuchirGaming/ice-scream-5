package com.ironsource.mediationsdk.impressionData;

import android.content.Context;
import com.ironsource.environment.TokenConstants;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceAdvId;
import com.ironsource.mediationsdk.IronSourceObject;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.ApplicationConfigurations;
import com.ironsource.mediationsdk.model.Configurations;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.HttpFunctionsListener;
import com.ironsource.mediationsdk.utils.ContextProvider;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.OnMediationInitializationListener;
import com.tapjoy.TapjoyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ExternalImpressionDataHandler.kt */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016J*\u0010\f\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J\u0016\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/ironsource/mediationsdk/impressionData/ExternalImpressionDataHandler;", "Lcom/ironsource/mediationsdk/utils/OnMediationInitializationListener;", "()V", "externalArmEventsUrl", "", "isExternalArmEventsEnabled", "", "buildClientParamsForRequest", "Lorg/json/JSONObject;", "onInitFailed", "", IronSourceConstants.EVENTS_ERROR_REASON, "onInitSuccess", "adUnits", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "revived", TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, "Lcom/ironsource/mediationsdk/model/Configurations;", "onStillInProgressAfter15Secs", "setAdRevenueData", "dataSource", "impressionData", "mediationsdk_release"}, k = 1, mv = {1, 1, 16})
public final class ExternalImpressionDataHandler implements OnMediationInitializationListener {
    private boolean isExternalArmEventsEnabled = true;
    private String externalArmEventsUrl = ExternalImpressionDataHandlerKt.EXTERNAL_EVENTS_IMPRESSION_URL;

    @Override // com.ironsource.mediationsdk.utils.OnMediationInitializationListener
    public void onInitFailed(String reason) {
    }

    @Override // com.ironsource.mediationsdk.utils.OnMediationInitializationListener
    public void onStillInProgressAfter15Secs() {
    }

    public final void setAdRevenueData(String dataSource, JSONObject impressionData) {
        Intrinsics.checkParameterIsNotNull(dataSource, "dataSource");
        Intrinsics.checkParameterIsNotNull(impressionData, "impressionData");
        if (!this.isExternalArmEventsEnabled) {
            IronLog.INTERNAL.info("disabled from server");
            return;
        }
        try {
            JSONObject jSONObjectBuildClientParamsForRequest = buildClientParamsForRequest();
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("externalMediationSource", dataSource);
            jSONObject.putOpt("externalMediationData", impressionData);
            jSONObject.putOpt("clientParams", jSONObjectBuildClientParamsForRequest);
            IronLog.API.info("impressionData: " + jSONObject);
            HttpFunctions.sendPostRequest(this.externalArmEventsUrl, jSONObject.toString(), new HttpFunctionsListener() { // from class: com.ironsource.mediationsdk.impressionData.ExternalImpressionDataHandler.setAdRevenueData.1
                @Override // com.ironsource.mediationsdk.server.HttpFunctionsListener
                public void onResponse(boolean requestSucceeded) {
                    if (requestSucceeded) {
                        return;
                    }
                    IronLog.API.error("failed to send impression data");
                }
            });
        } catch (Exception e) {
            IronLog.API.error("exception " + e.getMessage() + " sending impression data");
            e.printStackTrace();
        }
    }

    @Override // com.ironsource.mediationsdk.utils.OnMediationInitializationListener
    public void onInitSuccess(List<IronSource.AD_UNIT> adUnits, boolean revived, Configurations configurations) {
        if (configurations != null) {
            ApplicationConfigurations applicationConfigurations = configurations.getApplicationConfigurations();
            Intrinsics.checkExpressionValueIsNotNull(applicationConfigurations, "applicationConfigurations");
            this.isExternalArmEventsEnabled = applicationConfigurations.getGeneralSettings().isExternalArmEventsEnabled();
            ApplicationConfigurations applicationConfigurations2 = configurations.getApplicationConfigurations();
            Intrinsics.checkExpressionValueIsNotNull(applicationConfigurations2, "applicationConfigurations");
            this.externalArmEventsUrl = applicationConfigurations2.getGeneralSettings().getExternalArmEventsUrl();
        }
    }

    private final JSONObject buildClientParamsForRequest() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TokenConstants.DEVICE_OS, TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
        ContextProvider contextProvider = ContextProvider.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(contextProvider, "ContextProvider.getInstance()");
        Context applicationContext = contextProvider.getApplicationContext();
        if (applicationContext != null) {
            jSONObject.put("deviceType", IronSourceUtils.getDeviceType(applicationContext));
            IronSourceAdvId ironSourceAdvId = IronSourceUtils.getIronSourceAdvId(applicationContext);
            if (ironSourceAdvId != null) {
                jSONObject.put(TokenConstants.MINIMIZED_ADVERTISING_ID, ironSourceAdvId.getAdvId());
                jSONObject.put(TokenConstants.ADVERTISING_ID_TYPE, ironSourceAdvId.getAdvIdType());
            }
        }
        IronSourceObject ironSourceObject = IronSourceObject.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(ironSourceObject, "IronSourceObject.getInstance()");
        String ironSourceAppKey = ironSourceObject.getIronSourceAppKey();
        if (ironSourceAppKey != null) {
            jSONObject.put("applicationKey", ironSourceAppKey);
        }
        return jSONObject;
    }
}
