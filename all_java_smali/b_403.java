package com.fyber.inneractive.sdk.d;

import com.fyber.inneractive.sdk.config.u;
import com.fyber.inneractive.sdk.d.g;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveError;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.j.e;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.tapjoy.TJAdUnitConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class b<Response extends com.fyber.inneractive.sdk.j.e, Content extends g> implements com.fyber.inneractive.sdk.e.a {
    protected InneractiveAdRequest a;
    protected Response b;
    protected Content c;
    protected u d;
    protected com.fyber.inneractive.sdk.config.a.s e;
    protected boolean f = false;
    private com.fyber.inneractive.sdk.e.a.InterfaceC0090a g;

    public abstract void a();

    public abstract String b();

    @Override // com.fyber.inneractive.sdk.e.a
    public void e() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.g = null;
        this.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fyber.inneractive.sdk.e.a
    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.j.e eVar, com.fyber.inneractive.sdk.config.a.s sVar, com.fyber.inneractive.sdk.e.a.InterfaceC0090a interfaceC0090a) {
        this.a = inneractiveAdRequest;
        this.b = eVar;
        this.g = interfaceC0090a;
        this.e = sVar;
        if (inneractiveAdRequest == null) {
            this.d = com.fyber.inneractive.sdk.config.a.a(eVar.p);
        }
        a();
    }

    @Override // com.fyber.inneractive.sdk.e.a
    public final void a(com.fyber.inneractive.sdk.j.e eVar, com.fyber.inneractive.sdk.config.a.s sVar, boolean z, com.fyber.inneractive.sdk.e.a.InterfaceC0090a interfaceC0090a) {
        this.f = z;
        a((InneractiveAdRequest) null, eVar, sVar, interfaceC0090a);
    }

    @Override // com.fyber.inneractive.sdk.e.a
    public final Content f() {
        return this.c;
    }

    protected final u g() {
        InneractiveAdRequest inneractiveAdRequest = this.a;
        return inneractiveAdRequest == null ? this.d : inneractiveAdRequest.getSelectedUnitConfig();
    }

    protected final void a(InneractiveError inneractiveError) {
        new a(this.b, this.a, b(), this.e.b()).a(inneractiveError);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h() {
        if (this.a != null) {
            com.fyber.inneractive.sdk.f.c.a().a(this.a.d).e();
        }
        com.fyber.inneractive.sdk.e.a.InterfaceC0090a interfaceC0090a = this.g;
        if (interfaceC0090a != null) {
            interfaceC0090a.a();
        }
    }

    protected final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        Content content;
        if (this.g != null) {
            InneractiveAdRequest inneractiveAdRequest = this.a;
            Response response = this.b;
            if (inneractiveInfrastructureError.getErrorCode().getMetricable() == InneractiveErrorCode.Metricable.INCLUDED_IN_FAILED_METRICS && ((content = this.c) == null || content.f() || this.c.isVideoAd())) {
                IAlog.b("Firing Event 801 - AdLoadFailed - errorCode - %s", inneractiveInfrastructureError.getErrorCode());
                String string = inneractiveInfrastructureError.getCause() != null ? Arrays.toString(inneractiveInfrastructureError.getCause().getStackTrace()) : com.fyber.inneractive.sdk.util.q.a();
                com.fyber.inneractive.sdk.config.a.s sVar = this.e;
                com.fyber.inneractive.sdk.h.n.a aVar = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.l.IA_AD_LOAD_FAILED, inneractiveAdRequest, response, sVar == null ? null : sVar.b());
                aVar.a(new com.fyber.inneractive.sdk.h.n.b().a(TJAdUnitConstants.String.MESSAGE, inneractiveInfrastructureError.getErrorCode().toString()).a(InMobiNetworkValues.DESCRIPTION, string).a("extra_description", inneractiveInfrastructureError.description()));
                aVar.b(null);
            }
            this.g.a(inneractiveInfrastructureError);
        }
    }
}
