package com.fyber.inneractive.sdk.d;

import android.content.Context;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.y;
import com.fyber.inneractive.sdk.d.g;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdRenderer;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener;
import com.fyber.inneractive.sdk.h.ae;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.ab;
import com.fyber.inneractive.sdk.util.aj;
import com.fyber.inneractive.sdk.util.u;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class h<AdContent extends g, EventsListener extends InneractiveUnitController.EventsListener> implements InneractiveInternalBrowserActivity.InternalBrowserListener, InneractiveAdRenderer {
    protected InneractiveAdSpot a;
    protected AdContent b;
    protected EventsListener c;
    private Runnable j;
    boolean d = false;
    protected boolean e = false;
    protected boolean f = false;
    private boolean h = false;
    private boolean i = false;
    protected boolean g = true;

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public boolean canRefreshAd() {
        return true;
    }

    public boolean l_() {
        return false;
    }

    public int o() {
        return -1;
    }

    public int p() {
        return -1;
    }

    static /* synthetic */ boolean a(h hVar) {
        hVar.g = true;
        return true;
    }

    static /* synthetic */ Runnable b(h hVar) {
        hVar.j = null;
        return null;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public void initialize(InneractiveAdSpot inneractiveAdSpot) {
        this.a = inneractiveAdSpot;
        this.b = (AdContent) inneractiveAdSpot.getAdContent();
        this.c = (EventsListener) inneractiveAdSpot.getSelectedUnitController().getEventsListener();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0294  */
    /* JADX WARN: Code duplicated, block: B:101:0x0297  */
    /* JADX WARN: Code duplicated, block: B:104:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:20:0x007e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:24:0x008a  */
    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:26:0x0093, B:28:0x0097, B:30:0x00b8, B:34:0x00c3, B:37:0x00d1, B:29:0x009d), top: B:107:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x009d A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:26:0x0093, B:28:0x0097, B:30:0x00b8, B:34:0x00c3, B:37:0x00d1, B:29:0x009d), top: B:107:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:45:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x0155  */
    /* JADX WARN: Code duplicated, block: B:53:0x0158  */
    /* JADX WARN: Code duplicated, block: B:56:0x0163  */
    /* JADX WARN: Code duplicated, block: B:58:0x0169  */
    /* JADX WARN: Code duplicated, block: B:59:0x016b  */
    /* JADX WARN: Code duplicated, block: B:63:0x017a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0183  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x0203  */
    /* JADX WARN: Code duplicated, block: B:80:0x0216  */
    /* JADX WARN: Code duplicated, block: B:84:0x0237  */
    /* JADX WARN: Code duplicated, block: B:86:0x0242  */
    /* JADX WARN: Code duplicated, block: B:87:0x0247  */
    /* JADX WARN: Code duplicated, block: B:89:0x024b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0258  */
    /* JADX WARN: Code duplicated, block: B:94:0x0260  */
    /* JADX WARN: Code duplicated, block: B:96:0x026b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0276  */
    protected final u.a a(Context context, String str, aj ajVar) {
        String str2;
        boolean z;
        u.a aVarA;
        u.c cVar;
        AdContent adcontent;
        com.fyber.inneractive.sdk.j.e eVarE;
        InneractiveAdRequest inneractiveAdRequestG;
        String str3;
        com.fyber.inneractive.sdk.h.n.a aVar;
        com.fyber.inneractive.sdk.h.n.b bVar;
        boolean z2;
        boolean zA;
        int iO;
        float f;
        boolean zA2;
        int iP;
        String str4;
        com.fyber.inneractive.sdk.h.l lVar;
        String message;
        com.fyber.inneractive.sdk.h.n.a aVar2;
        String str5;
        if (!this.g) {
            IAlog.b("InneractiveAdRendererImpl: openClickThroughUrl - external/browser is already opened", new Object[0]);
            return new u.a(u.c.FAILED, new Exception("external/browser is already open"), "none");
        }
        k();
        if (TextUtils.isEmpty(str)) {
            IAlog.b("InneractiveAdRendererImpl: openClickThroughUrl - is empty", new Object[0]);
            return new u.a(u.c.FAILED, new Exception("empty url"), "none");
        }
        String strE = u.e(str);
        if (TextUtils.isEmpty(strE)) {
            str2 = str;
            if (!str2.contains("FYBER_OPEN_BROWSER")) {
                z = true;
            }
            aVarA = u.a(context, str2, z, u.d.b);
            IAlog.a(IAlog.b, "%s EVENT_CLICK %s %s", "VAST_EVENT", aVarA, str2);
            if (aVarA.a == u.c.FAILED) {
                lVar = com.fyber.inneractive.sdk.h.l.CLICK_PARSING_FAILURE;
                if (!this.e) {
                    this.e = true;
                    if (aVarA.b == null) {
                        message = "null-exception!";
                    } else {
                        message = aVarA.b.getMessage();
                    }
                    try {
                        if (this.b == null) {
                            aVar2 = new com.fyber.inneractive.sdk.h.n.a(lVar);
                        } else {
                            aVar2 = new com.fyber.inneractive.sdk.h.n.a(lVar, this.b.g(), this.b.e(), this.b.i().b());
                        }
                        com.fyber.inneractive.sdk.h.n.b bVar2 = new com.fyber.inneractive.sdk.h.n.b();
                        if (str2 == null) {
                            str5 = "null";
                        } else {
                            str5 = str2;
                        }
                        com.fyber.inneractive.sdk.h.n.b bVarA = bVar2.a("url", str5);
                        if (TextUtils.isEmpty(message)) {
                            message = "empty";
                        }
                        aVar2.a(bVarA.a(TJAdUnitConstants.String.MESSAGE, message).a("ctx_name", aVarA.c));
                        aVar2.b(null);
                    } catch (Throwable unused) {
                    }
                }
                IAlog.b("InneractiveAdRendererImpl: openClickThroughUrl - failed opening URL %s", str2);
                return aVarA;
            }
            if (!this.i) {
                this.i = true;
                if (this.b == null) {
                    IAlog.b("InneractiveAdRendererImpl: no ad content?", new Object[0]);
                    aVar = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.m.FYBER_SUCCESS_CLICK);
                } else {
                    IAlog.b("InneractiveAdRendererImpl: ad content exists!", new Object[0]);
                    aVar = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.m.FYBER_SUCCESS_CLICK, this.b.g(), this.b.e(), this.b.i().b());
                }
                bVar = new com.fyber.inneractive.sdk.h.n.b();
                bVar.a("url", str2).a("opened_from", aVarA.a.toString()).a("opened_by", "renderer");
                if (ajVar.a > 0.0f || ajVar.b <= 0.0f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    zA = a();
                    iO = o();
                    if (!zA) {
                        iO = com.fyber.inneractive.sdk.util.l.b(iO);
                    }
                    if (iO == 0) {
                        f = 0.0f;
                    } else {
                        f = ajVar.a / iO;
                    }
                    zA2 = a();
                    iP = p();
                    if (!zA2) {
                        iP = com.fyber.inneractive.sdk.util.l.b(iP);
                    }
                    int i = iP;
                    float f2 = i != 0 ? ajVar.b / i : 0.0f;
                    IAlog.b("Point location -  x - %.2f , y- %.2f", Float.valueOf(f), Float.valueOf(f2));
                    a();
                    com.fyber.inneractive.sdk.h.n.b bVarA2 = bVar.a("td_x", String.format(Locale.ENGLISH, "%.2f", Float.valueOf(f)));
                    a();
                    bVarA2.a("td_y", String.format(Locale.ENGLISH, "%.2f", Float.valueOf(f2)));
                    if (a()) {
                        if (com.fyber.inneractive.sdk.util.l.s() == 1) {
                            str4 = TtmlNode.TAG_P;
                        } else {
                            str4 = "l";
                        }
                        bVar.a("o", str4);
                    } else {
                        bVar.a("b_w", Integer.valueOf(o()));
                        bVar.a("b_h", Integer.valueOf(p()));
                    }
                }
                aVar.a(bVar);
                aVar.b(null);
            }
            if (context != null) {
                IAlog.b("%sBlocking clicks until grace has ended", IAlog.a(this));
                this.g = false;
                if (this.j != null) {
                    com.fyber.inneractive.sdk.util.m.a().removeCallbacks(this.j);
                }
                this.j = new Runnable() { // from class: com.fyber.inneractive.sdk.d.h.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        IAlog.b("%sRe-enabling clicks, grace period has passed", IAlog.a(h.this));
                        h.a(h.this);
                        h.b(h.this);
                    }
                };
                com.fyber.inneractive.sdk.util.m.a().postDelayed(this.j, 1500L);
            }
            cVar = aVarA.a;
            if (cVar == u.c.OPEN_IN_EXTERNAL_APPLICATION) {
                IAlog.b("InneractiveAdRendererImpl: handleOpenResult - opened in external application", new Object[0]);
                if (this.c != null) {
                    l();
                }
            } else if (cVar == u.c.OPENED_IN_INTERNAL_BROWSER) {
                IAlog.b("InneractiveAdRendererImpl: handleOpenResult - opened in internal browser", new Object[0]);
                this.d = true;
                InneractiveInternalBrowserActivity.setInternalBrowserListener(this);
            } else if (cVar != u.c.OPEN_IN_EXTERNAL_BROWSER || cVar == u.c.OPENED_USING_CHROME_NAVIGATE) {
                IAlog.b("InneractiveAdRendererImpl: handleOpenResult - opened in external browser", new Object[0]);
                adcontent = this.b;
                if (adcontent != null) {
                    eVarE = adcontent.e();
                    inneractiveAdRequestG = this.b.g();
                } else {
                    eVarE = null;
                    inneractiveAdRequestG = null;
                }
                com.fyber.inneractive.sdk.h.n.a aVarA2 = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.m.EXTERNAL_BROWSER_OPENED, inneractiveAdRequestG, eVarE).a("url", str2);
                Object[] objArr = new Object[3];
                objArr[0] = "fallback";
                if (cVar == u.c.OPENED_USING_CHROME_NAVIGATE) {
                    str3 = "chrome";
                } else {
                    str3 = "na";
                }
                objArr[1] = str3;
                objArr[2] = this.b.i().b();
                aVarA2.a(objArr).b(null);
                if (this.c != null) {
                    l();
                }
            }
            return aVarA;
        }
        str2 = strE;
        z = false;
        aVarA = u.a(context, str2, z, u.d.b);
        IAlog.a(IAlog.b, "%s EVENT_CLICK %s %s", "VAST_EVENT", aVarA, str2);
        if (aVarA.a == u.c.FAILED) {
            lVar = com.fyber.inneractive.sdk.h.l.CLICK_PARSING_FAILURE;
            if (!this.e) {
                this.e = true;
                if (aVarA.b == null) {
                    message = "null-exception!";
                } else {
                    message = aVarA.b.getMessage();
                }
                if (this.b == null) {
                    aVar2 = new com.fyber.inneractive.sdk.h.n.a(lVar);
                } else {
                    aVar2 = new com.fyber.inneractive.sdk.h.n.a(lVar, this.b.g(), this.b.e(), this.b.i().b());
                }
                com.fyber.inneractive.sdk.h.n.b bVar3 = new com.fyber.inneractive.sdk.h.n.b();
                if (str2 == null) {
                    str5 = "null";
                } else {
                    str5 = str2;
                }
                com.fyber.inneractive.sdk.h.n.b bVarA3 = bVar3.a("url", str5);
                if (TextUtils.isEmpty(message)) {
                    message = "empty";
                }
                aVar2.a(bVarA3.a(TJAdUnitConstants.String.MESSAGE, message).a("ctx_name", aVarA.c));
                aVar2.b(null);
            }
            IAlog.b("InneractiveAdRendererImpl: openClickThroughUrl - failed opening URL %s", str2);
            return aVarA;
        }
        if (!this.i) {
            this.i = true;
            if (this.b == null) {
                IAlog.b("InneractiveAdRendererImpl: no ad content?", new Object[0]);
                aVar = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.m.FYBER_SUCCESS_CLICK);
            } else {
                IAlog.b("InneractiveAdRendererImpl: ad content exists!", new Object[0]);
                aVar = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.m.FYBER_SUCCESS_CLICK, this.b.g(), this.b.e(), this.b.i().b());
            }
            bVar = new com.fyber.inneractive.sdk.h.n.b();
            bVar.a("url", str2).a("opened_from", aVarA.a.toString()).a("opened_by", "renderer");
            if (ajVar.a > 0.0f) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (z2) {
                zA = a();
                iO = o();
                if (!zA) {
                    iO = com.fyber.inneractive.sdk.util.l.b(iO);
                }
                if (iO == 0) {
                    f = 0.0f;
                } else {
                    f = ajVar.a / iO;
                }
                zA2 = a();
                iP = p();
                if (!zA2) {
                    iP = com.fyber.inneractive.sdk.util.l.b(iP);
                }
                int i2 = iP;
                if (i2 != 0) {
                }
                IAlog.b("Point location -  x - %.2f , y- %.2f", Float.valueOf(f), Float.valueOf(f2));
                a();
                com.fyber.inneractive.sdk.h.n.b bVarA4 = bVar.a("td_x", String.format(Locale.ENGLISH, "%.2f", Float.valueOf(f)));
                a();
                bVarA4.a("td_y", String.format(Locale.ENGLISH, "%.2f", Float.valueOf(f2)));
                if (a()) {
                    if (com.fyber.inneractive.sdk.util.l.s() == 1) {
                        str4 = TtmlNode.TAG_P;
                    } else {
                        str4 = "l";
                    }
                    bVar.a("o", str4);
                } else {
                    bVar.a("b_w", Integer.valueOf(o()));
                    bVar.a("b_h", Integer.valueOf(p()));
                }
            }
            aVar.a(bVar);
            aVar.b(null);
        }
        if (context != null) {
            IAlog.b("%sBlocking clicks until grace has ended", IAlog.a(this));
            this.g = false;
            if (this.j != null) {
                com.fyber.inneractive.sdk.util.m.a().removeCallbacks(this.j);
            }
            this.j = new Runnable() { // from class: com.fyber.inneractive.sdk.d.h.1
                @Override // java.lang.Runnable
                public final void run() {
                    IAlog.b("%sRe-enabling clicks, grace period has passed", IAlog.a(h.this));
                    h.a(h.this);
                    h.b(h.this);
                }
            };
            com.fyber.inneractive.sdk.util.m.a().postDelayed(this.j, 1500L);
        }
        cVar = aVarA.a;
        if (cVar == u.c.OPEN_IN_EXTERNAL_APPLICATION) {
            IAlog.b("InneractiveAdRendererImpl: handleOpenResult - opened in external application", new Object[0]);
            if (this.c != null) {
                l();
            }
        } else if (cVar == u.c.OPENED_IN_INTERNAL_BROWSER) {
            IAlog.b("InneractiveAdRendererImpl: handleOpenResult - opened in internal browser", new Object[0]);
            this.d = true;
            InneractiveInternalBrowserActivity.setInternalBrowserListener(this);
        } else if (cVar != u.c.OPEN_IN_EXTERNAL_BROWSER) {
            IAlog.b("InneractiveAdRendererImpl: handleOpenResult - opened in external browser", new Object[0]);
            adcontent = this.b;
            if (adcontent != null) {
                eVarE = adcontent.e();
                inneractiveAdRequestG = this.b.g();
            } else {
                eVarE = null;
                inneractiveAdRequestG = null;
            }
            com.fyber.inneractive.sdk.h.n.a aVarA3 = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.m.EXTERNAL_BROWSER_OPENED, inneractiveAdRequestG, eVarE).a("url", str2);
            Object[] objArr2 = new Object[3];
            objArr2[0] = "fallback";
            if (cVar == u.c.OPENED_USING_CHROME_NAVIGATE) {
                str3 = "chrome";
            } else {
                str3 = "na";
            }
            objArr2[1] = str3;
            objArr2[2] = this.b.i().b();
            aVarA3.a(objArr2).b(null);
            if (this.c != null) {
                l();
            }
        } else {
            IAlog.b("InneractiveAdRendererImpl: handleOpenResult - opened in external browser", new Object[0]);
            adcontent = this.b;
            if (adcontent != null) {
                eVarE = adcontent.e();
                inneractiveAdRequestG = this.b.g();
            } else {
                eVarE = null;
                inneractiveAdRequestG = null;
            }
            com.fyber.inneractive.sdk.h.n.a aVarA4 = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.m.EXTERNAL_BROWSER_OPENED, inneractiveAdRequestG, eVarE).a("url", str2);
            Object[] objArr3 = new Object[3];
            objArr3[0] = "fallback";
            if (cVar == u.c.OPENED_USING_CHROME_NAVIGATE) {
                str3 = "chrome";
            } else {
                str3 = "na";
            }
            objArr3[1] = str3;
            objArr3[2] = this.b.i().b();
            aVarA4.a(objArr3).b(null);
            if (this.c != null) {
                l();
            }
        }
        return aVarA;
    }

    @Override // com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity.InternalBrowserListener
    public void onApplicationInBackground() {
        l();
        a_();
    }

    protected final void a_() {
        this.i = false;
        this.h = false;
    }

    @Override // com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity.InternalBrowserListener
    public void onInternalBrowserDismissed() {
        IAlog.b("onInternalBrowserDismissed callback called", new Object[0]);
        if (this.d) {
            this.d = false;
            InneractiveInternalBrowserActivity.setInternalBrowserListener(null);
        }
        if (this.c != null) {
            IAlog.b("%sCalling external interface onAdWillCloseInternalBrowser", IAlog.a(this));
            this.c.onAdWillCloseInternalBrowser(this.a);
        }
        a_();
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public void destroy() {
        if (this.d) {
            InneractiveInternalBrowserActivity.setInternalBrowserListener(null);
            this.d = false;
        }
        if (this.j != null) {
            com.fyber.inneractive.sdk.util.m.a().removeCallbacks(this.j);
            this.j = null;
        }
        this.b = null;
        this.c = null;
        this.a = null;
    }

    protected final void b_() {
        com.fyber.inneractive.sdk.j.e eVarE;
        if (this.f || this.c == null) {
            return;
        }
        IAlog.b("%sCalling external interface onAdImpression", IAlog.a(this));
        this.c.onAdImpression(this.a);
        AdContent adcontent = this.b;
        if (adcontent != null && (eVarE = adcontent.e()) != null) {
            y yVarN = IAConfigManager.n();
            if (yVarN != null) {
                UnitDisplayType unitDisplayType = eVarE.r;
                yVarN.a(unitDisplayType, "LAST_DOMAIN_SHOWED", eVarE.c());
                yVarN.a(unitDisplayType, "LAST_APP_BUNDLE_ID", eVarE.C);
                if (unitDisplayType != UnitDisplayType.REWARDED && eVarE.v != null && eVarE.v.getVideo() != null && eVarE.v.getVideo().isSkippable()) {
                    yVarN.a(unitDisplayType, "LAST_VAST_SKIPED");
                }
                yVarN.a(unitDisplayType, "LAST_VAST_CLICKED_TYPE", "LAST_CLICKED");
            }
            ab abVarM = IAConfigManager.m();
            com.fyber.inneractive.sdk.config.u uVarH = this.b.h();
            ImpressionData impressionData = eVarE.v;
            if (uVarH != null && abVarM.a != null) {
                abVarM.a.onImpression(uVarH.b(), uVarH.a(), impressionData);
            }
            EventsListener eventslistener = this.c;
            if (eventslistener instanceof InneractiveFullscreenAdEventsListenerWithImpressionData) {
                ((InneractiveFullscreenAdEventsListenerWithImpressionData) eventslistener).onAdImpression(this.a, eVarE.v);
            } else if (eventslistener instanceof InneractiveAdViewEventsListenerWithImpressionData) {
                ((InneractiveAdViewEventsListenerWithImpressionData) eventslistener).onAdImpression(this.a, eVarE.v);
            }
        }
        this.f = true;
    }

    protected void k() {
        com.fyber.inneractive.sdk.j.e eVarE;
        if (this.c != null) {
            IAlog.b("%sCalling external interface onAdClicked", IAlog.a(this));
            this.c.onAdClicked(this.a);
        }
        AdContent adcontent = this.b;
        if (adcontent == null || (eVarE = adcontent.e()) == null) {
            return;
        }
        IAConfigManager.n().a(eVarE.r, "LAST_CLICKED", "1");
    }

    public final void l() {
        if (this.c != null) {
            IAlog.b("%sCalling external interface onAdWillOpenExternalApp", IAlog.a(this));
            this.c.onAdWillOpenExternalApp(this.a);
        }
        a_();
    }

    public final void a(String str) {
        if (this.h) {
            return;
        }
        this.h = true;
        com.fyber.inneractive.sdk.h.m mVar = com.fyber.inneractive.sdk.h.m.VAST_EVENT_COMPANION_CLICKED;
        AdContent adcontent = this.b;
        InneractiveAdRequest inneractiveAdRequestG = adcontent != null ? adcontent.g() : null;
        AdContent adcontent2 = this.b;
        com.fyber.inneractive.sdk.j.e eVarE = adcontent2 != null ? adcontent2.e() : null;
        AdContent adcontent3 = this.b;
        com.fyber.inneractive.sdk.h.n.a aVar = new com.fyber.inneractive.sdk.h.n.a(mVar, inneractiveAdRequestG, eVarE, adcontent3 != null ? adcontent3.i().b() : null);
        com.fyber.inneractive.sdk.h.n.b bVar = new com.fyber.inneractive.sdk.h.n.b();
        if (str == null) {
            str = "na";
        }
        aVar.a(bVar.a("mime", str));
        aVar.b(null);
    }

    protected final void k_() {
        AdContent adcontent = this.b;
        if (adcontent == null || adcontent.e() == null) {
            return;
        }
        String str = this.b.e().t;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IAlog.a("%sfiring rewarded completion!", IAlog.a(this));
        IAlog.a(IAlog.b, "AD_REWARDED_COMPLETION", new Object[0]);
        b(str);
    }

    public final void b(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        IAConfigManager.h().a(new ae(new com.fyber.inneractive.sdk.h.r<String>() { // from class: com.fyber.inneractive.sdk.d.h.2
            @Override // com.fyber.inneractive.sdk.h.r
            public final /* synthetic */ void a(String str2, Exception exc, boolean z) {
                String str3 = str2;
                IAlog.a(IAlog.b, "Hit Request - %s", str);
                IAlog.b("Hit Request: Hitting URL finished: %s", str);
                if (exc == null) {
                    IAlog.b("Hit Request: Hitting URL response code: %s", str3);
                } else {
                    IAlog.b("Hit Request: Hitting URL failed: %s", exc);
                }
                IAlog.b("Hit Request: Url hit took %s millis", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }, str));
    }

    public final void a(InneractiveUnitController.AdDisplayError adDisplayError) {
        String simpleName = adDisplayError.getClass().getSimpleName();
        String message = adDisplayError.getMessage();
        AdContent adcontent = this.b;
        InneractiveAdRequest inneractiveAdRequest = adcontent != null ? adcontent.f : null;
        AdContent adcontent2 = this.b;
        com.fyber.inneractive.sdk.h.o.a(simpleName, message, inneractiveAdRequest, adcontent2 != null ? adcontent2.e() : null);
        if (this.c != null) {
            IAlog.b("%sCalling external interface onAdEnteredErrorState: %s", IAlog.a(this), adDisplayError.getMessage());
            this.c.onAdEnteredErrorState(this.a, adDisplayError);
        }
    }

    protected static void a(int i, com.fyber.inneractive.sdk.a.a.a.b bVar) {
        IAConfigManager.n().a(bVar, i);
    }

    private boolean a() {
        AdContent adcontent = this.b;
        if (adcontent != null) {
            return adcontent.f();
        }
        return true;
    }

    public final void a(com.fyber.inneractive.sdk.j.e eVar) {
        String str = eVar.n;
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        IAlog.a("%sfiring impression!", IAlog.a(this));
        IAlog.a(IAlog.b, "AD_IMPRESSION", new Object[0]);
        b(str);
    }
}
