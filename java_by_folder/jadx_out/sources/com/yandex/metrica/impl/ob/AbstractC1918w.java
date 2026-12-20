package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.profile.UserProfile;
import com.yandex.metrica.profile.UserProfileUpdate;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1918w implements Ja {
    private static final Collection<Integer> a = new HashSet(Arrays.asList(14, 15));
    private static final Iz<C1487fq> b = new C1892v();
    private static final Iz<Revenue> c = new Mz();
    protected final Context d;
    protected final Ic e;
    protected final Wx f;
    protected final Jx g;
    protected final Rc h;
    private Va i;
    private final Vx j;
    private final C1815sa k;

    AbstractC1918w(Context context, Rc rc, Ic ic, C1815sa c1815sa, Vx vx) {
        this.d = context.getApplicationContext();
        this.h = rc;
        this.e = ic;
        this.k = c1815sa;
        Wx wxB = Mx.b(ic.b().a());
        this.f = wxB;
        this.e.a(new Zy(wxB, "Crash Environment"));
        this.g = Mx.a(this.e.b().a());
        if (Cx.c(this.e.b().q())) {
            this.f.f();
            this.g.f();
        }
        this.j = vx;
    }

    private void e(String str) {
        if (this.f.c()) {
            this.f.b("Event received: " + d(str));
        }
    }

    private void g() {
        if (this.f.c()) {
            this.f.b(new StringBuilder("User profile received").toString());
        }
    }

    void a(Yt yt) {
        this.e.a(yt);
    }

    public void b(Map<String, String> map) {
        if (C1818sd.c(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            c(entry.getKey(), entry.getValue());
        }
    }

    public void c(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.e.a(str, str2);
        } else if (this.f.c()) {
            this.f.e("Invalid Error Environment (key,value) pair: (%s,%s).", str, str2);
        }
    }

    public void d(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.h.a(str, str2, this.e);
        } else if (this.f.c()) {
            this.f.e("Invalid App Environment (key,value) pair: (%s,%s).", str, str2);
        }
    }

    protected void f() {
        this.h.a(this.e);
    }

    @Override // com.yandex.metrica.IReporter
    public void pauseSession() {
        if (this.f.c()) {
            this.f.b("Pause session");
        }
        a((String) null);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportECommerce(ECommerceEvent eCommerceEvent) {
        if (this.f.c()) {
            this.f.b("E-commerce event received: " + eCommerceEvent.getPublicDescription());
        }
        this.h.a(eCommerceEvent, this.e);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(String str, Throwable th) {
        this.h.a(str, a(th), this.e);
        if (this.f.c()) {
            this.f.a("Error received: %s", d(str));
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(String str) {
        if (this.f.c()) {
            e(str);
        }
        a(C1789ra.i(str, this.f));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportRevenue(Revenue revenue) {
        b(revenue);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUnhandledException(Throwable th) {
        c(new C1746pi(th, new C1559ii(this.j.a()), null, this.k.a(), this.k.b()));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUserProfile(UserProfile userProfile) {
        a(userProfile);
    }

    @Override // com.yandex.metrica.IReporter
    public void resumeSession() {
        b((String) null);
        if (this.f.c()) {
            this.f.b("Resume session");
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void sendEventsBuffer() {
        this.h.a(C1789ra.a(C1789ra.a.EVENT_TYPE_PURGE_BUFFER, this.f), this.e);
    }

    @Override // com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z) {
        this.e.b().g(z);
    }

    @Override // com.yandex.metrica.IReporter
    public void setUserProfileID(String str) {
        this.h.b(str, this.e);
        if (this.f.c()) {
            this.f.b("Set user profile ID: " + d(str));
        }
    }

    private void f(String str, String str2) {
        if (this.f.c()) {
            StringBuilder sb = new StringBuilder("Statbox event received ");
            sb.append(" with name: ");
            sb.append(d(str));
            sb.append(" with value: ");
            String strD = d(str2);
            if (strD.length() > 100) {
                sb.append(strD.substring(0, 100));
                sb.append("...");
            } else {
                sb.append(strD);
            }
            this.f.b(sb.toString());
        }
    }

    void a(Va va) {
        this.i = va;
    }

    public void a(Map<String, String> map) {
        if (C1818sd.c(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            d(entry.getKey(), entry.getValue());
        }
    }

    public void b() {
        this.h.b(this.e);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(String str, String str2) {
        if (this.f.c()) {
            e(str, str2);
        }
        a(C1789ra.b(str, str2, this.f));
    }

    private void e(String str, String str2) {
        if (this.f.c()) {
            this.f.b("Event received: " + d(str) + ". With value: " + d(str2));
        }
    }

    void b(String str) {
        this.h.b(this);
        this.i.b();
        this.h.a(C1789ra.d(str, this.f), this.e);
        this.e.h();
    }

    Ic c() {
        return this.e;
    }

    public boolean d() {
        return this.e.f();
    }

    void a(String str) {
        if (this.e.f()) {
            return;
        }
        this.h.a(this);
        this.i.a();
        this.e.g();
        this.h.a(C1789ra.a(str, this.f), this.e);
    }

    public void c(String str) {
        f(str);
    }

    protected String d(String str) {
        if (str == null) {
            return "<null>";
        }
        return str.isEmpty() ? "<empty>" : str;
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(String str, String str2) {
        reportError(str, str2, null);
    }

    private void c(C1746pi c1746pi) {
        this.h.a(c1746pi, this.e);
        b(c1746pi);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(String str, String str2, Throwable th) {
        this.h.a(str2, new C1640li(new C1667mi(str2, a(th)), str), this.e);
        if (this.f.c()) {
            this.f.a("Error received: id: %s, message: %s", d(str), d(str2));
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(String str, Map<String, Object> map) {
        Map<String, Object> mapA = C1818sd.a((Map) map);
        this.h.a(C1789ra.i(str, this.f), c(), mapA);
        if (this.f.c()) {
            e(str, mapA == null ? null : mapA.toString());
        }
    }

    public void a(int i, String str, String str2, Map<String, String> map) {
        if (a(i)) {
            return;
        }
        a(C1789ra.a(i, str, str2, map == null ? null : new HashMap(map), this.f));
    }

    @Override // com.yandex.metrica.j
    public void b(String str, String str2) {
        a(C1789ra.a(str, str2));
    }

    boolean e() {
        boolean z = !d();
        if (z) {
            this.h.a(C1789ra.a("", this.f), this.e);
        }
        return z;
    }

    protected void b(C1746pi c1746pi) {
        if (this.f.c()) {
            this.f.b("Unhandled exception received: " + c1746pi.toString());
        }
    }

    private boolean a(int i) {
        return !a.contains(Integer.valueOf(i)) && i >= 1 && i <= 99;
    }

    private C1746pi a(Throwable th) {
        Throwable th2;
        StackTraceElement[] stackTrace;
        if (th == null) {
            stackTrace = null;
            th2 = null;
        } else if (th instanceof C1345ai) {
            stackTrace = th.getStackTrace();
            th2 = null;
        } else {
            th2 = th;
            stackTrace = null;
        }
        return new C1746pi(th2, new C1559ii(this.j.a()), stackTrace != null ? Arrays.asList(stackTrace) : null, this.k.a(), this.k.b());
    }

    private void f(String str) {
        this.h.a(str, this.e);
        if (this.f.c()) {
            this.f.b("Error received: native");
        }
    }

    private void b(Revenue revenue) {
        Gz gzA = c.a(revenue);
        if (gzA.b()) {
            this.h.a(new Wc(revenue, this.f), this.e);
            a(revenue);
        } else if (this.f.c()) {
            this.f.c("Passed revenue is not valid. Reason: " + gzA.a());
        }
    }

    @Override // com.yandex.metrica.j
    public void a(String str, String str2) {
        a(C1789ra.c(str, str2, this.f));
        f(str, str2);
    }

    private void a(W w) {
        this.h.a(w, this.e);
    }

    public void a(C1746pi c1746pi) {
        c(c1746pi);
    }

    private void a(Revenue revenue) {
        if (this.f.c()) {
            StringBuilder sb = new StringBuilder("Revenue received ");
            sb.append("for productID: ");
            sb.append(d(revenue.productID));
            sb.append(" of quantity: ");
            Integer num = revenue.quantity;
            if (num != null) {
                sb.append(num);
            } else {
                sb.append("<null>");
            }
            sb.append(" with price");
            if (revenue.priceMicros != null) {
                sb.append(" (in micros): ");
                sb.append(revenue.priceMicros);
            } else {
                sb.append(": ");
                sb.append(revenue.price);
            }
            sb.append(" ");
            sb.append(revenue.currency);
            this.f.b(sb.toString());
        }
    }

    private void a(UserProfile userProfile) {
        Op op = new Op();
        Iterator<UserProfileUpdate<? extends Pp>> it = userProfile.getUserProfileUpdates().iterator();
        while (it.hasNext()) {
            Pp userProfileUpdatePatcher = it.next().getUserProfileUpdatePatcher();
            userProfileUpdatePatcher.a(this.f);
            userProfileUpdatePatcher.a(op);
        }
        C1487fq c1487fqC = op.c();
        Gz gzA = b.a(c1487fqC);
        if (gzA.b()) {
            this.h.a(c1487fqC, this.e);
            g();
        } else if (this.f.c()) {
            this.f.c("UserInfo wasn't sent because " + gzA.a());
        }
    }

    @Override // com.yandex.metrica.impl.ob.Ma
    public void a(C1559ii c1559ii) {
        this.h.a(new C1586ji(c1559ii, this.k.a(), this.k.b()), this.e);
    }

    @Override // com.yandex.metrica.impl.ob.Ja
    public void a() {
        this.h.a(W.a(this.d), this.e);
    }
}
