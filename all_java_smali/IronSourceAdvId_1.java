package com.ironsource.mediationsdk;

import com.fyber.inneractive.sdk.external.InneractiveMediationNameConsts;
import com.ironsource.environment.TokenConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IronSourceAdvId.kt */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ironsource/mediationsdk/IronSourceAdvId;", "", TokenConstants.MINIMIZED_ADVERTISING_ID, "", TokenConstants.ADVERTISING_ID_TYPE, "(Ljava/lang/String;Ljava/lang/String;)V", "getAdvId", "()Ljava/lang/String;", "getAdvIdType", "component1", "component2", "copy", "equals", "", InneractiveMediationNameConsts.OTHER, "hashCode", "", "toString", "mediationsdk_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class IronSourceAdvId {
    private final String advId;
    private final String advIdType;

    public static /* synthetic */ IronSourceAdvId copy$default(IronSourceAdvId ironSourceAdvId, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ironSourceAdvId.advId;
        }
        if ((i & 2) != 0) {
            str2 = ironSourceAdvId.advIdType;
        }
        return ironSourceAdvId.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdvId() {
        return this.advId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdvIdType() {
        return this.advIdType;
    }

    public final IronSourceAdvId copy(String advId, String advIdType) {
        Intrinsics.checkParameterIsNotNull(advId, "advId");
        Intrinsics.checkParameterIsNotNull(advIdType, "advIdType");
        return new IronSourceAdvId(advId, advIdType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IronSourceAdvId)) {
            return false;
        }
        IronSourceAdvId ironSourceAdvId = (IronSourceAdvId) other;
        return Intrinsics.areEqual(this.advId, ironSourceAdvId.advId) && Intrinsics.areEqual(this.advIdType, ironSourceAdvId.advIdType);
    }

    public int hashCode() {
        String str = this.advId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.advIdType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "IronSourceAdvId(advId=" + this.advId + ", advIdType=" + this.advIdType + ")";
    }

    public IronSourceAdvId(String advId, String advIdType) {
        Intrinsics.checkParameterIsNotNull(advId, "advId");
        Intrinsics.checkParameterIsNotNull(advIdType, "advIdType");
        this.advId = advId;
        this.advIdType = advIdType;
    }

    public final String getAdvId() {
        return this.advId;
    }

    public final String getAdvIdType() {
        return this.advIdType;
    }
}
