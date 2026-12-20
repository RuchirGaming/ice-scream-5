package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.android.billingclient.BuildConfig;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class BillingClientImpl extends BillingClient {
    private int zza;
    private final String zzb;
    private final Handler zzc;
    private zzd zzd;
    private Context zze;
    private Context zzf;
    private com.google.android.gms.internal.play_billing.zzc zzg;
    private zza zzh;
    private boolean zzi;
    private boolean zzj;
    private int zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private ExecutorService zzt;
    private String zzu;

    BillingClientImpl(String str, boolean z, Context context, PurchasesUpdatedListener purchasesUpdatedListener) {
        this(context, z, purchasesUpdatedListener, zzb(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
    static class zzb {
        private final List<PurchaseHistoryRecord> zza;
        private final BillingResult zzb;

        zzb(BillingResult billingResult, List<PurchaseHistoryRecord> list) {
            this.zza = list;
            this.zzb = billingResult;
        }

        final BillingResult zza() {
            return this.zzb;
        }

        final List<PurchaseHistoryRecord> zzb() {
            return this.zza;
        }
    }

    private BillingClientImpl(Activity activity, boolean z, String str) {
        this(activity.getApplicationContext(), z, new zzah(), str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
    final class zza implements ServiceConnection {
        private final Object zzb;
        private boolean zzc;
        private BillingClientStateListener zzd;

        private zza(BillingClientStateListener billingClientStateListener) {
            this.zzb = new Object();
            this.zzc = false;
            this.zzd = billingClientStateListener;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Billing service disconnected.");
            BillingClientImpl.this.zzg = null;
            BillingClientImpl.this.zza = 0;
            synchronized (this.zzb) {
                if (this.zzd != null) {
                    this.zzd.onBillingServiceDisconnected();
                }
            }
        }

        final void zza() {
            synchronized (this.zzb) {
                this.zzd = null;
                this.zzc = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(BillingResult billingResult) {
            BillingClientImpl.this.zza(new zzae(this, billingResult));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.google.android.gms.internal.play_billing.zza.zza("BillingClient", "Billing service connected.");
            BillingClientImpl.this.zzg = com.google.android.gms.internal.play_billing.zzb.zza(iBinder);
            if (BillingClientImpl.zza(BillingClientImpl.this, new zzag(this), 30000L, new zzaf(this)) == null) {
                zza(BillingClientImpl.this.zzd());
            }
        }

        /* synthetic */ zza(BillingClientImpl billingClientImpl, BillingClientStateListener billingClientStateListener, zzh zzhVar) {
            this(billingClientStateListener);
        }
    }

    private BillingClientImpl(Context context, boolean z, PurchasesUpdatedListener purchasesUpdatedListener, String str, String str2) {
        this.zza = 0;
        this.zzc = new Handler(Looper.getMainLooper());
        this.zzk = 0;
        this.zzu = null;
        this.zzb = str;
        initialize(context, purchasesUpdatedListener, z);
    }

    private BillingClientImpl(String str) {
        this.zza = 0;
        this.zzc = new Handler(Looper.getMainLooper());
        this.zzk = 0;
        this.zzb = str;
    }

    private static String zzb() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return BuildConfig.VERSION_NAME;
        }
    }

    private void initialize(Context context, PurchasesUpdatedListener purchasesUpdatedListener, boolean z) {
        Context applicationContext = context.getApplicationContext();
        this.zzf = applicationContext;
        this.zzd = new zzd(applicationContext, purchasesUpdatedListener);
        this.zze = context;
        this.zzs = z;
    }

    @Override // com.android.billingclient.api.BillingClient
    public BillingResult isFeatureSupported(String str) {
        if (!isReady()) {
            return zzak.zzo;
        }
        switch (str) {
            case "subscriptions":
                return this.zzi ? zzak.zzn : zzak.zzi;
            case "subscriptionsUpdate":
                if (this.zzj) {
                    return zzak.zzn;
                }
                return zzak.zzi;
            case "inAppItemsOnVr":
                return zzc(BillingClient.SkuType.INAPP);
            case "subscriptionsOnVr":
                return zzc(BillingClient.SkuType.SUBS);
            case "priceChangeConfirmation":
                return this.zzm ? zzak.zzn : zzak.zzi;
            case "bbb":
                return this.zzp ? zzak.zzn : zzak.zzi;
            case "aaa":
                return this.zzq ? zzak.zzn : zzak.zzi;
            case "ccc":
            case "ddd":
                return this.zzr ? zzak.zzn : zzak.zzi;
            default:
                String strValueOf = String.valueOf(str);
                com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", strValueOf.length() != 0 ? "Unsupported feature: ".concat(strValueOf) : new String("Unsupported feature: "));
                return zzak.zzt;
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public boolean isReady() {
        return (this.zza != 2 || this.zzg == null || this.zzh == null) ? false : true;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void startConnection(BillingClientStateListener billingClientStateListener) {
        if (isReady()) {
            com.google.android.gms.internal.play_billing.zza.zza("BillingClient", "Service connection is valid. No need to re-initialize.");
            billingClientStateListener.onBillingSetupFinished(zzak.zzn);
            return;
        }
        int i = this.zza;
        if (i == 1) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Client is already in the process of connecting to billing service.");
            billingClientStateListener.onBillingSetupFinished(zzak.zzd);
            return;
        }
        if (i == 3) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
            billingClientStateListener.onBillingSetupFinished(zzak.zzo);
            return;
        }
        this.zza = 1;
        this.zzd.zza();
        com.google.android.gms.internal.play_billing.zza.zza("BillingClient", "Starting in-app billing setup.");
        this.zzh = new zza(this, billingClientStateListener, null);
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        intent.setPackage("com.android.vending");
        List<ResolveInfo> listQueryIntentServices = this.zzf.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
            ResolveInfo resolveInfo = listQueryIntentServices.get(0);
            if (resolveInfo.serviceInfo != null) {
                String str = resolveInfo.serviceInfo.packageName;
                String str2 = resolveInfo.serviceInfo.name;
                if ("com.android.vending".equals(str) && str2 != null) {
                    ComponentName componentName = new ComponentName(str, str2);
                    Intent intent2 = new Intent(intent);
                    intent2.setComponent(componentName);
                    intent2.putExtra("playBillingLibraryVersion", this.zzb);
                    if (this.zzf.bindService(intent2, this.zzh, 1)) {
                        com.google.android.gms.internal.play_billing.zza.zza("BillingClient", "Service was bonded successfully.");
                        return;
                    }
                    com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Connection to Billing service is blocked.");
                } else {
                    com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "The device doesn't have valid Play Store.");
                }
            }
        }
        this.zza = 0;
        com.google.android.gms.internal.play_billing.zza.zza("BillingClient", "Billing service unavailable on device.");
        billingClientStateListener.onBillingSetupFinished(zzak.zzc);
    }

    private void startConnection(long j) {
        startConnection(new zzah(j));
    }

    @Override // com.android.billingclient.api.BillingClient
    public void endConnection() {
        try {
            this.zzd.zzc();
            if (this.zzh != null) {
                this.zzh.zza();
            }
            if (this.zzh != null && this.zzg != null) {
                com.google.android.gms.internal.play_billing.zza.zza("BillingClient", "Unbinding from service.");
                this.zzf.unbindService(this.zzh);
                this.zzh = null;
            }
            this.zzg = null;
            if (this.zzt != null) {
                this.zzt.shutdownNow();
                this.zzt = null;
            }
        } catch (Exception e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 48);
            sb.append("There was an exception while ending connection: ");
            sb.append(strValueOf);
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb.toString());
        } finally {
            this.zza = 3;
        }
    }

    private void launchPriceChangeConfirmationFlow(Activity activity, PriceChangeFlowParams priceChangeFlowParams, long j) {
        launchPriceChangeConfirmationFlow(activity, priceChangeFlowParams, new zzah(j));
    }

    @Override // com.android.billingclient.api.BillingClient
    public void launchPriceChangeConfirmationFlow(Activity activity, PriceChangeFlowParams priceChangeFlowParams, PriceChangeConfirmationListener priceChangeConfirmationListener) {
        if (!isReady()) {
            priceChangeConfirmationListener.onPriceChangeConfirmationResult(zzak.zzo);
            return;
        }
        if (priceChangeFlowParams == null || priceChangeFlowParams.getSkuDetails() == null) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Please fix the input params. priceChangeFlowParams must contain valid sku.");
            priceChangeConfirmationListener.onPriceChangeConfirmationResult(zzak.zzm);
            return;
        }
        String sku = priceChangeFlowParams.getSkuDetails().getSku();
        if (sku == null) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Please fix the input params. priceChangeFlowParams must contain valid sku.");
            priceChangeConfirmationListener.onPriceChangeConfirmationResult(zzak.zzm);
            return;
        }
        if (!this.zzm) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Current client doesn't support price change confirmation flow.");
            priceChangeConfirmationListener.onPriceChangeConfirmationResult(zzak.zzi);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("playBillingLibraryVersion", this.zzb);
        bundle.putBoolean("subs_price_change", true);
        try {
            Bundle bundle2 = (Bundle) zza(new zzh(this, sku, bundle), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, (Runnable) null).get(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS);
            int iZza = com.google.android.gms.internal.play_billing.zza.zza(bundle2, "BillingClient");
            BillingResult billingResultBuild = BillingResult.newBuilder().setResponseCode(iZza).setDebugMessage(com.google.android.gms.internal.play_billing.zza.zzb(bundle2, "BillingClient")).build();
            if (iZza != 0) {
                StringBuilder sb = new StringBuilder(68);
                sb.append("Unable to launch price change flow, error response code: ");
                sb.append(iZza);
                com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb.toString());
                priceChangeConfirmationListener.onPriceChangeConfirmationResult(billingResultBuild);
                return;
            }
            zzs zzsVar = new zzs(this, this.zzc, priceChangeConfirmationListener);
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
            intent.putExtra("SUBS_MANAGEMENT_INTENT", (PendingIntent) bundle2.getParcelable("SUBS_MANAGEMENT_INTENT"));
            intent.putExtra("result_receiver", zzsVar);
            activity.startActivity(intent);
        } catch (CancellationException | TimeoutException unused) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(sku).length() + 70);
            sb2.append("Time out while launching Price Change Flow for sku: ");
            sb2.append(sku);
            sb2.append("; try to reconnect");
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb2.toString());
            priceChangeConfirmationListener.onPriceChangeConfirmationResult(zzak.zzp);
        } catch (Exception unused2) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(sku).length() + 78);
            sb3.append("Exception caught while launching Price Change Flow for sku: ");
            sb3.append(sku);
            sb3.append("; try to reconnect");
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb3.toString());
            priceChangeConfirmationListener.onPriceChangeConfirmationResult(zzak.zzo);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public BillingResult launchBillingFlow(Activity activity, BillingFlowParams billingFlowParams) {
        String str;
        long j;
        Future futureZza;
        int i;
        if (!isReady()) {
            return zza(zzak.zzo);
        }
        ArrayList<SkuDetails> arrayListZza = billingFlowParams.zza();
        SkuDetails skuDetails = arrayListZza.get(0);
        String type = skuDetails.getType();
        if (type.equals(BillingClient.SkuType.SUBS) && !this.zzi) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Current client doesn't support subscriptions.");
            return zza(zzak.zzq);
        }
        boolean z = billingFlowParams.getOldSku() != null;
        if (z && !this.zzj) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Current client doesn't support subscriptions update.");
            return zza(zzak.zzr);
        }
        if (billingFlowParams.zzc() && !this.zzl) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Current client doesn't support extra params for buy intent.");
            return zza(zzak.zzh);
        }
        if (arrayListZza.size() > 1 && !this.zzr) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Current client doesn't support multi-item purchases.");
            return zza(zzak.zzs);
        }
        String str2 = "";
        for (int i2 = 0; i2 < arrayListZza.size(); i2++) {
            String strValueOf = String.valueOf(str2);
            String strValueOf2 = String.valueOf(arrayListZza.get(i2));
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + String.valueOf(strValueOf2).length());
            sb.append(strValueOf);
            sb.append(strValueOf2);
            String string = sb.toString();
            if (i2 < arrayListZza.size() - 1) {
                string = String.valueOf(string).concat(", ");
            }
            str2 = string;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 41 + String.valueOf(type).length());
        sb2.append("Constructing buy intent for ");
        sb2.append(str2);
        sb2.append(", item type: ");
        sb2.append(type);
        com.google.android.gms.internal.play_billing.zza.zza("BillingClient", sb2.toString());
        if (this.zzl) {
            Bundle bundleZza = com.google.android.gms.internal.play_billing.zza.zza(billingFlowParams, this.zzn, this.zzs, this.zzb);
            if (!skuDetails.zzb().isEmpty()) {
                bundleZza.putString("skuDetailsToken", skuDetails.zzb());
            }
            ArrayList<String> arrayList = new ArrayList<>();
            ArrayList<String> arrayList2 = new ArrayList<>();
            ArrayList<SkuDetails> arrayList3 = arrayListZza;
            int size = arrayList3.size();
            str = "; try to reconnect";
            int i3 = 0;
            boolean z2 = false;
            while (i3 < size) {
                SkuDetails skuDetails2 = arrayList3.get(i3);
                int i4 = i3 + 1;
                SkuDetails skuDetails3 = skuDetails2;
                if (!skuDetails3.zzb().isEmpty()) {
                    arrayList.add(skuDetails3.zzb());
                }
                String strZza = zza(skuDetails3.getOriginalJson());
                arrayList2.add(strZza);
                z2 |= !TextUtils.isEmpty(strZza);
                i3 = i4;
            }
            if (!arrayList.isEmpty()) {
                bundleZza.putStringArrayList("skuDetailsTokens", arrayList);
            }
            if (z2) {
                if (!this.zzr) {
                    return zza(zzak.zzi);
                }
                bundleZza.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList2);
            }
            if (!TextUtils.isEmpty(skuDetails.zza())) {
                bundleZza.putString("skuPackageName", skuDetails.zza());
            }
            if (!TextUtils.isEmpty(this.zzu)) {
                bundleZza.putString("accountName", this.zzu);
            }
            if (arrayListZza.size() > 1) {
                ArrayList<String> arrayList4 = new ArrayList<>(arrayListZza.size() - 1);
                for (int i5 = 1; i5 < arrayListZza.size(); i5++) {
                    arrayList4.add(arrayListZza.get(i5).getSku());
                }
                bundleZza.putStringArrayList("additionalSkus", arrayList4);
            }
            if (!TextUtils.isEmpty(activity.getIntent().getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = activity.getIntent().getStringExtra("PROXY_PACKAGE");
                bundleZza.putString("proxyPackage", stringExtra);
                try {
                    bundleZza.putString("proxyPackageVersion", this.zze.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundleZza.putString("proxyPackageVersion", "package not found");
                }
            }
            if (this.zzn) {
                i = 9;
            } else {
                i = billingFlowParams.getVrPurchaseFlow() ? 7 : 6;
            }
            zzz zzzVar = new zzz(this, i, skuDetails, type, billingFlowParams, bundleZza);
            j = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
            futureZza = zza(zzzVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, (Runnable) null);
        } else {
            str = "; try to reconnect";
            j = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
            if (z) {
                futureZza = zza(new zzy(this, billingFlowParams, skuDetails), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, (Runnable) null);
            } else {
                futureZza = zza(new zzab(this, skuDetails, type), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, (Runnable) null);
            }
        }
        try {
            Bundle bundle = (Bundle) futureZza.get(j, TimeUnit.MILLISECONDS);
            int iZza = com.google.android.gms.internal.play_billing.zza.zza(bundle, "BillingClient");
            String strZzb = com.google.android.gms.internal.play_billing.zza.zzb(bundle, "BillingClient");
            if (iZza != 0) {
                StringBuilder sb3 = new StringBuilder(52);
                sb3.append("Unable to buy item, Error response code: ");
                sb3.append(iZza);
                com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb3.toString());
                return zza(BillingResult.newBuilder().setResponseCode(iZza).setDebugMessage(strZzb).build());
            }
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
            intent.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
            activity.startActivity(intent);
            return zzak.zzn;
        } catch (CancellationException | TimeoutException unused2) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(str2).length() + 68);
            sb4.append("Time out while launching billing flow: ; for sku: ");
            sb4.append(str2);
            sb4.append(str);
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb4.toString());
            return zza(zzak.zzp);
        } catch (Exception unused3) {
            StringBuilder sb5 = new StringBuilder(String.valueOf(str2).length() + 69);
            sb5.append("Exception while launching billing flow: ; for sku: ");
            sb5.append(str2);
            sb5.append(str);
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb5.toString());
            return zza(zzak.zzo);
        }
    }

    private static String zza(String str) {
        try {
            return new JSONObject(str).optString("offer_id_token");
        } catch (JSONException unused) {
            return "";
        }
    }

    private final BillingResult zza(BillingResult billingResult) {
        this.zzd.zzb().onPurchasesUpdated(billingResult, null);
        return billingResult;
    }

    private int launchBillingFlowCpp(Activity activity, BillingFlowParams billingFlowParams) {
        return launchBillingFlow(activity, billingFlowParams).getResponseCode();
    }

    @Override // com.android.billingclient.api.BillingClient
    public Purchase.PurchasesResult queryPurchases(String str) {
        if (!isReady()) {
            return new Purchase.PurchasesResult(zzak.zzo, null);
        }
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Please provide a valid SKU type.");
            return new Purchase.PurchasesResult(zzak.zzg, null);
        }
        try {
            return (Purchase.PurchasesResult) zza(new zzaa(this, str), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, (Runnable) null).get(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS);
        } catch (CancellationException | TimeoutException unused) {
            return new Purchase.PurchasesResult(zzak.zzp, null);
        } catch (Exception unused2) {
            return new Purchase.PurchasesResult(zzak.zzl, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void querySkuDetailsAsync(SkuDetailsParams skuDetailsParams, SkuDetailsResponseListener skuDetailsResponseListener) {
        if (!isReady()) {
            skuDetailsResponseListener.onSkuDetailsResponse(zzak.zzo, null);
            return;
        }
        String skuType = skuDetailsParams.getSkuType();
        List<String> skusList = skuDetailsParams.getSkusList();
        if (TextUtils.isEmpty(skuType)) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Please fix the input params. SKU type can't be empty.");
            skuDetailsResponseListener.onSkuDetailsResponse(zzak.zzg, null);
            return;
        }
        boolean z = this.zzq;
        boolean z2 = this.zzr;
        if (skusList == null) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Please fix the input params. The list of SKUs can't be empty - set SKU list or SkuWithOffer list.");
            skuDetailsResponseListener.onSkuDetailsResponse(zzak.zzf, null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = skusList.iterator();
        while (it.hasNext()) {
            arrayList.add(new zzap.zza().zza(it.next()).zza());
        }
        if (zza(new zzad(this, skuType, arrayList, null, skuDetailsResponseListener), 30000L, new zzg(this, skuDetailsResponseListener)) == null) {
            skuDetailsResponseListener.onSkuDetailsResponse(zzd(), null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void consumeAsync(ConsumeParams consumeParams, ConsumeResponseListener consumeResponseListener) {
        if (!isReady()) {
            consumeResponseListener.onConsumeResponse(zzak.zzo, consumeParams.getPurchaseToken());
        } else if (zza(new zzj(this, consumeParams, consumeResponseListener), 30000L, new zzi(this, consumeResponseListener, consumeParams)) == null) {
            consumeResponseListener.onConsumeResponse(zzd(), consumeParams.getPurchaseToken());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void queryPurchaseHistoryAsync(String str, PurchaseHistoryResponseListener purchaseHistoryResponseListener) {
        if (!isReady()) {
            purchaseHistoryResponseListener.onPurchaseHistoryResponse(zzak.zzo, null);
        } else if (zza(new zzl(this, str, purchaseHistoryResponseListener), 30000L, new zzn(this, purchaseHistoryResponseListener)) == null) {
            purchaseHistoryResponseListener.onPurchaseHistoryResponse(zzd(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzb zzb(String str) {
        String strValueOf = String.valueOf(str);
        com.google.android.gms.internal.play_billing.zza.zza("BillingClient", strValueOf.length() != 0 ? "Querying purchase history, item type: ".concat(strValueOf) : new String("Querying purchase history, item type: "));
        ArrayList arrayList = new ArrayList();
        Bundle bundleZza = com.google.android.gms.internal.play_billing.zza.zza(this.zzn, this.zzs, this.zzb);
        String string = null;
        while (this.zzl) {
            try {
                Bundle bundleZza2 = this.zzg.zza(6, this.zzf.getPackageName(), str, string, bundleZza);
                BillingResult billingResultZza = zzam.zza(bundleZza2, "BillingClient", "getPurchaseHistory()");
                if (billingResultZza != zzak.zzn) {
                    return new zzb(billingResultZza, null);
                }
                ArrayList<String> stringArrayList = bundleZza2.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = bundleZza2.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = bundleZza2.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                for (int i = 0; i < stringArrayList2.size(); i++) {
                    String str2 = stringArrayList2.get(i);
                    String str3 = stringArrayList3.get(i);
                    String strValueOf2 = String.valueOf(stringArrayList.get(i));
                    com.google.android.gms.internal.play_billing.zza.zza("BillingClient", strValueOf2.length() != 0 ? "Purchase record found for sku : ".concat(strValueOf2) : new String("Purchase record found for sku : "));
                    try {
                        PurchaseHistoryRecord purchaseHistoryRecord = new PurchaseHistoryRecord(str2, str3);
                        if (TextUtils.isEmpty(purchaseHistoryRecord.getPurchaseToken())) {
                            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "BUG: empty/null token!");
                        }
                        arrayList.add(purchaseHistoryRecord);
                    } catch (JSONException e) {
                        String strValueOf3 = String.valueOf(e);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf3).length() + 48);
                        sb.append("Got an exception trying to decode the purchase: ");
                        sb.append(strValueOf3);
                        com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb.toString());
                        return new zzb(zzak.zzl, null);
                    }
                }
                string = bundleZza2.getString("INAPP_CONTINUATION_TOKEN");
                String strValueOf4 = String.valueOf(string);
                com.google.android.gms.internal.play_billing.zza.zza("BillingClient", strValueOf4.length() != 0 ? "Continuation token: ".concat(strValueOf4) : new String("Continuation token: "));
                if (TextUtils.isEmpty(string)) {
                    return new zzb(zzak.zzn, arrayList);
                }
            } catch (RemoteException e2) {
                String strValueOf5 = String.valueOf(e2);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf5).length() + 64);
                sb2.append("Got exception trying to get purchase history: ");
                sb2.append(strValueOf5);
                sb2.append("; try to reconnect");
                com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb2.toString());
                return new zzb(zzak.zzo, null);
            }
        }
        com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "getPurchaseHistory is not supported on current device");
        return new zzb(zzak.zzj, null);
    }

    @Override // com.android.billingclient.api.BillingClient
    public void acknowledgePurchase(AcknowledgePurchaseParams acknowledgePurchaseParams, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        if (!isReady()) {
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(zzak.zzo);
            return;
        }
        if (TextUtils.isEmpty(acknowledgePurchaseParams.getPurchaseToken())) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Please provide a valid purchase token.");
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(zzak.zzk);
        } else if (!this.zzn) {
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(zzak.zzb);
        } else if (zza(new zzm(this, acknowledgePurchaseParams, acknowledgePurchaseResponseListener), 30000L, new zzr(this, acknowledgePurchaseResponseListener)) == null) {
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(zzd());
        }
    }

    private final <T> Future<T> zza(Callable<T> callable, long j, Runnable runnable) {
        double d = j;
        Double.isNaN(d);
        long j2 = (long) (d * 0.95d);
        if (this.zzt == null) {
            this.zzt = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.zza.zza, new zzq(this));
        }
        try {
            Future<T> futureSubmit = this.zzt.submit(callable);
            this.zzc.postDelayed(new zzt(this, futureSubmit, runnable), j2);
            return futureSubmit;
        } catch (Exception e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 28);
            sb.append("Async task throws exception ");
            sb.append(strValueOf);
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb.toString());
            return null;
        }
    }

    private final BillingResult zzc(String str) {
        try {
            if (((Integer) zza(new zzv(this, str), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, (Runnable) null).get(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS)).intValue() == 0) {
                return zzak.zzn;
            }
            return zzak.zzi;
        } catch (Exception unused) {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Exception while checking if billing is supported; try to reconnect");
            return zzak.zzo;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle zzc() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(BillingFlowParams.EXTRA_PARAM_KEY_VR, true);
        return bundle;
    }

    final SkuDetails.zza zza(String str, List<zzap> list, String str2) {
        Bundle bundleZza;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 20;
            ArrayList arrayList2 = new ArrayList(list.subList(i, i2 > size ? size : i2));
            ArrayList<String> arrayList3 = new ArrayList<>();
            ArrayList arrayList4 = arrayList2;
            int size2 = arrayList4.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList4.get(i3);
                i3++;
                arrayList3.add(((zzap) obj).zza());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList3);
            bundle.putString("playBillingLibraryVersion", this.zzb);
            try {
                if (this.zzo) {
                    bundleZza = this.zzg.zza(10, this.zzf.getPackageName(), str, bundle, com.google.android.gms.internal.play_billing.zza.zza(this.zzk, this.zzs, this.zzb, str2, arrayList2));
                } else {
                    bundleZza = this.zzg.zza(3, this.zzf.getPackageName(), str, bundle);
                }
                if (bundleZza == null) {
                    com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "querySkuDetailsAsync got null sku details list");
                    return new SkuDetails.zza(4, "Item is unavailable for purchase.", null);
                }
                if (!bundleZza.containsKey("DETAILS_LIST")) {
                    int iZza = com.google.android.gms.internal.play_billing.zza.zza(bundleZza, "BillingClient");
                    String strZzb = com.google.android.gms.internal.play_billing.zza.zzb(bundleZza, "BillingClient");
                    if (iZza != 0) {
                        StringBuilder sb = new StringBuilder(50);
                        sb.append("getSkuDetails() failed. Response code: ");
                        sb.append(iZza);
                        com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb.toString());
                        return new SkuDetails.zza(iZza, strZzb, arrayList);
                    }
                    com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "getSkuDetails() returned a bundle with neither an error nor a detail list.");
                    return new SkuDetails.zza(6, strZzb, arrayList);
                }
                ArrayList<String> stringArrayList = bundleZza.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "querySkuDetailsAsync got null response list");
                    return new SkuDetails.zza(4, "Item is unavailable for purchase.", null);
                }
                for (int i4 = 0; i4 < stringArrayList.size(); i4++) {
                    try {
                        SkuDetails skuDetails = new SkuDetails(stringArrayList.get(i4));
                        String strValueOf = String.valueOf(skuDetails);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 17);
                        sb2.append("Got sku details: ");
                        sb2.append(strValueOf);
                        com.google.android.gms.internal.play_billing.zza.zza("BillingClient", sb2.toString());
                        arrayList.add(skuDetails);
                    } catch (JSONException unused) {
                        com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Got a JSON exception trying to decode SkuDetails.");
                        return new SkuDetails.zza(6, "Error trying to decode SkuDetails.", null);
                    }
                }
                i = i2;
            } catch (Exception e) {
                String strValueOf2 = String.valueOf(e);
                StringBuilder sb3 = new StringBuilder("querySkuDetailsAsync got a remote exception (try to reconnect).".length() + String.valueOf(strValueOf2).length());
                sb3.append("querySkuDetailsAsync got a remote exception (try to reconnect).");
                sb3.append(strValueOf2);
                com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb3.toString());
                return new SkuDetails.zza(-1, "Service connection is disconnected.", null);
            }
        }
        return new SkuDetails.zza(0, "", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Purchase.PurchasesResult zzd(String str) {
        Bundle bundleZza;
        String strValueOf = String.valueOf(str);
        com.google.android.gms.internal.play_billing.zza.zza("BillingClient", strValueOf.length() != 0 ? "Querying owned items, item type: ".concat(strValueOf) : new String("Querying owned items, item type: "));
        ArrayList arrayList = new ArrayList();
        Bundle bundleZza2 = com.google.android.gms.internal.play_billing.zza.zza(this.zzn, this.zzs, this.zzb);
        String string = null;
        do {
            try {
                if (this.zzn) {
                    bundleZza = this.zzg.zzc(9, this.zzf.getPackageName(), str, string, bundleZza2);
                } else {
                    bundleZza = this.zzg.zza(3, this.zzf.getPackageName(), str, string);
                }
                BillingResult billingResultZza = zzam.zza(bundleZza, "BillingClient", "getPurchase()");
                if (billingResultZza != zzak.zzn) {
                    return new Purchase.PurchasesResult(billingResultZza, null);
                }
                ArrayList<String> stringArrayList = bundleZza.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = bundleZza.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = bundleZza.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                for (int i = 0; i < stringArrayList2.size(); i++) {
                    String str2 = stringArrayList2.get(i);
                    String str3 = stringArrayList3.get(i);
                    String strValueOf2 = String.valueOf(stringArrayList.get(i));
                    com.google.android.gms.internal.play_billing.zza.zza("BillingClient", strValueOf2.length() != 0 ? "Sku is owned: ".concat(strValueOf2) : new String("Sku is owned: "));
                    try {
                        Purchase purchase = new Purchase(str2, str3);
                        if (TextUtils.isEmpty(purchase.getPurchaseToken())) {
                            com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "BUG: empty/null token!");
                        }
                        arrayList.add(purchase);
                    } catch (JSONException e) {
                        String strValueOf3 = String.valueOf(e);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf3).length() + 48);
                        sb.append("Got an exception trying to decode the purchase: ");
                        sb.append(strValueOf3);
                        com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb.toString());
                        return new Purchase.PurchasesResult(zzak.zzl, null);
                    }
                }
                string = bundleZza.getString("INAPP_CONTINUATION_TOKEN");
                String strValueOf4 = String.valueOf(string);
                com.google.android.gms.internal.play_billing.zza.zza("BillingClient", strValueOf4.length() != 0 ? "Continuation token: ".concat(strValueOf4) : new String("Continuation token: "));
            } catch (Exception e2) {
                String strValueOf5 = String.valueOf(e2);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf5).length() + 57);
                sb2.append("Got exception trying to get purchases: ");
                sb2.append(strValueOf5);
                sb2.append("; try to reconnect");
                com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb2.toString());
                return new Purchase.PurchasesResult(zzak.zzo, null);
            }
        } while (!TextUtils.isEmpty(string));
        return new Purchase.PurchasesResult(zzak.zzn, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Runnable runnable) {
        if (Thread.interrupted()) {
            return;
        }
        this.zzc.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(ConsumeParams consumeParams, ConsumeResponseListener consumeResponseListener) {
        int iZzb;
        String strZzb;
        String purchaseToken = consumeParams.getPurchaseToken();
        try {
            String strValueOf = String.valueOf(purchaseToken);
            com.google.android.gms.internal.play_billing.zza.zza("BillingClient", strValueOf.length() != 0 ? "Consuming purchase with token: ".concat(strValueOf) : new String("Consuming purchase with token: "));
            if (this.zzn) {
                Bundle bundleZzc = this.zzg.zzc(9, this.zzf.getPackageName(), purchaseToken, com.google.android.gms.internal.play_billing.zza.zza(consumeParams, this.zzn, this.zzb));
                int i = bundleZzc.getInt("RESPONSE_CODE");
                strZzb = com.google.android.gms.internal.play_billing.zza.zzb(bundleZzc, "BillingClient");
                iZzb = i;
            } else {
                iZzb = this.zzg.zzb(3, this.zzf.getPackageName(), purchaseToken);
                strZzb = "";
            }
            BillingResult billingResultBuild = BillingResult.newBuilder().setResponseCode(iZzb).setDebugMessage(strZzb).build();
            if (iZzb == 0) {
                zza(new zzu(this, consumeResponseListener, billingResultBuild, purchaseToken));
            } else {
                zza(new zzx(this, iZzb, consumeResponseListener, billingResultBuild, purchaseToken));
            }
        } catch (Exception e) {
            zza(new zzw(this, e, consumeResponseListener, purchaseToken));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingResult zzd() {
        int i = this.zza;
        if (i == 0 || i == 3) {
            return zzak.zzo;
        }
        return zzak.zzl;
    }

    static /* synthetic */ Future zza(BillingClientImpl billingClientImpl, Callable callable, long j, Runnable runnable) {
        return billingClientImpl.zza(callable, 30000L, runnable);
    }
}
