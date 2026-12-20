package com.applovin.impl.sdk;

import android.content.Intent;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventService;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class EventServiceImpl implements AppLovinEventService {
    private final k a;
    private final Map<String, Object> b;
    private final AtomicBoolean c = new AtomicBoolean();

    public EventServiceImpl(k kVar) {
        this.a = kVar;
        if (((Boolean) kVar.a(com.applovin.impl.sdk.c.b.aZ)).booleanValue()) {
            this.b = JsonUtils.toStringObjectMap((String) this.a.b(com.applovin.impl.sdk.c.d.r, JsonUtils.EMPTY_JSON), new HashMap());
        } else {
            this.b = new HashMap();
            kVar.a(com.applovin.impl.sdk.c.d.r, JsonUtils.EMPTY_JSON);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a() {
        return ((String) this.a.a(com.applovin.impl.sdk.c.b.aR)) + "4.0/pix";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> a(o oVar, Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        boolean zContains = this.a.b(com.applovin.impl.sdk.c.b.aX).contains(oVar.a());
        map2.put("AppLovin-Event", zContains ? oVar.a() : "postinstall");
        if (!zContains) {
            map2.put("AppLovin-Sub-Event", oVar.a());
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> a(o oVar, boolean z) {
        boolean zContains = this.a.b(com.applovin.impl.sdk.c.b.aX).contains(oVar.a());
        Map<String, Object> mapA = this.a.T().a(null, z, false);
        mapA.put("event", zContains ? oVar.a() : "postinstall");
        mapA.put("event_id", oVar.d());
        mapA.put("ts", Long.toString(oVar.c()));
        if (!zContains) {
            mapA.put("sub_event", oVar.a());
        }
        return Utils.stringifyObjectMap(mapA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() {
        return ((String) this.a.a(com.applovin.impl.sdk.c.b.aS)) + "4.0/pix";
    }

    private void c() {
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.aZ)).booleanValue()) {
            this.a.a(com.applovin.impl.sdk.c.d.r, CollectionUtils.toJsonString(this.b, JsonUtils.EMPTY_JSON));
        }
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public Map<String, Object> getSuperProperties() {
        return new HashMap(this.b);
    }

    public void maybeTrackAppOpenEvent() {
        if (this.c.compareAndSet(false, true)) {
            this.a.u().trackEvent("landing");
        }
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void setSuperProperty(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            r.i("AppLovinEventService", "Super property key cannot be null or empty");
            return;
        }
        if (obj == null) {
            this.b.remove(str);
            c();
            return;
        }
        List<String> listB = this.a.b(com.applovin.impl.sdk.c.b.aY);
        if (Utils.objectIsOfType(obj, listB, this.a)) {
            this.b.put(str, Utils.sanitizeSuperProperty(obj, this.a));
            c();
            return;
        }
        r.i("AppLovinEventService", "Failed to set super property '" + obj + "' for key '" + str + "' - valid super property types include: " + listB);
    }

    public String toString() {
        return "EventService{}";
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackCheckout(String str, Map<String, String> map) {
        HashMap map2 = map != null ? new HashMap(map) : new HashMap(1);
        map2.put(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, str);
        trackEvent(AppLovinEventTypes.USER_COMPLETED_CHECKOUT, map2);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str) {
        trackEvent(str, new HashMap());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str, Map<String, String> map) {
        trackEvent(str, map, null);
    }

    public void trackEvent(String str, Map<String, String> map, final Map<String, String> map2) {
        this.a.z().b("AppLovinEventService", "Tracking event: \"" + str + "\" with parameters: " + map);
        final o oVar = new o(str, map, this.b);
        try {
            this.a.Q().a(new com.applovin.impl.sdk.e.y(this.a, new Runnable() { // from class: com.applovin.impl.sdk.EventServiceImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    EventServiceImpl.this.a.S().a(com.applovin.impl.sdk.network.g.o().c(EventServiceImpl.this.a()).d(EventServiceImpl.this.b()).a(EventServiceImpl.this.a(oVar, false)).b(EventServiceImpl.this.a(oVar, (Map<String, String>) map2)).c(oVar.b()).b(((Boolean) EventServiceImpl.this.a.a(com.applovin.impl.sdk.c.b.ev)).booleanValue()).a(((Boolean) EventServiceImpl.this.a.a(com.applovin.impl.sdk.c.b.em)).booleanValue()).a());
                }
            }), com.applovin.impl.sdk.e.o.a.BACKGROUND);
        } catch (Throwable th) {
            this.a.z().b("AppLovinEventService", "Unable to track event: " + oVar, th);
        }
    }

    public void trackEventSynchronously(String str) {
        this.a.z().b("AppLovinEventService", "Tracking event: \"" + str + "\" synchronously");
        o oVar = new o(str, new HashMap(), this.b);
        this.a.S().a(com.applovin.impl.sdk.network.g.o().c(a()).d(b()).a(a(oVar, true)).b(a(oVar, (Map<String, String>) null)).c(oVar.b()).b(((Boolean) this.a.a(com.applovin.impl.sdk.c.b.ev)).booleanValue()).a(((Boolean) this.a.a(com.applovin.impl.sdk.c.b.em)).booleanValue()).a());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackInAppPurchase(Intent intent, Map<String, String> map) {
        HashMap map2 = map != null ? new HashMap(map) : new HashMap();
        try {
            map2.put(AppLovinEventParameters.IN_APP_PURCHASE_DATA, intent.getStringExtra("INAPP_PURCHASE_DATA"));
            map2.put(AppLovinEventParameters.IN_APP_DATA_SIGNATURE, intent.getStringExtra("INAPP_DATA_SIGNATURE"));
        } catch (Throwable th) {
            r.c("AppLovinEventService", "Unable to track in app purchase - invalid purchase intent", th);
        }
        trackEvent("iap", map2);
    }
}
