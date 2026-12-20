package com.tapjoy.internal;

import android.graphics.Point;
import android.os.SystemClock;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.model.VisionDataDBAdapter;
import java.util.ArrayList;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class hw extends hs {
    public static final bd<hw> n = new bd<hw>() { // from class: com.tapjoy.internal.hw.1
        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ hw a(bi biVar) {
            return new hw(biVar);
        }
    };

    @Nullable
    public hz a;

    @Nullable
    public hz b;
    public hz c;

    @Nullable
    public Point d;

    @Nullable
    public hz e;

    @Nullable
    public hz f;
    public String g;

    @Nullable
    public gn h;
    public ArrayList<hu> i = new ArrayList<>();
    public ArrayList<hu> j = new ArrayList<>();
    public Map<String, Object> k;
    public long l;

    @Nullable
    public hx m;

    public hw() {
    }

    hw(bi biVar) {
        biVar.h();
        String strB = null;
        String strB2 = null;
        while (biVar.j()) {
            String strL = biVar.l();
            if ("frame".equals(strL)) {
                biVar.h();
                while (biVar.j()) {
                    String strL2 = biVar.l();
                    if ("portrait".equals(strL2)) {
                        this.a = hz.e.a(biVar);
                    } else if ("landscape".equals(strL2)) {
                        this.b = hz.e.a(biVar);
                    } else if ("close_button".equals(strL2)) {
                        this.c = hz.e.a(biVar);
                    } else if ("close_button_offset".equals(strL2)) {
                        this.d = be.a.a(biVar);
                    } else {
                        biVar.s();
                    }
                }
                biVar.i();
            } else if (VisionDataDBAdapter.VisionDataColumns.COLUMN_CREATIVE.equals(strL)) {
                biVar.h();
                while (biVar.j()) {
                    String strL3 = biVar.l();
                    if ("portrait".equals(strL3)) {
                        this.e = hz.e.a(biVar);
                    } else if ("landscape".equals(strL3)) {
                        this.f = hz.e.a(biVar);
                    } else {
                        biVar.s();
                    }
                }
                biVar.i();
            } else if ("url".equals(strL)) {
                this.g = biVar.b();
            } else if (hq.a(strL)) {
                this.h = hq.a(strL, biVar);
            } else if ("mappings".equals(strL)) {
                biVar.h();
                while (biVar.j()) {
                    String strL4 = biVar.l();
                    if ("portrait".equals(strL4)) {
                        biVar.a(this.i, hu.h);
                    } else if ("landscape".equals(strL4)) {
                        biVar.a(this.j, hu.h);
                    } else {
                        biVar.s();
                    }
                }
                biVar.i();
            } else if ("meta".equals(strL)) {
                this.k = biVar.d();
            } else if ("ttl".equals(strL)) {
                this.l = SystemClock.elapsedRealtime() + ((long) (biVar.p() * 1000.0d));
            } else if ("no_more_today".equals(strL)) {
                this.m = hx.d.a(biVar);
            } else if ("ad_content".equals(strL)) {
                strB = biVar.b();
            } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strL)) {
                strB2 = biVar.b();
            } else {
                biVar.s();
            }
        }
        biVar.i();
        if (this.g == null) {
            this.g = "";
        }
        ArrayList<hu> arrayList = this.i;
        if (arrayList != null) {
            for (hu huVar : arrayList) {
                if (huVar.f == null) {
                    huVar.f = strB;
                }
                if (huVar.e == null) {
                    huVar.e = strB2;
                }
            }
        }
        ArrayList<hu> arrayList2 = this.j;
        if (arrayList2 != null) {
            for (hu huVar2 : arrayList2) {
                if (huVar2.f == null) {
                    huVar2.f = strB;
                }
                if (huVar2.e == null) {
                    huVar2.e = strB2;
                }
            }
        }
    }

    public final boolean a() {
        return (this.c == null || this.a == null || this.e == null) ? false : true;
    }

    public final boolean b() {
        return (this.c == null || this.b == null || this.f == null) ? false : true;
    }
}
