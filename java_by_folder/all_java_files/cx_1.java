package com.tapjoy.internal;

import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cx extends cn {
    private static final Pattern i = Pattern.compile("^[a-zA-Z0-9 ]+$");
    public final co a;
    public dt c;
    public boolean g;
    public boolean h;
    private final cp j;
    private dr k;
    public final List<de> b = new ArrayList();
    public boolean d = false;
    public boolean e = false;
    public final String f = UUID.randomUUID().toString();

    private void b(View view) {
        this.k = new dr(view);
    }

    public final View c() {
        return (View) this.k.get();
    }

    public final boolean d() {
        return this.d && !this.e;
    }

    public cx(co coVar, cp cpVar) {
        this.a = coVar;
        this.j = cpVar;
        b(null);
        if (cpVar.h == cq.HTML || cpVar.h == cq.JAVASCRIPT) {
            this.c = new du(cpVar.b);
        } else {
            this.c = new dv(Collections.unmodifiableMap(cpVar.d), cpVar.e);
        }
        this.c.a();
        dc.a().a.add(this);
        dt dtVar = this.c;
        dg dgVarA = dg.a();
        WebView webViewC = dtVar.c();
        JSONObject jSONObject = new JSONObject();
        dn.a(jSONObject, "impressionOwner", coVar.a);
        dn.a(jSONObject, "mediaEventsOwner", coVar.b);
        dn.a(jSONObject, "creativeType", coVar.d);
        dn.a(jSONObject, "impressionType", coVar.e);
        dn.a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(coVar.c));
        dgVarA.a(webViewC, "init", jSONObject);
    }

    @Override // com.tapjoy.internal.cn
    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        dc dcVarA = dc.a();
        boolean zB = dcVarA.b();
        dcVarA.b.add(this);
        if (!zB) {
            dh dhVarA = dh.a();
            dd.a().c = dhVarA;
            dd ddVarA = dd.a();
            ddVarA.a = true;
            ddVarA.b = false;
            ddVarA.b();
            dw.a();
            dw.b();
            ck ckVar = dhVarA.b;
            ckVar.b = ckVar.a();
            ckVar.b();
            ckVar.a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, ckVar);
        }
        this.c.a(dh.a().a);
        this.c.a(this, this.j);
    }

    @Override // com.tapjoy.internal.cn
    public final void a(View view) {
        if (this.e) {
            return;
        }
        dp.a(view, "AdView is null");
        if (c() == view) {
            return;
        }
        b(view);
        this.c.d();
        Collection<cx> collectionUnmodifiableCollection = Collections.unmodifiableCollection(dc.a().a);
        if (collectionUnmodifiableCollection == null || collectionUnmodifiableCollection.isEmpty()) {
            return;
        }
        for (cx cxVar : collectionUnmodifiableCollection) {
            if (cxVar != this && cxVar.c() == view) {
                cxVar.k.clear();
            }
        }
    }

    @Override // com.tapjoy.internal.cn
    public final void b() {
        if (this.e) {
            return;
        }
        this.k.clear();
        if (!this.e) {
            this.b.clear();
        }
        this.e = true;
        dg.a().a(this.c.c(), "finishSession", new Object[0]);
        dc dcVarA = dc.a();
        boolean zB = dcVarA.b();
        dcVarA.a.remove(this);
        dcVarA.b.remove(this);
        if (zB && !dcVarA.b()) {
            dh dhVarA = dh.a();
            final dw dwVarA = dw.a();
            dw.c();
            dwVarA.b.clear();
            dw.a.post(new Runnable() { // from class: com.tapjoy.internal.dw.1
                @Override // java.lang.Runnable
                public final void run() {
                    dw.this.h.b();
                }
            });
            dd ddVarA = dd.a();
            ddVarA.a = false;
            ddVarA.b = false;
            ddVarA.c = null;
            ck ckVar = dhVarA.b;
            ckVar.a.getContentResolver().unregisterContentObserver(ckVar);
        }
        this.c.b();
        this.c = null;
    }
}
