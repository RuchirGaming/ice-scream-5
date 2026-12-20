package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ky implements ls {
    private final Context a;
    private nm<nq> b;
    private boolean e;
    private boolean f;
    private int c = 0;
    private long d = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    private ru g = ru.a;

    public ky(Context context) {
        this.a = context;
    }

    @Override // com.yandex.mobile.ads.impl.ls
    public final lp[] a(Handler handler, zi ziVar, mg mgVar, uh uhVar, sb sbVar, nm<nq> nmVar) {
        int i;
        int i2;
        int i3;
        int i4;
        nm<nq> nmVar2 = nmVar == null ? this.b : nmVar;
        ArrayList arrayList = new ArrayList();
        Context context = this.a;
        int i5 = this.c;
        ru ruVar = this.g;
        boolean z = this.e;
        boolean z2 = this.f;
        long j = this.d;
        nm<nq> nmVar3 = nmVar2;
        arrayList.add(new zd(context, ruVar, j, nmVar2, z, z2, handler, ziVar));
        if (i5 != 0) {
            int size = arrayList.size();
            if (i5 == 2) {
                size--;
            }
            try {
                try {
                    i4 = size + 1;
                    try {
                        arrayList.add(size, (lp) Class.forName("com.yandex.mobile.ads.exo.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, zi.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, ziVar, 50));
                        ye.b("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i4;
                        i4 = size;
                    }
                } catch (ClassNotFoundException unused2) {
                }
                try {
                    arrayList.add(i4, (lp) Class.forName("com.yandex.mobile.ads.exo.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, zi.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, ziVar, 50));
                    ye.b("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
                } catch (ClassNotFoundException unused3) {
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating AV1 extension", e);
                }
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating VP9 extension", e2);
            }
        }
        Context context2 = this.a;
        int i6 = this.c;
        mf[] mfVarArr = new mf[0];
        arrayList.add(new mq(context2, this.g, nmVar3, this.e, this.f, handler, mgVar, new mn(md.a(context2), mfVarArr)));
        if (i6 != 0) {
            int size2 = arrayList.size();
            if (i6 == 2) {
                size2--;
            }
            try {
                try {
                    Class<?> cls = Class.forName("com.yandex.mobile.ads.exo.ext.opus.LibopusAudioRenderer");
                    Class<?>[] clsArr = new Class[3];
                    i = 0;
                    try {
                        clsArr[0] = Handler.class;
                        clsArr[1] = mg.class;
                        clsArr[2] = mf[].class;
                        i2 = size2 + 1;
                        try {
                            arrayList.add(size2, (lp) cls.getConstructor(clsArr).newInstance(handler, mgVar, mfVarArr));
                            ye.b("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        } catch (ClassNotFoundException unused4) {
                            size2 = i2;
                            i2 = size2;
                        }
                    } catch (ClassNotFoundException unused5) {
                    }
                } catch (ClassNotFoundException unused6) {
                    i = 0;
                }
                try {
                    try {
                        Class<?> cls2 = Class.forName("com.yandex.mobile.ads.exo.ext.flac.LibflacAudioRenderer");
                        Class<?>[] clsArr2 = new Class[3];
                        clsArr2[i] = Handler.class;
                        clsArr2[1] = mg.class;
                        clsArr2[2] = mf[].class;
                        Constructor<?> constructor = cls2.getConstructor(clsArr2);
                        Object[] objArr = new Object[3];
                        objArr[i] = handler;
                        objArr[1] = mgVar;
                        objArr[2] = mfVarArr;
                        i3 = i2 + 1;
                        try {
                            arrayList.add(i2, (lp) constructor.newInstance(objArr));
                            ye.b("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        } catch (ClassNotFoundException unused7) {
                            i2 = i3;
                            i3 = i2;
                        }
                    } catch (ClassNotFoundException unused8) {
                    }
                    try {
                        Class<?> cls3 = Class.forName("com.yandex.mobile.ads.exo.ext.ffmpeg.FfmpegAudioRenderer");
                        Class<?>[] clsArr3 = new Class[3];
                        clsArr3[i] = Handler.class;
                        clsArr3[1] = mg.class;
                        clsArr3[2] = mf[].class;
                        Constructor<?> constructor2 = cls3.getConstructor(clsArr3);
                        Object[] objArr2 = new Object[3];
                        objArr2[i] = handler;
                        objArr2[1] = mgVar;
                        objArr2[2] = mfVarArr;
                        arrayList.add(i3, (lp) constructor2.newInstance(objArr2));
                        ye.b("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                    } catch (ClassNotFoundException unused9) {
                    } catch (Exception e3) {
                        throw new RuntimeException("Error instantiating FFmpeg extension", e3);
                    }
                } catch (Exception e4) {
                    throw new RuntimeException("Error instantiating FLAC extension", e4);
                }
            } catch (Exception e5) {
                throw new RuntimeException("Error instantiating Opus extension", e5);
            }
        } else {
            i = 0;
        }
        arrayList.add(new ui(uhVar, handler.getLooper()));
        arrayList.add(new sc(sbVar, handler.getLooper()));
        arrayList.add(new zk());
        return (lp[]) arrayList.toArray(new lp[i]);
    }
}
