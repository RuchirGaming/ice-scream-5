package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzey implements zzex {
    protected static volatile zzfy zza;
    protected MotionEvent zzb;
    protected double zzk;
    protected float zzl;
    protected float zzm;
    protected float zzn;
    protected float zzo;
    protected DisplayMetrics zzq;
    private double zzr;
    private double zzs;
    protected final LinkedList<MotionEvent> zzc = new LinkedList<>();
    protected long zzd = 0;
    protected long zze = 0;
    protected long zzf = 0;
    protected long zzg = 0;
    protected long zzh = 0;
    protected long zzi = 0;
    protected long zzj = 0;
    private boolean zzt = false;
    protected boolean zzp = false;

    protected zzey(Context context) {
        try {
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzbK)).booleanValue()) {
                zzeb.zza();
            } else {
                zzfz.zza(zza);
            }
            this.zzq = context.getResources().getDisplayMetrics();
        } catch (Throwable unused) {
        }
    }

    private final void zzm() {
        this.zzh = 0L;
        this.zzd = 0L;
        this.zze = 0L;
        this.zzf = 0L;
        this.zzg = 0L;
        this.zzi = 0L;
        this.zzj = 0L;
        if (this.zzc.size() > 0) {
            Iterator<MotionEvent> it = this.zzc.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
            this.zzc.clear();
        } else {
            MotionEvent motionEvent = this.zzb;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        }
        this.zzb = null;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9 A[Catch: Exception -> 0x0103, TryCatch #3 {Exception -> 0x0103, blocks: (B:47:0x00bc, B:50:0x00c9, B:58:0x00eb, B:59:0x00fd), top: B:79:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fd A[Catch: Exception -> 0x0103, TRY_LEAVE, TryCatch #3 {Exception -> 0x0103, blocks: (B:47:0x00bc, B:50:0x00c9, B:58:0x00eb, B:59:0x00fd), top: B:79:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:79:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final String zzn(Context context, String str, int i, View view, Activity activity, byte[] bArr) {
        zzew zzewVarZzi;
        String str2;
        int i2;
        Exception exc;
        int i3;
        int i4;
        long jCurrentTimeMillis;
        String strZzb;
        int i5;
        int i6;
        int i7;
        int i8 = i;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        boolean zBooleanValue = ((Boolean) zzbba.zzc().zzb(zzbfq.zzbA)).booleanValue();
        zzcn zzcnVarZza = null;
        if (zBooleanValue) {
            zzewVarZzi = zza != null ? zza.zzi() : null;
            str2 = true != ((Boolean) zzbba.zzc().zzb(zzbfq.zzbK)).booleanValue() ? "te" : "be";
        } else {
            zzewVarZzi = null;
            str2 = null;
        }
        try {
            if (i8 == 3) {
                zzcnVarZza = zzb(context, view, activity);
                try {
                    this.zzt = true;
                    i7 = 1002;
                } catch (Exception e) {
                    exc = e;
                    i2 = 3;
                    if (!zBooleanValue) {
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (zzcnVarZza != null) {
                        try {
                            if (zzcnVarZza.zzah().zzaw() == 0) {
                                strZzb = Integer.toString(5);
                            } else {
                                strZzb = zzeb.zzb(zzcnVarZza.zzah(), str);
                                if (zBooleanValue) {
                                    if (i8 == i2) {
                                        i5 = 1006;
                                    } else if (i8 == i3) {
                                        i5 = 1010;
                                    } else {
                                        i5 = 1004;
                                    }
                                    zzewVarZzi.zza(i5, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                                }
                            }
                        } catch (Exception e2) {
                            strZzb = Integer.toString(7);
                            if (zBooleanValue && zzewVarZzi != null) {
                                if (i8 == i2) {
                                    i6 = 1007;
                                } else {
                                    i6 = i8 == i3 ? 1011 : 1005;
                                }
                                zzewVarZzi.zza(i6, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, e2);
                            }
                        }
                    } else {
                        strZzb = Integer.toString(5);
                    }
                    return strZzb;
                }
            } else if (i8 == 2) {
                zzcnVarZza = zzc(context, view, activity);
                i7 = 1008;
            } else {
                zzcnVarZza = zza(context, null);
                i7 = 1000;
            }
            if (!zBooleanValue || zzewVarZzi == null) {
                i2 = 3;
            } else {
                i2 = 3;
                try {
                    zzewVarZzi.zza(i7, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, null);
                } catch (Exception e3) {
                    e = e3;
                    exc = e;
                    if (!zBooleanValue && zzewVarZzi != null) {
                        if (i8 == i2) {
                            i3 = 2;
                            i4 = 1003;
                        } else {
                            i3 = 2;
                            if (i8 == 2) {
                                i4 = 1009;
                            } else {
                                i8 = 1;
                                i4 = 1001;
                            }
                        }
                        zzewVarZzi.zza(i4, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, exc);
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (zzcnVarZza != null) {
                        strZzb = Integer.toString(5);
                    } else if (zzcnVarZza.zzah().zzaw() == 0) {
                        strZzb = Integer.toString(5);
                    } else {
                        strZzb = zzeb.zzb(zzcnVarZza.zzah(), str);
                        if (zBooleanValue) {
                            if (i8 == i2) {
                                i5 = 1006;
                            } else if (i8 == i3) {
                                i5 = 1010;
                            } else {
                                i5 = 1004;
                            }
                            zzewVarZzi.zza(i5, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                        }
                    }
                    return strZzb;
                }
            }
        } catch (Exception e4) {
            e = e4;
            i2 = 3;
        }
        i3 = 2;
        jCurrentTimeMillis = System.currentTimeMillis();
        if (zzcnVarZza != null) {
            strZzb = Integer.toString(5);
        } else if (zzcnVarZza.zzah().zzaw() == 0) {
            strZzb = Integer.toString(5);
        } else {
            strZzb = zzeb.zzb(zzcnVarZza.zzah(), str);
            if (zBooleanValue && zzewVarZzi != null) {
                if (i8 == i2) {
                    i5 = 1006;
                } else if (i8 == i3) {
                    i5 = 1010;
                } else {
                    i5 = 1004;
                }
                zzewVarZzi.zza(i5, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
            }
        }
        return strZzb;
    }

    protected abstract zzcn zza(Context context, zzce zzceVar);

    protected abstract zzcn zzb(Context context, View view, Activity activity);

    protected abstract zzcn zzc(Context context, View view, Activity activity);

    @Override // com.google.android.gms.internal.ads.zzex
    public final void zzd(MotionEvent motionEvent) {
        Long l;
        if (this.zzt) {
            zzm();
            this.zzt = false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.zzk = 0.0d;
            this.zzr = motionEvent.getRawX();
            this.zzs = motionEvent.getRawY();
        } else if (action == 1 || action == 2) {
            double rawX = motionEvent.getRawX();
            double rawY = motionEvent.getRawY();
            double d = this.zzr;
            Double.isNaN(rawX);
            double d2 = rawX - d;
            double d3 = this.zzs;
            Double.isNaN(rawY);
            double d4 = rawY - d3;
            this.zzk += Math.sqrt((d2 * d2) + (d4 * d4));
            this.zzr = rawX;
            this.zzs = rawY;
        }
        int action2 = motionEvent.getAction();
        if (action2 != 0) {
            try {
                if (action2 == 1) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    this.zzb = motionEventObtain;
                    this.zzc.add(motionEventObtain);
                    if (this.zzc.size() > 6) {
                        this.zzc.remove().recycle();
                    }
                    this.zzf++;
                    this.zzh = zzl(new Throwable().getStackTrace());
                } else if (action2 == 2) {
                    this.zze += (long) (motionEvent.getHistorySize() + 1);
                    zzga zzgaVarZzk = zzk(motionEvent);
                    Long l2 = zzgaVarZzk.zzd;
                    if (l2 != null && zzgaVarZzk.zzg != null) {
                        this.zzi += l2.longValue() + zzgaVarZzk.zzg.longValue();
                    }
                    if (this.zzq != null && (l = zzgaVarZzk.zze) != null && zzgaVarZzk.zzh != null) {
                        this.zzj += l.longValue() + zzgaVarZzk.zzh.longValue();
                    }
                } else if (action2 == 3) {
                    this.zzg++;
                }
            } catch (zzfp unused) {
            }
        } else {
            this.zzl = motionEvent.getX();
            this.zzm = motionEvent.getY();
            this.zzn = motionEvent.getRawX();
            this.zzo = motionEvent.getRawY();
            this.zzd++;
        }
        this.zzp = true;
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final void zze(int i, int i2, int i3) {
        MotionEvent motionEventObtain;
        if (this.zzb != null) {
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzby)).booleanValue()) {
                zzm();
            } else {
                this.zzb.recycle();
            }
        }
        DisplayMetrics displayMetrics = this.zzq;
        if (displayMetrics != null) {
            motionEventObtain = MotionEvent.obtain(0L, i3, 1, i * displayMetrics.density, this.zzq.density * i2, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        } else {
            motionEventObtain = null;
        }
        this.zzb = motionEventObtain;
        this.zzp = false;
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final String zzf(Context context, String str, View view, Activity activity) {
        return zzn(context, str, 3, view, activity, null);
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final String zzg(Context context, String str, View view) {
        return zzn(context, str, 3, view, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public void zzh(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final String zzi(Context context, View view, Activity activity) {
        return zzn(context, null, 2, view, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final String zzj(Context context) {
        if (zzgb.zzd()) {
            throw new IllegalStateException("The caller must not be called from the UI thread.");
        }
        return zzn(context, null, 1, null, null, null);
    }

    protected abstract zzga zzk(MotionEvent motionEvent) throws zzfp;

    protected abstract long zzl(StackTraceElement[] stackTraceElementArr) throws zzfp;
}
