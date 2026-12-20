package com.google.android.gms.internal.ads;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.query.AdInfo;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.search.SearchAdRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzazw {
    public static final zzazw zza = new zzazw();

    protected zzazw() {
    }

    public final zzazs zza(Context context, zzbdq zzbdqVar) {
        zzazk zzazkVar;
        String strZzl;
        Date dateZza = zzbdqVar.zza();
        long time = dateZza != null ? dateZza.getTime() : -1L;
        String strZzb = zzbdqVar.zzb();
        int iZzd = zzbdqVar.zzd();
        Set<String> setZze = zzbdqVar.zze();
        List listUnmodifiableList = !setZze.isEmpty() ? Collections.unmodifiableList(new ArrayList(setZze)) : null;
        boolean zZzm = zzbdqVar.zzm(context);
        Location locationZzf = zzbdqVar.zzf();
        Bundle bundleZzh = zzbdqVar.zzh(AdMobAdapter.class);
        AdInfo adInfoZzt = zzbdqVar.zzt();
        if (adInfoZzt != null) {
            QueryInfo queryInfo = adInfoZzt.getQueryInfo();
            zzazkVar = new zzazk(zzbdqVar.zzt().getAdString(), queryInfo != null ? queryInfo.zza().zzd() : "");
        } else {
            zzazkVar = null;
        }
        String strZzj = zzbdqVar.zzj();
        SearchAdRequest searchAdRequestZzl = zzbdqVar.zzl();
        zzbeu zzbeuVar = searchAdRequestZzl != null ? new zzbeu(searchAdRequestZzl) : null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            zzbay.zza();
            strZzl = zzccg.zzl(Thread.currentThread().getStackTrace(), packageName);
        } else {
            strZzl = null;
        }
        boolean zZzs = zzbdqVar.zzs();
        RequestConfiguration requestConfigurationZzm = zzbdy.zza().zzm();
        return new zzazs(8, time, bundleZzh, iZzd, listUnmodifiableList, zZzm, Math.max(zzbdqVar.zzp(), requestConfigurationZzm.getTagForChildDirectedTreatment()), false, strZzj, zzbeuVar, locationZzf, strZzb, zzbdqVar.zzo(), zzbdqVar.zzq(), Collections.unmodifiableList(new ArrayList(zzbdqVar.zzr())), zzbdqVar.zzk(), strZzl, zZzs, zzazkVar, Math.max(-1, requestConfigurationZzm.getTagForUnderAgeOfConsent()), (String) Collections.max(Arrays.asList(null, requestConfigurationZzm.getMaxAdContentRating()), zzazv.zza), zzbdqVar.zzc(), zzbdqVar.zzv(), zzbdqVar.zzu());
    }
}
