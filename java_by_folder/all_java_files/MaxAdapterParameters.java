package com.applovin.mediation.adapter.parameters;

import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface MaxAdapterParameters {
    Bundle getServerParameters();

    Boolean hasUserConsent();

    Boolean isAgeRestrictedUser();

    Boolean isDoNotSell();

    boolean isTesting();
}
