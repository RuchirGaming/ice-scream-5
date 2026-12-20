package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import java.util.List;

/* JADX INFO: compiled from: OmidTrackedNativeDisplayAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dz extends dc {
    private static final String d = dz.class.getSimpleName();
    private final dd e;
    private du f;

    public dz(h hVar, dd ddVar, du duVar) {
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
        try {
            this.f.a(b);
        } catch (Exception unused) {
        } finally {
            this.e.a(b);
        }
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

    public static du a(List<VerificationScriptResource> list, String str) {
        return new dv("native_display_ad", eb.a.a.a(list, str));
    }

    @Override // com.inmobi.media.dd
    public final void a(View... viewArr) {
        View viewI;
        try {
            if (this.c.viewability.omidConfig.omidEnabled && eb.a.a.a() && (this.a instanceof k) && (viewI = ((k) this.a).i()) != null) {
                this.f.a(viewI, null, this.e.b());
            }
        } catch (Exception unused) {
        } finally {
            this.e.a(viewArr);
        }
    }
}
