package com.ironsource.mediationsdk.utils;

import com.fyber.inneractive.sdk.external.InneractiveMediationNameConsts;
import com.ironsource.mediationsdk.impressionData.ExternalImpressionDataHandlerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationGeneralSettings.kt */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/ironsource/mediationsdk/utils/ApplicationGeneralSettings;", "", "isExternalArmEventsEnabled", "", "externalArmEventsUrl", "", "(ZLjava/lang/String;)V", "getExternalArmEventsUrl", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", InneractiveMediationNameConsts.OTHER, "hashCode", "", "toString", "mediationsdk_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ApplicationGeneralSettings {
    private final String externalArmEventsUrl;
    private final boolean isExternalArmEventsEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationGeneralSettings() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ApplicationGeneralSettings copy$default(ApplicationGeneralSettings applicationGeneralSettings, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = applicationGeneralSettings.isExternalArmEventsEnabled;
        }
        if ((i & 2) != 0) {
            str = applicationGeneralSettings.externalArmEventsUrl;
        }
        return applicationGeneralSettings.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsExternalArmEventsEnabled() {
        return this.isExternalArmEventsEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExternalArmEventsUrl() {
        return this.externalArmEventsUrl;
    }

    public final ApplicationGeneralSettings copy(boolean isExternalArmEventsEnabled, String externalArmEventsUrl) {
        Intrinsics.checkParameterIsNotNull(externalArmEventsUrl, "externalArmEventsUrl");
        return new ApplicationGeneralSettings(isExternalArmEventsEnabled, externalArmEventsUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplicationGeneralSettings)) {
            return false;
        }
        ApplicationGeneralSettings applicationGeneralSettings = (ApplicationGeneralSettings) other;
        return this.isExternalArmEventsEnabled == applicationGeneralSettings.isExternalArmEventsEnabled && Intrinsics.areEqual(this.externalArmEventsUrl, applicationGeneralSettings.externalArmEventsUrl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.isExternalArmEventsEnabled;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.externalArmEventsUrl;
        return i + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ApplicationGeneralSettings(isExternalArmEventsEnabled=" + this.isExternalArmEventsEnabled + ", externalArmEventsUrl=" + this.externalArmEventsUrl + ")";
    }

    public ApplicationGeneralSettings(boolean z, String externalArmEventsUrl) {
        Intrinsics.checkParameterIsNotNull(externalArmEventsUrl, "externalArmEventsUrl");
        this.isExternalArmEventsEnabled = z;
        this.externalArmEventsUrl = externalArmEventsUrl;
    }

    public /* synthetic */ ApplicationGeneralSettings(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? ExternalImpressionDataHandlerKt.EXTERNAL_EVENTS_IMPRESSION_URL : str);
    }

    public final String getExternalArmEventsUrl() {
        return this.externalArmEventsUrl;
    }

    public final boolean isExternalArmEventsEnabled() {
        return this.isExternalArmEventsEnabled;
    }
}
