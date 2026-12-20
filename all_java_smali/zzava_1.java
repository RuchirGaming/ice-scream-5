package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.io.IOException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzava implements BaseGmsClient.BaseConnectionCallbacks {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ zzaus zza;
    final /* synthetic */ zzcde zzb;
    final /* synthetic */ zzavc zzc;

    zzava(zzavc zzavcVar, zzaus zzausVar, zzcde zzcdeVar) {
        this.zzc = zzavcVar;
        this.zza = zzausVar;
        this.zzb = zzcdeVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        synchronized (this.zzc.zzd) {
            if (this.zzc.zzb) {
                return;
            }
            zzavc.zze(this.zzc, true);
            final zzaur zzaurVar = this.zzc.zza;
            if (zzaurVar != null) {
                zzflb zzflbVar = zzccz.zza;
                final zzaus zzausVar = this.zza;
                final zzcde zzcdeVar = this.zzb;
                final zzfla<?> zzflaVarZza = zzflbVar.zza(new Runnable(this, zzaurVar, zzausVar, zzcdeVar) { // from class: com.google.android.gms.internal.ads.zzaux
                    private final zzava zza;
                    private final zzaur zzb;
                    private final zzaus zzc;
                    private final zzcde zzd;

                    {
                        this.zza = this;
                        this.zzb = zzaurVar;
                        this.zzc = zzausVar;
                        this.zzd = zzcdeVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        zzava zzavaVar = this.zza;
                        zzaur zzaurVar2 = this.zzb;
                        zzaus zzausVar2 = this.zzc;
                        zzcde zzcdeVar2 = this.zzd;
                        try {
                            zzauu zzauuVarZzq = zzaurVar2.zzq();
                            zzaup zzaupVarZzf = zzaurVar2.zzp() ? zzauuVarZzq.zzf(zzausVar2) : zzauuVarZzq.zze(zzausVar2);
                            if (!zzaupVarZzf.zza()) {
                                zzcdeVar2.zzd(new RuntimeException("No entry contents."));
                                zzavc.zzb(zzavaVar.zzc);
                                return;
                            }
                            zzauz zzauzVar = new zzauz(zzavaVar, zzaupVarZzf.zzb(), 1);
                            int i = zzauzVar.read();
                            if (i == -1) {
                                throw new IOException("Unable to read from cache.");
                            }
                            zzauzVar.unread(i);
                            zzcdeVar2.zzc(zzave.zza(zzauzVar, zzaupVarZzf.zzd(), zzaupVarZzf.zzg(), zzaupVarZzf.zzf(), zzaupVarZzf.zze()));
                        } catch (RemoteException | IOException e) {
                            com.google.android.gms.ads.internal.util.zze.zzg("Unable to obtain a cache service instance.", e);
                            zzcdeVar2.zzd(e);
                            zzavc.zzb(zzavaVar.zzc);
                        }
                    }
                });
                final zzcde zzcdeVar2 = this.zzb;
                zzcdeVar2.zze(new Runnable(zzcdeVar2, zzflaVarZza) { // from class: com.google.android.gms.internal.ads.zzauy
                    private final zzcde zza;
                    private final Future zzb;

                    {
                        this.zza = zzcdeVar2;
                        this.zzb = zzflaVarZza;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        zzcde zzcdeVar3 = this.zza;
                        Future future = this.zzb;
                        int i = zzava.zzd;
                        if (zzcdeVar3.isCancelled()) {
                            future.cancel(true);
                        }
                    }
                }, zzccz.zzf);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
    }
}
