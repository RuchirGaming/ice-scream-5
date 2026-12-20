package com.my.target;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class id {
    public static float[] a(float f, float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = (f / 100.0f) * fArr[i];
        }
        return fArr2;
    }

    public static <T extends bt> float[] a(cr<T> crVar, float[] fArr, float f) {
        int i;
        float f2;
        float fRound;
        HashSet hashSet = new HashSet();
        if (fArr != null && fArr.length > 0) {
            Arrays.sort(fArr);
        }
        List<cf<T>> listCa = crVar.ca();
        int i2 = 0;
        int i3 = 0;
        for (cf<T> cfVar : listCa) {
            if (fArr == null) {
                fRound = Math.round((cfVar.getPointP() > 0.0f ? (cfVar.getPointP() / 100.0f) * f : (cfVar.getPoint() < 0.0f || cfVar.getPoint() > f) ? f / 2.0f : cfVar.getPoint()) * 10.0f) / 10.0f;
                cfVar.setPoint(fRound);
            } else {
                if (i3 < fArr.length) {
                    float f3 = fArr[i3];
                    if (!cfVar.getType().equals("statistics")) {
                        i3++;
                    }
                    if (f3 > f) {
                        ae.a("Cannot set midroll position " + f3 + ": out of duration");
                    } else {
                        cfVar.setPoint(f3);
                        fRound = f3;
                    }
                }
                cfVar.setPoint(-1.0f);
            }
            hashSet.add(Float.valueOf(fRound));
        }
        if (fArr == null || fArr.length > listCa.size()) {
            for (bp bpVar : crVar.cb()) {
                if (fArr == null) {
                    float fRound2 = Math.round((bpVar.getPointP() >= 0.0f ? (bpVar.getPointP() / 100.0f) * f : (bpVar.getPoint() < 0.0f || bpVar.getPoint() > f) ? f / 2.0f : bpVar.getPoint()) * 10.0f) / 10.0f;
                    bpVar.setPoint(fRound2);
                    i = i3;
                    f2 = fRound2;
                } else if (i3 < fArr.length) {
                    i = i3 + 1;
                    f2 = fArr[i3];
                    if (f2 > f) {
                        ae.a("Cannot set midroll position " + f2 + ": out of duration");
                        bpVar.setPoint(-1.0f);
                    } else {
                        bpVar.setPoint(f2);
                    }
                    i3 = i;
                } else {
                    bpVar.setPoint(-1.0f);
                }
                hashSet.add(Float.valueOf(f2));
                i3 = i;
            }
        }
        float[] fArr2 = new float[hashSet.size()];
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            fArr2[i2] = ((Float) it.next()).floatValue();
            i2++;
        }
        Arrays.sort(fArr2);
        return fArr2;
    }

    public static boolean eG() {
        try {
            Class.forName("com.google.android.exoplayer2.ExoPlayer");
            Class.forName(iu.class.getName());
            return true;
        } catch (Throwable unused) {
            ae.a("ExoPlayer doesn't exist, add ExoPlayer dependency to play video");
            return false;
        }
    }

    public static boolean eH() {
        try {
            Class.forName("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
