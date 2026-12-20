package com.tapjoy;

import com.tapjoy.internal.au;
import com.tapjoy.internal.gn;
import com.tapjoy.internal.go;
import com.tapjoy.internal.gq;
import com.tapjoy.internal.hb;
import com.tapjoy.internal.hc;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class FiveRocksIntegration {
    private static au<String, TJPlacement> a = new au<>();

    public static void addPlacementCallback(String str, TJPlacement tJPlacement) {
        synchronized (a) {
            a.put(str, tJPlacement);
        }
    }

    public static void a() {
        hb hbVarA = hb.a();
        if (!hbVarA.c) {
            hbVarA.c = true;
        }
        gq gqVar = new gq() { // from class: com.tapjoy.FiveRocksIntegration.1
            @Override // com.tapjoy.internal.gq
            public final void a(String str) {
            }

            @Override // com.tapjoy.internal.gq
            public final void d(String str) {
            }

            @Override // com.tapjoy.internal.gq
            public final void b(String str) {
                TJPlacement tJPlacement;
                synchronized (FiveRocksIntegration.a) {
                    tJPlacement = (TJPlacement) FiveRocksIntegration.a.get(str);
                }
                if (tJPlacement == null || tJPlacement.a == null) {
                    return;
                }
                tJPlacement.a.onContentReady(tJPlacement);
            }

            @Override // com.tapjoy.internal.gq
            public final void c(String str) {
                TJPlacement tJPlacement;
                synchronized (FiveRocksIntegration.a) {
                    tJPlacement = (TJPlacement) FiveRocksIntegration.a.get(str);
                }
                if (tJPlacement == null || tJPlacement.a == null) {
                    return;
                }
                tJPlacement.a.onContentShow(tJPlacement);
            }

            @Override // com.tapjoy.internal.gq
            public final void a(String str, gn gnVar) {
                if (gnVar != null) {
                    gnVar.a(e(str));
                }
            }

            @Override // com.tapjoy.internal.gq
            public final void a(String str, String str2, gn gnVar) {
                TJPlacement tJPlacement;
                if (gnVar != null) {
                    gnVar.a(e(str));
                }
                synchronized (FiveRocksIntegration.a) {
                    tJPlacement = (TJPlacement) FiveRocksIntegration.a.get(str);
                }
                if (tJPlacement != null) {
                    TapjoyConnectCore.viewDidClose(str2);
                    if (tJPlacement.a != null) {
                        tJPlacement.a.onContentDismiss(tJPlacement);
                    }
                }
            }

            private go e(final String str) {
                return new go() { // from class: com.tapjoy.FiveRocksIntegration.1.1
                    @Override // com.tapjoy.internal.go
                    public final void a(final String str2, String str3) {
                        TJPlacement tJPlacement;
                        synchronized (FiveRocksIntegration.a) {
                            tJPlacement = (TJPlacement) FiveRocksIntegration.a.get(str);
                        }
                        if (tJPlacement == null || tJPlacement.a == null) {
                            return;
                        }
                        tJPlacement.a.onPurchaseRequest(tJPlacement, new TJActionRequest() { // from class: com.tapjoy.FiveRocksIntegration.1.1.1
                            @Override // com.tapjoy.TJActionRequest
                            public final void cancelled() {
                            }

                            @Override // com.tapjoy.TJActionRequest
                            public final void completed() {
                            }

                            @Override // com.tapjoy.TJActionRequest
                            public final String getToken() {
                                return null;
                            }

                            @Override // com.tapjoy.TJActionRequest
                            public final String getRequestId() {
                                return str2;
                            }
                        }, str3);
                    }

                    @Override // com.tapjoy.internal.go
                    public final void a(final String str2, String str3, int i, final String str4) {
                        TJPlacement tJPlacement;
                        synchronized (FiveRocksIntegration.a) {
                            tJPlacement = (TJPlacement) FiveRocksIntegration.a.get(str);
                        }
                        if (tJPlacement == null || tJPlacement.a == null) {
                            return;
                        }
                        tJPlacement.a.onRewardRequest(tJPlacement, new TJActionRequest() { // from class: com.tapjoy.FiveRocksIntegration.1.1.2
                            @Override // com.tapjoy.TJActionRequest
                            public final void cancelled() {
                            }

                            @Override // com.tapjoy.TJActionRequest
                            public final void completed() {
                            }

                            @Override // com.tapjoy.TJActionRequest
                            public final String getRequestId() {
                                return str2;
                            }

                            @Override // com.tapjoy.TJActionRequest
                            public final String getToken() {
                                return str4;
                            }
                        }, str3, i);
                    }
                };
            }
        };
        hb.a().o = hc.a(gqVar);
    }
}
