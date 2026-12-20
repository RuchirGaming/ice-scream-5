package com.tapjoy.internal;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dw implements di.a {
    private int e;
    private long i;
    private static dw c = new dw();
    public static Handler a = new Handler(Looper.getMainLooper());
    private static Handler d = null;
    private static final Runnable j = new Runnable() { // from class: com.tapjoy.internal.dw.2
        @Override // java.lang.Runnable
        public final void run() {
            dw.b(dw.a());
        }
    };
    private static final Runnable k = new Runnable() { // from class: com.tapjoy.internal.dw.3
        @Override // java.lang.Runnable
        public final void run() {
            if (dw.d != null) {
                dw.d.post(dw.j);
                dw.d.postDelayed(dw.k, 200L);
            }
        }
    };
    public List<Object> b = new ArrayList();
    private dx g = new dx();
    private dj f = new dj();
    private ee h = new ee(new ea());

    dw() {
    }

    public static dw a() {
        return c;
    }

    private void a(long j2) {
        if (this.b.size() > 0) {
            Iterator<Object> it = this.b.iterator();
            while (it.hasNext()) {
                it.next();
                TimeUnit.NANOSECONDS.toMillis(j2);
            }
        }
    }

    private void a(View view, di diVar, JSONObject jSONObject, int i) {
        diVar.a(view, jSONObject, this, i == ef.a);
    }

    public static void b() {
        if (d == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            d = handler;
            handler.post(j);
            d.postDelayed(k, 200L);
        }
    }

    public static void c() {
        Handler handler = d;
        if (handler != null) {
            handler.removeCallbacks(k);
            d = null;
        }
    }

    @Override // com.tapjoy.internal.di.a
    public final void a(View view, di diVar, JSONObject jSONObject) {
        int i;
        String str;
        boolean z = false;
        if (dq.c(view) == null) {
            dx dxVar = this.g;
            if (dxVar.d.contains(view)) {
                i = ef.a;
            } else {
                i = dxVar.h ? ef.b : ef.c;
            }
            if (i == ef.c) {
                return;
            }
            JSONObject jSONObjectA = diVar.a(view);
            dn.a(jSONObject, jSONObjectA);
            dx dxVar2 = this.g;
            if (dxVar2.a.size() == 0) {
                str = null;
            } else {
                String str2 = dxVar2.a.get(view);
                if (str2 != null) {
                    dxVar2.a.remove(view);
                }
                str = str2;
            }
            if (str != null) {
                dn.a(jSONObjectA, str);
                this.g.h = true;
                z = true;
            }
            if (!z) {
                dx dxVar3 = this.g;
                dx.a aVar = dxVar3.b.get(view);
                if (aVar != null) {
                    dxVar3.b.remove(view);
                }
                if (aVar != null) {
                    dn.a(jSONObjectA, aVar);
                }
                a(view, diVar, jSONObjectA, i);
            }
            this.e++;
        }
    }

    static /* synthetic */ void b(dw dwVar) {
        String str;
        dwVar.e = 0;
        dwVar.i = System.nanoTime();
        dx dxVar = dwVar.g;
        dc dcVarA = dc.a();
        if (dcVarA != null) {
            for (cx cxVar : Collections.unmodifiableCollection(dcVarA.b)) {
                View viewC = cxVar.c();
                if (cxVar.d()) {
                    String str2 = cxVar.f;
                    if (viewC != null) {
                        if (viewC.hasWindowFocus()) {
                            HashSet hashSet = new HashSet();
                            View view = viewC;
                            while (true) {
                                if (view == null) {
                                    dxVar.d.addAll(hashSet);
                                    str = null;
                                    break;
                                }
                                String strC = dq.c(view);
                                if (strC != null) {
                                    str = strC;
                                    break;
                                } else {
                                    hashSet.add(view);
                                    Object parent = view.getParent();
                                    view = parent instanceof View ? (View) parent : null;
                                }
                            }
                        } else {
                            str = "noWindowFocus";
                        }
                        if (str == null) {
                            dxVar.e.add(str2);
                            dxVar.a.put(viewC, str2);
                            dxVar.a(cxVar);
                        } else {
                            dxVar.f.add(str2);
                            dxVar.c.put(str2, viewC);
                            dxVar.g.put(str2, str);
                        }
                    } else {
                        dxVar.f.add(str2);
                        dxVar.g.put(str2, "noAdView");
                    }
                }
            }
        }
        long jNanoTime = System.nanoTime();
        dk dkVar = dwVar.f.b;
        if (dwVar.g.f.size() > 0) {
            for (String str3 : dwVar.g.f) {
                JSONObject jSONObjectA = dkVar.a(null);
                View view2 = dwVar.g.c.get(str3);
                dl dlVar = dwVar.f.a;
                String str4 = dwVar.g.g.get(str3);
                if (str4 != null) {
                    JSONObject jSONObjectA2 = dlVar.a(view2);
                    dn.a(jSONObjectA2, str3);
                    dn.b(jSONObjectA2, str4);
                    dn.a(jSONObjectA, jSONObjectA2);
                }
                dn.a(jSONObjectA);
                HashSet hashSet2 = new HashSet();
                hashSet2.add(str3);
                ee eeVar = dwVar.h;
                eeVar.a.a(new ec(eeVar, hashSet2, jSONObjectA, jNanoTime));
            }
        }
        if (dwVar.g.e.size() > 0) {
            JSONObject jSONObjectA3 = dkVar.a(null);
            dwVar.a(null, dkVar, jSONObjectA3, ef.a);
            dn.a(jSONObjectA3);
            ee eeVar2 = dwVar.h;
            eeVar2.a.a(new ed(eeVar2, dwVar.g.e, jSONObjectA3, jNanoTime));
        } else {
            dwVar.h.b();
        }
        dx dxVar2 = dwVar.g;
        dxVar2.a.clear();
        dxVar2.b.clear();
        dxVar2.c.clear();
        dxVar2.d.clear();
        dxVar2.e.clear();
        dxVar2.f.clear();
        dxVar2.g.clear();
        dxVar2.h = false;
        dwVar.a(System.nanoTime() - dwVar.i);
    }
}
