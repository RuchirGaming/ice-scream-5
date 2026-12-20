package com.google.android.gms.measurement.internal;

import com.tapjoy.TapjoyConstants;
import com.vungle.warren.model.ReportDBAdapter;
import com.yodo1.nohttp.db.BasicSQLHelper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgx {
    public static final String[] zza = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", ReportDBAdapter.ReportColumns.COLUMN_USER_ID, "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", TapjoyConstants.TJC_SESSION_ID};
    public static final String[] zzb = {"_ln", "_fot", "_fvt", "_ldl", BasicSQLHelper.ID, "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    public static String zza(String str) {
        return zzig.zza(str, zza, zzb);
    }
}
