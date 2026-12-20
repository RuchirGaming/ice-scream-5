package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gs implements gz {
    private final gq a;
    private final gn b;
    private final gw c;
    private final gu d;
    private he e;
    private final gx f;
    private final gy g;
    private final String h;
    private final aax i;
    private gv j;
    private abm k;
    private abl l;
    private gm m;
    private fu n;
    private ha o;

    public gs(gn gnVar) {
        this.b = gnVar;
        gw gwVar = new gw(new a(this, (byte) 0));
        this.c = gwVar;
        this.b.setWebViewClient(gwVar);
        this.a = new gq(this.b);
        this.d = new gu();
        this.i = new aax();
        this.e = he.LOADING;
        gx gxVar = new gx();
        this.f = gxVar;
        this.g = new gy(gnVar, gxVar, this);
        this.h = fc.a(this);
    }

    public final void a(gv gvVar) {
        this.j = gvVar;
    }

    public final void a(abm abmVar) {
        this.k = abmVar;
    }

    public final void a(abl ablVar) {
        this.l = ablVar;
    }

    public final void a(gm gmVar) {
        this.m = gmVar;
    }

    public final void a(fu fuVar) {
        this.n = fuVar;
    }

    public final void a(final String str) {
        Context context = this.b.getContext();
        gu guVar = this.d;
        String str2 = this.h;
        gu.a aVar = new gu.a() { // from class: com.yandex.mobile.ads.impl.gs.1
            @Override // com.yandex.mobile.ads.impl.gu.a
            public final void a(String str3) {
                gs.this.c.a(str3);
                gs.this.a.a(str);
            }
        };
        ht htVarA = hs.a().a(context);
        if (htVarA == null || TextUtils.isEmpty(htVarA.f())) {
            aVar.a(gu.a);
            return;
        }
        ask askVar = new ask(htVarA.f(), new aro.b<String>() { // from class: com.yandex.mobile.ads.impl.gu.1
            final /* synthetic */ a a;

            AnonymousClass1() {
                aVar = aVar;
            }

            @Override // com.yandex.mobile.ads.impl.aro.b
            public final /* bridge */ /* synthetic */ void a(Object obj) {
                aVar.a((String) obj);
            }
        }, new aro.a() { // from class: com.yandex.mobile.ads.impl.gu.2
            final /* synthetic */ a a;

            AnonymousClass2() {
                aVar = aVar;
            }

            @Override // com.yandex.mobile.ads.impl.aro.a
            public final void a(arz arzVar) {
                aVar.a(gu.a);
            }
        });
        askVar.a(str2);
        an.a().a(context, (arm) askVar);
    }

    public final void a() {
        hd hdVar = new hd(this.b);
        hf hfVar = new hf(aax.a(this.b));
        hb hbVarC = c(gx.a(this.b));
        he heVar = he.DEFAULT;
        this.e = heVar;
        this.a.a(heVar, hfVar, hbVarC, hdVar);
        this.a.a();
        gv gvVar = this.j;
        if (gvVar != null) {
            gvVar.a();
        }
    }

    public final void a(boolean z) {
        this.a.a(new hf(z));
        if (z) {
            this.g.a();
        } else {
            this.g.b();
            b(gx.a(this.b));
        }
    }

    @Override // com.yandex.mobile.ads.impl.gz
    public final void a(ha haVar) {
        b(haVar);
    }

    private void b(ha haVar) {
        if (haVar.equals(this.o)) {
            return;
        }
        this.o = haVar;
        this.a.a(c(haVar));
    }

    private static hb c(ha haVar) {
        return new hb(haVar.a(), haVar.b());
    }

    public final void b() {
        if (he.DEFAULT == this.e) {
            a(he.HIDDEN);
        }
    }

    public final void b(String str) {
        try {
            URI uri = new URI(str);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (!"mraid".equals(scheme) && !"mobileads".equals(scheme)) {
                return;
            }
            HashMap map = new HashMap();
            for (NameValuePair nameValuePair : URLEncodedUtils.parse(uri, C.UTF8_NAME)) {
                map.put(nameValuePair.getName(), nameValuePair.getValue());
            }
            gt gtVarA = gt.a(host);
            try {
                if (this.j == null) {
                    throw new gr("Invalid state to execute this command");
                }
                switch (AnonymousClass2.a[gtVarA.ordinal()]) {
                    case 1:
                        if (he.DEFAULT == this.e) {
                            a(he.HIDDEN);
                            if (this.m != null) {
                                this.m.a();
                            }
                        }
                        break;
                    case 2:
                        if (this.m != null) {
                            this.m.a(Boolean.parseBoolean((String) map.get("shouldUseCustomClose")));
                        }
                        break;
                    case 3:
                        if (this.j != null) {
                            String str2 = (String) map.get("url");
                            if (!TextUtils.isEmpty(str2)) {
                                this.j.a(str2);
                            } else {
                                throw new gr(String.format("Mraid open command sent an invalid URL: %s", str2));
                            }
                        }
                        break;
                    case 4:
                        if (this.n != null) {
                            this.n.a();
                        }
                        break;
                    case 5:
                        if (this.l != null) {
                            this.l.b();
                        }
                        break;
                    case 6:
                        if (this.l != null) {
                            this.l.c();
                        }
                        break;
                    case 7:
                        if (this.k != null) {
                            this.k.a();
                        }
                        break;
                    default:
                        throw new gr("Unspecified MRAID Javascript command");
                }
                this.a.a(gtVarA);
            } catch (gr e) {
                this.a.a(gtVarA, e.getMessage());
            }
        } catch (URISyntaxException unused) {
            this.a.a(gt.UNSPECIFIED, "Mraid command sent an invalid URL");
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gs$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[gt.values().length];
            a = iArr;
            try {
                iArr[gt.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[gt.USE_CUSTOM_CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[gt.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[gt.AD_VIDEO_COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[gt.IMPRESSION_TRACKING_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[gt.IMPRESSION_TRACKING_SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[gt.REWARDED_AD_COMPLETE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void a(he heVar) {
        this.e = heVar;
        this.a.a(heVar);
    }

    public final void c() {
        this.g.b();
        gu.a(this.b.getContext(), this.h);
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
    }

    private class a implements gi {
        private a() {
        }

        /* synthetic */ a(gs gsVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.gi
        public final void d() {
            gs.this.b.d();
        }

        @Override // com.yandex.mobile.ads.impl.gi
        public final void a(Context context, String str) {
            gs.this.b.a(context, str);
        }
    }
}
