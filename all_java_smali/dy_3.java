package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;

/* JADX INFO: compiled from: OmidTrackedHtmlAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dy extends dc {
    private static final String d = dy.class.getSimpleName();
    private final dd e;
    private du f;

    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    public static du a(String str, n nVar, String str2, boolean z) {
        byte b;
        AdSessionContext adSessionContextA = a(nVar, str2);
        int iHashCode = str.hashCode();
        if (iHashCode != -284840886) {
            if (iHashCode != 112202875) {
                if (iHashCode == 1425678798 && str.equals("nonvideo")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (str.equals("video")) {
                b = 3;
            } else {
                b = -1;
            }
        } else if (str.equals("unknown")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 2) {
            return new dv("html_display_ad", adSessionContextA);
        }
        if (b != 3) {
            return null;
        }
        return new dv("html_video_ad", adSessionContextA, z);
    }

    public dy(h hVar, dd ddVar, du duVar) {
        super(hVar);
        this.e = ddVar;
        this.f = duVar;
    }

    @Override // com.inmobi.media.dd
    public final View c() {
        return this.e.c();
    }

    @Override // com.inmobi.media.dd
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        return this.e.a(view, viewGroup, z);
    }

    @Override // com.inmobi.media.dd
    public final View b() {
        return this.e.b();
    }

    @Override // com.inmobi.media.dd
    public final void d() {
        try {
            this.f.a();
        } catch (Exception unused) {
        } finally {
            this.e.d();
        }
    }

    @Override // com.inmobi.media.dd
    public final void a(byte b) {
        this.e.a(b);
    }

    @Override // com.inmobi.media.dd
    public final void a(Context context, byte b) {
        this.e.a(context, b);
    }

    @Override // com.inmobi.media.dd
    public final void e() {
        super.e();
        try {
            this.f = null;
        } catch (Exception unused) {
        } finally {
            this.e.e();
        }
    }

    public static AdSessionContext a(n nVar, String str) {
        if (nVar != null) {
            return eb.a.a.a(nVar, str);
        }
        return null;
    }

    @Override // com.inmobi.media.dd
    public final void a(View... viewArr) {
        View viewV;
        try {
            if (this.c.viewability.omidConfig.omidEnabled && eb.a.a.a()) {
                if (this.a instanceof k) {
                    viewV = ((k) this.a).v();
                } else {
                    viewV = this.e.b() instanceof WebView ? (WebView) this.e.b() : null;
                }
                if (viewV != null) {
                    this.f.a(viewV, viewArr, null);
                }
            }
        } catch (Exception unused) {
        } finally {
            this.e.a(viewArr);
        }
    }
}
