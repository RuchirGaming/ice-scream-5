package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class OfferwallConfigurations {
    private static final String ADAPTER_NAME = "adapterName";
    private static final int DEFAULT_OW_PLACEMENT_ID = 0;
    private OfferwallPlacement mDefaultOWPlacement;
    private ApplicationEvents mEvents;
    private ArrayList<OfferwallPlacement> mOWPlacements = new ArrayList<>();
    private JSONObject mOWSection;

    public OfferwallConfigurations(ApplicationEvents applicationEvents) {
        this.mEvents = applicationEvents;
    }

    public void addOfferwallPlacement(OfferwallPlacement offerwallPlacement) {
        if (offerwallPlacement != null) {
            this.mOWPlacements.add(offerwallPlacement);
            if (this.mDefaultOWPlacement == null) {
                this.mDefaultOWPlacement = offerwallPlacement;
            } else if (offerwallPlacement.getPlacementId() == 0) {
                this.mDefaultOWPlacement = offerwallPlacement;
            }
        }
    }

    public OfferwallPlacement getOfferwallPlacement(String str) {
        for (OfferwallPlacement offerwallPlacement : this.mOWPlacements) {
            if (offerwallPlacement.getPlacementName().equals(str)) {
                return offerwallPlacement;
            }
        }
        return null;
    }

    public OfferwallPlacement getDefaultOfferwallPlacement() {
        for (OfferwallPlacement offerwallPlacement : this.mOWPlacements) {
            if (offerwallPlacement.isDefault()) {
                return offerwallPlacement;
            }
        }
        return this.mDefaultOWPlacement;
    }

    public ApplicationEvents getOfferWallEventsConfigurations() {
        return this.mEvents;
    }

    public String getOfferWallAdapterName() {
        JSONObject jSONObject = this.mOWSection;
        return (jSONObject == null || TextUtils.isEmpty(jSONObject.optString(ADAPTER_NAME))) ? IronSourceConstants.SUPERSONIC_CONFIG_NAME : this.mOWSection.optString(ADAPTER_NAME);
    }

    public void setOfferWallSection(JSONObject jSONObject) {
        this.mOWSection = jSONObject;
    }
}
