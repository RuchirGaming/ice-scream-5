package com.ironsource.mediationsdk.model;

import com.fyber.inneractive.sdk.external.InneractiveMediationNameConsts;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationExternalSettings.kt */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J)\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/ironsource/mediationsdk/model/ApplicationExternalSettings;", "", "isCompressExternalToken", "", "mediationTypes", "", "", "(ZLjava/util/Map;)V", "()Z", "getMediationTypes", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", InneractiveMediationNameConsts.OTHER, "hashCode", "", "toString", "mediationsdk_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ApplicationExternalSettings {
    private final boolean isCompressExternalToken;
    private final Map<String, String> mediationTypes;

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationExternalSettings() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApplicationExternalSettings copy$default(ApplicationExternalSettings applicationExternalSettings, boolean z, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            z = applicationExternalSettings.isCompressExternalToken;
        }
        if ((i & 2) != 0) {
            map = applicationExternalSettings.mediationTypes;
        }
        return applicationExternalSettings.copy(z, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsCompressExternalToken() {
        return this.isCompressExternalToken;
    }

    public final Map<String, String> component2() {
        return this.mediationTypes;
    }

    public final ApplicationExternalSettings copy(boolean isCompressExternalToken, Map<String, String> mediationTypes) {
        Intrinsics.checkParameterIsNotNull(mediationTypes, "mediationTypes");
        return new ApplicationExternalSettings(isCompressExternalToken, mediationTypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplicationExternalSettings)) {
            return false;
        }
        ApplicationExternalSettings applicationExternalSettings = (ApplicationExternalSettings) other;
        return this.isCompressExternalToken == applicationExternalSettings.isCompressExternalToken && Intrinsics.areEqual(this.mediationTypes, applicationExternalSettings.mediationTypes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.isCompressExternalToken;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Map<String, String> map = this.mediationTypes;
        return i + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ApplicationExternalSettings(isCompressExternalToken=" + this.isCompressExternalToken + ", mediationTypes=" + this.mediationTypes + ")";
    }

    public ApplicationExternalSettings(boolean z, Map<String, String> mediationTypes) {
        Intrinsics.checkParameterIsNotNull(mediationTypes, "mediationTypes");
        this.isCompressExternalToken = z;
        this.mediationTypes = mediationTypes;
    }

    public /* synthetic */ ApplicationExternalSettings(boolean z, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? MapsKt.emptyMap() : map);
    }

    public final Map<String, String> getMediationTypes() {
        return this.mediationTypes;
    }

    public final boolean isCompressExternalToken() {
        return this.isCompressExternalToken;
    }
}
