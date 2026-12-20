package com.yandex.metrica.impl.ob;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yf extends AbstractC1343ag<AbstractC1744pg> {
    private final Ug a;
    private final Map<C1789ra.a, Ng<AbstractC1744pg>> b;
    private Kg<AbstractC1744pg> c;
    private Kg<AbstractC1744pg> d;

    public Yf(Qe qe) {
        Ug ug = new Ug(qe);
        this.a = ug;
        this.c = new Jg(ug);
        this.b = b();
    }

    private HashMap<C1789ra.a, Ng<AbstractC1744pg>> b() {
        HashMap<C1789ra.a, Ng<AbstractC1744pg>> map = new HashMap<>();
        map.put(C1789ra.a.EVENT_TYPE_ACTIVATION, new Ig(this.a));
        map.put(C1789ra.a.EVENT_TYPE_START, new Xg(this.a));
        map.put(C1789ra.a.EVENT_TYPE_REGULAR, new Rg(this.a));
        Pg pg = new Pg(this.a);
        map.put(C1789ra.a.EVENT_TYPE_EXCEPTION_USER, pg);
        map.put(C1789ra.a.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, pg);
        map.put(C1789ra.a.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, pg);
        map.put(C1789ra.a.EVENT_TYPE_SEND_REFERRER, pg);
        map.put(C1789ra.a.EVENT_TYPE_STATBOX, pg);
        map.put(C1789ra.a.EVENT_TYPE_CUSTOM_EVENT, pg);
        map.put(C1789ra.a.EVENT_TYPE_APP_OPEN, new Tg(this.a));
        map.put(C1789ra.a.EVENT_TYPE_PURGE_BUFFER, new Qg(this.a));
        C1789ra.a aVar = C1789ra.a.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH;
        Ug ug = this.a;
        map.put(aVar, new Wg(ug, ug.k()));
        C1789ra.a aVar2 = C1789ra.a.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        Ug ug2 = this.a;
        map.put(aVar2, new Wg(ug2, ug2.k()));
        map.put(C1789ra.a.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH, new Mg(this.a));
        map.put(C1789ra.a.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, new Mg(this.a));
        C1789ra.a aVar3 = C1789ra.a.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF;
        Ug ug3 = this.a;
        map.put(aVar3, new Wg(ug3, ug3.k()));
        map.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE, new Zg(this.a));
        Yg yg = new Yg(this.a);
        map.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED, yg);
        map.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, yg);
        map.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT, yg);
        map.put(C1789ra.a.EVENT_TYPE_ANR, pg);
        map.put(C1789ra.a.EVENT_TYPE_IDENTITY, new Og(this.a));
        map.put(C1789ra.a.EVENT_TYPE_SET_USER_INFO, new Vg(this.a));
        C1789ra.a aVar4 = C1789ra.a.EVENT_TYPE_REPORT_USER_INFO;
        Ug ug4 = this.a;
        map.put(aVar4, new Wg(ug4, ug4.n()));
        C1789ra.a aVar5 = C1789ra.a.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        Ug ug5 = this.a;
        map.put(aVar5, new Wg(ug5, ug5.c()));
        C1789ra.a aVar6 = C1789ra.a.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        Ug ug6 = this.a;
        map.put(aVar6, new Wg(ug6, ug6.b()));
        map.put(C1789ra.a.EVENT_TYPE_SEND_USER_PROFILE, pg);
        C1789ra.a aVar7 = C1789ra.a.EVENT_TYPE_SET_USER_PROFILE_ID;
        Ug ug7 = this.a;
        map.put(aVar7, new Wg(ug7, ug7.r()));
        map.put(C1789ra.a.EVENT_TYPE_SEND_REVENUE_EVENT, pg);
        map.put(C1789ra.a.EVENT_TYPE_IDENTITY_LIGHT, pg);
        map.put(C1789ra.a.EVENT_TYPE_CLEANUP, pg);
        map.put(C1789ra.a.EVENT_TYPE_VIEW_TREE, pg);
        map.put(C1789ra.a.EVENT_TYPE_RAW_VIEW_TREE, pg);
        map.put(C1789ra.a.EVENT_TYPE_SEND_ECOMMERCE_EVENT, pg);
        return map;
    }

    public void a(C1789ra.a aVar, Ng<AbstractC1744pg> ng) {
        this.b.put(aVar, ng);
    }

    public Ug a() {
        return this.a;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1343ag
    public Xf<AbstractC1744pg> a(int i) {
        LinkedList linkedList = new LinkedList();
        C1789ra.a aVarA = C1789ra.a.a(i);
        Kg<AbstractC1744pg> kg = this.c;
        if (kg != null) {
            kg.a(aVarA, linkedList);
        }
        Ng<AbstractC1744pg> ng = this.b.get(aVarA);
        if (ng != null) {
            ng.a(linkedList);
        }
        Kg<AbstractC1744pg> kg2 = this.d;
        if (kg2 != null) {
            kg2.a(aVarA, linkedList);
        }
        return new Wf(linkedList);
    }
}
