package com.yandex.metrica.impl.ob;

import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.la, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1632la {
    private boolean a;
    private DeferredDeeplinkListener b;
    private DeferredDeeplinkParametersListener c;
    private C1578ja d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.la$a */
    enum a {
        NOT_A_FIRST_LAUNCH,
        PARSE_ERROR
    }

    public C1632la(boolean z) {
        this.a = z;
    }

    private void b() {
        if (this.a) {
            c(a.NOT_A_FIRST_LAUNCH);
        } else {
            a();
        }
    }

    private void c(a aVar) {
        C1578ja c1578ja = this.d;
        String str = c1578ja == null ? null : c1578ja.c;
        a(aVar, str);
        b(aVar, str);
    }

    void a(C1578ja c1578ja) {
        this.d = c1578ja;
        a();
    }

    public void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.c = deferredDeeplinkParametersListener;
        b();
    }

    private void b(a aVar, String str) {
        DeferredDeeplinkParametersListener deferredDeeplinkParametersListener = this.c;
        if (deferredDeeplinkParametersListener != null) {
            deferredDeeplinkParametersListener.onError(b(aVar), str);
            this.c = null;
        }
    }

    public void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        this.b = deferredDeeplinkListener;
        b();
    }

    private void a() {
        C1578ja c1578ja = this.d;
        if (c1578ja != null) {
            String str = c1578ja.b;
            if (str != null) {
                a(str);
                if (!C1818sd.c(this.d.a)) {
                    a(this.d.a);
                    return;
                } else {
                    b(a.PARSE_ERROR, this.d.c);
                    return;
                }
            }
            if (c1578ja.c != null) {
                c(a.PARSE_ERROR);
            }
        }
    }

    private DeferredDeeplinkParametersListener.Error b(a aVar) {
        if (C1605ka.a[aVar.ordinal()] != 1) {
            return DeferredDeeplinkParametersListener.Error.PARSE_ERROR;
        }
        return DeferredDeeplinkParametersListener.Error.NOT_A_FIRST_LAUNCH;
    }

    private void a(String str) {
        DeferredDeeplinkListener deferredDeeplinkListener = this.b;
        if (deferredDeeplinkListener != null) {
            deferredDeeplinkListener.onDeeplinkLoaded(str);
            this.b = null;
        }
    }

    private void a(Map<String, String> map) {
        DeferredDeeplinkParametersListener deferredDeeplinkParametersListener = this.c;
        if (deferredDeeplinkParametersListener != null) {
            deferredDeeplinkParametersListener.onParametersLoaded(map);
            this.c = null;
        }
    }

    private void a(a aVar, String str) {
        DeferredDeeplinkListener deferredDeeplinkListener = this.b;
        if (deferredDeeplinkListener != null) {
            deferredDeeplinkListener.onError(a(aVar), str);
            this.b = null;
        }
    }

    private DeferredDeeplinkListener.Error a(a aVar) {
        if (C1605ka.a[aVar.ordinal()] != 1) {
            return DeferredDeeplinkListener.Error.PARSE_ERROR;
        }
        return DeferredDeeplinkListener.Error.NOT_A_FIRST_LAUNCH;
    }
}
