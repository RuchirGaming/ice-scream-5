package com.google.android.gms.ads.mediation;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
@Deprecated
public interface MediationAdapter extends MediationExtrasReceiver {
    void onDestroy();

    void onPause();

    void onResume();
}
