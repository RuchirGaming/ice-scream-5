package com.fyber.inneractive.sdk.config.enums;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.my.target.ads.Reward;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public enum UnitDisplayType {
    INTERSTITIAL(IronSourceConstants.AD_UNIT_IS_MEDIATION_STATE, false),
    LANDSCAPE("landscape", true),
    MRECT("mrect", false),
    BANNER("banner", false),
    REWARDED("rewarded", false),
    SQUARE("square", true),
    VERTICAL("vertical", true),
    DEFAULT(Reward.DEFAULT, false);

    private static final Map<String, UnitDisplayType> CONSTANTS = new HashMap();
    private final boolean deprecated;
    private String stringValue;

    static {
        for (UnitDisplayType unitDisplayType : values()) {
            CONSTANTS.put(unitDisplayType.stringValue, unitDisplayType);
        }
    }

    UnitDisplayType(String str, boolean z) {
        this.stringValue = str;
        this.deprecated = z;
    }

    public final String value() {
        return this.stringValue;
    }

    public static UnitDisplayType fromValue(String str) {
        UnitDisplayType unitDisplayType = CONSTANTS.get(str);
        return unitDisplayType != null ? unitDisplayType : DEFAULT;
    }

    public final boolean isFullscreenUnit() {
        return this == INTERSTITIAL || this == REWARDED;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.stringValue;
    }

    public final boolean isDeprecated() {
        return this.deprecated;
    }
}
