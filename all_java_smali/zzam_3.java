package com.android.billingclient.api;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzam {
    static BillingResult zza(Bundle bundle, String str, String str2) {
        BillingResult billingResult = zzak.zzl;
        if (bundle == null) {
            com.google.android.gms.internal.play_billing.zza.zzb(str, String.format("%s got null owned items list", str2));
            return billingResult;
        }
        int iZza = com.google.android.gms.internal.play_billing.zza.zza(bundle, str);
        BillingResult billingResultBuild = BillingResult.newBuilder().setResponseCode(iZza).setDebugMessage(com.google.android.gms.internal.play_billing.zza.zzb(bundle, str)).build();
        if (iZza != 0) {
            com.google.android.gms.internal.play_billing.zza.zzb(str, String.format("%s failed. Response code: %s", str2, Integer.valueOf(iZza)));
            return billingResultBuild;
        }
        if (!bundle.containsKey("INAPP_PURCHASE_ITEM_LIST") || !bundle.containsKey("INAPP_PURCHASE_DATA_LIST") || !bundle.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
            com.google.android.gms.internal.play_billing.zza.zzb(str, String.format("Bundle returned from %s doesn't contain required fields.", str2));
            return billingResult;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList3 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        if (stringArrayList == null) {
            com.google.android.gms.internal.play_billing.zza.zzb(str, String.format("Bundle returned from %s contains null SKUs list.", str2));
            return billingResult;
        }
        if (stringArrayList2 == null) {
            com.google.android.gms.internal.play_billing.zza.zzb(str, String.format("Bundle returned from %s contains null purchases list.", str2));
            return billingResult;
        }
        if (stringArrayList3 != null) {
            return zzak.zzn;
        }
        com.google.android.gms.internal.play_billing.zza.zzb(str, String.format("Bundle returned from %s contains null signatures list.", str2));
        return billingResult;
    }
}
