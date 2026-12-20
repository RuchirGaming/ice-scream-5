package com.inmobi.media;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: VastResponse.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cz implements da {
    List<cu> a;
    public String b;
    public String c;
    public List<bt> d;
    public List<ct> e;
    public int f;
    private String g;
    private ct h;
    private ez.i i;
    private cu j;

    private static boolean a(double d, double d2, double d3) {
        return d3 > d && d3 <= d2;
    }

    cz(ez.i iVar) {
        this.j = null;
        this.a = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.i = iVar;
        this.f = 0;
    }

    private cz(List<bt> list, ez.i iVar) {
        this(iVar);
        if (list.size() != 0) {
            this.d = new ArrayList(list);
        }
    }

    public cz(String str, String str2, String str3, List<bt> list, List<ct> list2, ez.i iVar) {
        this(list, iVar);
        if (list2.size() != 0) {
            this.e = new ArrayList(list2);
        }
        this.g = str;
        this.a.add(new cu(str));
        this.b = str2;
        this.c = str3;
    }

    @Override // com.inmobi.media.da
    public final String a() {
        return this.c;
    }

    @Override // com.inmobi.media.da
    public final String b() throws Throwable {
        cu cuVarA;
        Iterator<cu> it;
        boolean zHasNext;
        boolean zA;
        boolean zA2;
        int i;
        String str = this.g;
        if (str != null) {
            return str;
        }
        as.a();
        List<String> listF = as.f();
        cu cuVarB = null;
        if (listF.isEmpty()) {
            cuVarA = null;
            break;
        }
        Iterator<cu> it2 = this.a.iterator();
        do {
            if (!it2.hasNext()) {
                cuVarA = null;
                break;
            }
            cuVarA = it2.next();
        } while (!listF.contains(cuVarA.a));
        if (cuVarA != null) {
            this.j = cuVarA;
            String str2 = cuVarA.a;
            this.g = str2;
            return str2;
        }
        double d = this.i.optimalVastVideoSize;
        Double.isNaN(d);
        double d2 = (d * 2.0d) / 1048576.0d;
        double d3 = this.i.vastMaxAssetSize;
        double d4 = 1.0d;
        Double.isNaN(d3);
        double d5 = (d3 * 1.0d) / 1048576.0d;
        for (cu cuVar : this.a) {
            String[] strArrSplit = this.b.split(":");
            try {
                i = (Integer.parseInt(strArrSplit[1]) * 60) + Integer.parseInt(strArrSplit[2]);
            } catch (ArrayIndexOutOfBoundsException e) {
                i = 0;
                fq.a().a(new gq(e));
            }
            double d6 = cuVar.b;
            Double.isNaN(d6);
            double d7 = i;
            Double.isNaN(d7);
            double d8 = ((d6 * d4) * d7) / 8192.0d;
            cuVar.c = d8;
            if (a(0.0d, d2, d8)) {
                cuVarA = a(cuVarA, cuVar, d8);
            } else if (a(d2, d5, d8)) {
                cuVarB = b(cuVarB, cuVar, d8);
            }
            d4 = 1.0d;
        }
        a(cuVarA, cuVarB);
        if (TextUtils.isEmpty(this.g)) {
            ez.b bVar = this.i.bitRate;
            if (bVar.bitrate_mandatory || this.a.size() == 0) {
                return this.g;
            }
            CountDownLatch countDownLatch = new CountDownLatch(this.a.size());
            try {
                a(bVar, countDownLatch);
                countDownLatch.await(bVar.headerTimeout, TimeUnit.MILLISECONDS);
                while (zHasNext) {
                    if (!zA) {
                        if (zA2) {
                            cuVarB = b(cuVarB, it.next(), r2.c);
                        }
                    }
                }
            } catch (Exception e2) {
                fq.a().a(new gq(e2));
                while (zHasNext) {
                    if (!zA) {
                        if (zA2) {
                            cuVarB = b(cuVarB, it.next(), r2.c);
                        }
                    }
                }
            } finally {
                for (cu cuVar2 : this.a) {
                    double d9 = cuVar2.c;
                    if (a(0.0d, d2, d9)) {
                        cuVarA = a(cuVarA, cuVar2, d9);
                    } else if (a(d2, d5, d9)) {
                        cuVarB = b(cuVarB, cuVar2, d9);
                    }
                }
                a(cuVarA, cuVarB);
            }
        }
        return this.g;
    }

    private void a(ez.b bVar, CountDownLatch countDownLatch) {
        Iterator<cu> it = this.a.iterator();
        while (it.hasNext()) {
            final cv cvVar = new cv(it.next(), bVar.headerTimeout, countDownLatch);
            cvVar.c = SystemClock.elapsedRealtime();
            cv.d.execute(new Runnable() { // from class: com.inmobi.media.cv.2
                AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        gi giVarA = new gl(cv.this.a).a();
                        if (giVarA != null) {
                            if (giVarA.a()) {
                                cv.this.a(giVarA);
                                return;
                            }
                            cv cvVar2 = cv.this;
                            try {
                                try {
                                    ic.a().a(cvVar2.a.h());
                                    ic.a().b(giVarA.d());
                                    ic.a().c(SystemClock.elapsedRealtime() - cvVar2.c);
                                    if (cvVar2.b.get() != null) {
                                        double d = giVarA.b;
                                        Double.isNaN(d);
                                        cvVar2.b.get().c = (d * 1.0d) / 1048576.0d;
                                    }
                                } catch (Exception e) {
                                    fq.a().a(new gq(e));
                                    cvVar2.a();
                                }
                            } finally {
                                cvVar2.a();
                            }
                        }
                    } catch (Exception unused) {
                        String unused2 = cv.e;
                        gg ggVar = new gg(-1, "Network request failed with unknown error");
                        gi giVar = new gi();
                        giVar.a = ggVar;
                        cv.this.a(giVar);
                    }
                }
            });
        }
    }

    private void a(cu cuVar, cu cuVar2) {
        if (cuVar != null) {
            this.j = cuVar;
            this.g = cuVar.a;
        } else if (cuVar2 != null) {
            this.j = cuVar2;
            this.g = cuVar2.a;
        }
    }

    @Override // com.inmobi.media.da
    public final List<cu> c() {
        return this.a;
    }

    @Override // com.inmobi.media.da
    public final List<bt> d() {
        return this.d;
    }

    @Override // com.inmobi.media.da
    public final List<ct> e() {
        return this.e;
    }

    @Override // com.inmobi.media.da
    public final void a(ct ctVar) {
        this.h = ctVar;
    }

    @Override // com.inmobi.media.da
    public final ct f() {
        return this.h;
    }

    final void a(bt btVar) {
        this.d.add(btVar);
    }

    private static cu a(cu cuVar, cu cuVar2, double d) {
        return (cuVar != null && d <= cuVar.c) ? cuVar : cuVar2;
    }

    private static cu b(cu cuVar, cu cuVar2, double d) {
        return (cuVar != null && d >= cuVar.c) ? cuVar : cuVar2;
    }
}
