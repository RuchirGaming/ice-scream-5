package com.fyber.inneractive.sdk.e;

import com.fyber.inneractive.sdk.config.a.s;
import com.fyber.inneractive.sdk.d.g;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.j.e;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.e.a$a, reason: collision with other inner class name */
    public interface InterfaceC0090a {
        void a();

        void a(InneractiveInfrastructureError inneractiveInfrastructureError);
    }

    void a(InneractiveAdRequest inneractiveAdRequest, e eVar, s sVar, InterfaceC0090a interfaceC0090a);

    void a(e eVar, s sVar, boolean z, InterfaceC0090a interfaceC0090a);

    void e();

    g f();
}
