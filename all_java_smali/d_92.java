package com.fyber.inneractive.sdk.d;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.widget.ImageView;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.u;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.h.ag;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.videokit.R;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d {
    int a;
    public final InneractiveAdRequest b;
    public final com.fyber.inneractive.sdk.j.g c;
    public com.fyber.inneractive.sdk.config.a.s d;
    public com.fyber.inneractive.sdk.g.a.a e;
    public boolean f = false;
    public View g = null;
    public com.fyber.inneractive.sdk.player.b.c h;
    public boolean i;
    public ag j;
    public UnitDisplayType k;
    public boolean l;
    public int m;
    public int n;
    public u o;
    int p;
    private Context q;

    public d(Context context, com.fyber.inneractive.sdk.j.g gVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.config.a.s sVar) {
        this.a = 2;
        this.e = gVar.E;
        this.q = context;
        this.c = gVar;
        this.b = inneractiveAdRequest;
        this.d = sVar;
        this.a = IAConfigManager.c().a.a("companion_retry_count", 2, 0);
    }

    private void b() {
        com.fyber.inneractive.sdk.h.m mVar = com.fyber.inneractive.sdk.h.m.VAST_COMPANION_LOAD_ATTEMPT;
        InneractiveAdRequest inneractiveAdRequest = this.b;
        com.fyber.inneractive.sdk.j.g gVar = this.c;
        com.fyber.inneractive.sdk.config.a.s sVar = this.d;
        new com.fyber.inneractive.sdk.h.n.a(mVar, inneractiveAdRequest, gVar, sVar == null ? null : sVar.b()).b(null);
    }

    public final void a() {
        boolean z;
        if (this.f) {
            return;
        }
        IAlog.b("%sloadNextVastCompanion called", IAlog.a(this));
        this.i = false;
        this.g = null;
        if (this.e == null) {
            IAlog.b("%svast data is null! Object must have already been destroyed", IAlog.a(this));
            z = false;
        } else {
            z = true;
        }
        if (this.e.f.size() == 0) {
            IAlog.e("%sgetNextIAvastCompanion - No companion ads found", IAlog.a(this));
            z = false;
        }
        if (!z) {
            IAlog.b("%sno more companion ads available.", IAlog.a(this));
            return;
        }
        com.fyber.inneractive.sdk.g.a.a aVar = this.e;
        aVar.g = aVar.f.poll();
        com.fyber.inneractive.sdk.g.a.b bVar = aVar.g;
        IAlog.b("%sgetNextIAvastCompanion returning: %s", IAlog.a(this), bVar);
        this.p = 0;
        if (bVar != null) {
            if (bVar.a == com.fyber.inneractive.sdk.g.a.g.Static && !com.fyber.inneractive.sdk.g.a.h.Gif.equals(bVar.b)) {
                b(bVar);
            } else {
                a(bVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f9  */
    final void a(final com.fyber.inneractive.sdk.g.a.b bVar) {
        String str;
        String strReplace;
        if (com.fyber.inneractive.sdk.util.r.a(com.fyber.inneractive.sdk.util.r.b.Mraid)) {
            b();
            this.p++;
            IAlog.a(IAlog.b, "%s: %s", "COMPANION_TYPE", bVar.a.name());
            com.fyber.inneractive.sdk.player.b.c cVar = new com.fyber.inneractive.sdk.player.b.c(this.q, this.k, this.l, this.m, this.n, this.o, bVar.a);
            this.h = cVar;
            this.g = cVar.a == null ? null : cVar.a.e();
            com.fyber.inneractive.sdk.m.a.b bVar2 = new com.fyber.inneractive.sdk.m.a.b() { // from class: com.fyber.inneractive.sdk.d.d.1
                @Override // com.fyber.inneractive.sdk.m.a.b
                public final void a(com.fyber.inneractive.sdk.m.a aVar) {
                    if (aVar != null) {
                        d.this.f = true;
                    }
                }

                @Override // com.fyber.inneractive.sdk.m.a.b
                public final void a(InneractiveErrorCode inneractiveErrorCode) {
                    IAlog.b(IAlog.a(d.this) + " Fetching companion html failed!", new Object[0]);
                    d.this.f = false;
                    if (d.this.p > d.this.a) {
                        com.fyber.inneractive.sdk.h.n.a aVar = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.l.VAST_COMPANION_FAILED_LOADING, d.this.b, d.this.c, d.this.d.b());
                        aVar.a("companion_data", bVar.a());
                        aVar.b(null);
                        d.this.f = false;
                        d.this.a();
                        return;
                    }
                    IAlog.b("%sloadHtmlCompanion retry", IAlog.a(this));
                    d.this.a(bVar);
                }
            };
            String str2 = bVar.e;
            if (bVar.a == com.fyber.inneractive.sdk.g.a.g.Iframe) {
                strReplace = com.fyber.inneractive.sdk.util.l.d("fyb_iframe_endcard_tmpl.html").replace("$__IMGSRC__$", bVar.e).replace("$__SrcIframeUrl__$", bVar.e);
            } else {
                if (bVar.a == com.fyber.inneractive.sdk.g.a.g.Static && bVar.b == com.fyber.inneractive.sdk.g.a.h.Gif) {
                    com.fyber.inneractive.sdk.player.b.c cVar2 = this.h;
                    if (cVar2.a != null) {
                        WebSettings settings = cVar2.a.e().getSettings();
                        if (Build.VERSION.SDK_INT >= 17) {
                            settings.setMediaPlaybackRequiresUserGesture(false);
                        }
                        settings.setLoadWithOverviewMode(true);
                        settings.setUseWideViewPort(true);
                    }
                    com.fyber.inneractive.sdk.player.b.c cVar3 = this.h;
                    if (cVar3.a != null) {
                        cVar3.a.a = false;
                    }
                    String strReplace2 = com.fyber.inneractive.sdk.util.l.d("fyb_static_endcard_tmpl.html").replace("$__IMGSRC__$", bVar.e);
                    if (bVar.f != null) {
                        strReplace = strReplace2.replace("$__IMGHREF__$", bVar.f.replace("\"", "\\\""));
                    } else {
                        str = strReplace2;
                    }
                } else {
                    str = str2;
                }
                if (cVar.a != null) {
                    cVar.a.setAutoplayMRAIDVideos(cVar.b.isFullscreenUnit());
                    cVar.a.setCenteringTagsRequired(false);
                    cVar.a.a(com.fyber.inneractive.sdk.config.a.b(), str, e.a(cVar.b, cVar.c), e.a(cVar.b), bVar2, 10000L);
                    return;
                }
                bVar2.a(InneractiveErrorCode.UNSPECIFIED);
            }
            str = strReplace;
            if (cVar.a != null) {
                cVar.a.setAutoplayMRAIDVideos(cVar.b.isFullscreenUnit());
                cVar.a.setCenteringTagsRequired(false);
                cVar.a.a(com.fyber.inneractive.sdk.config.a.b(), str, e.a(cVar.b, cVar.c), e.a(cVar.b), bVar2, 10000L);
                return;
            }
            bVar2.a(InneractiveErrorCode.UNSPECIFIED);
        }
    }

    final void b(final com.fyber.inneractive.sdk.g.a.b bVar) {
        b();
        IAlog.a(IAlog.b, "%s: %s", "COMPANION_TYPE", bVar.a.name());
        this.p++;
        ImageView imageView = new ImageView(this.q);
        this.g = imageView;
        imageView.setId(R.id.inneractive_vast_endcard_static);
        this.g.setContentDescription("inneractive_vast_endcard_static");
        this.j = new ag(new com.fyber.inneractive.sdk.h.r<ag.a>() { // from class: com.fyber.inneractive.sdk.d.d.2
            @Override // com.fyber.inneractive.sdk.h.r
            public final /* synthetic */ void a(ag.a aVar, Exception exc, boolean z) {
                ag.a aVar2 = aVar;
                if (exc == null && aVar2 != null && aVar2.b == null) {
                    if (aVar2.a == null || d.this.g == null) {
                        return;
                    }
                    ((ImageView) d.this.g).setImageBitmap(aVar2.a);
                    d.this.f = true;
                    return;
                }
                IAlog.b("%s Fetching companion image failed!", IAlog.a(d.this));
                if ((aVar2 != null && (aVar2.b == null || (!(exc instanceof com.fyber.inneractive.sdk.h.b) && !(exc instanceof UnknownHostException)))) || d.this.p > d.this.a) {
                    com.fyber.inneractive.sdk.h.n.a aVar3 = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.l.VAST_COMPANION_FAILED_LOADING, d.this.b, d.this.c);
                    com.fyber.inneractive.sdk.h.n.b bVarA = new com.fyber.inneractive.sdk.h.n.b().a("companion_data", bVar.a());
                    if (aVar2 != null && !TextUtils.isEmpty(aVar2.b)) {
                        bVarA.a(IronSourceConstants.EVENTS_ERROR_REASON, aVar2.b);
                    }
                    aVar3.a(bVarA);
                    aVar3.b(null);
                    d.this.a();
                    return;
                }
                IAlog.b("%sloadStaticCompanion retry", IAlog.a(this));
                d.this.b(bVar);
            }
        }, bVar.e);
        IAConfigManager.h().a(this.j);
    }
}
