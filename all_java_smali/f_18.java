package com.bytedance.sdk.a.b.a.b;

import com.bytedance.sdk.a.b.ac;
import com.bytedance.sdk.a.b.p;
import com.bytedance.sdk.a.b.s;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: RouteSelector.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class f {
    private final com.bytedance.sdk.a.b.a a;
    private final d b;
    private final com.bytedance.sdk.a.b.e c;
    private final p d;
    private int f;
    private List<Proxy> e = Collections.emptyList();
    private List<InetSocketAddress> g = Collections.emptyList();
    private final List<ac> h = new ArrayList();

    public f(com.bytedance.sdk.a.b.a aVar, d dVar, com.bytedance.sdk.a.b.e eVar, p pVar) {
        this.a = aVar;
        this.b = dVar;
        this.c = eVar;
        this.d = pVar;
        a(aVar.a(), aVar.h());
    }

    public boolean a() {
        return c() || !this.h.isEmpty();
    }

    public a b() throws IOException {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (c()) {
            Proxy proxyD = d();
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                ac acVar = new ac(this.a, proxyD, this.g.get(i));
                if (this.b.c(acVar)) {
                    this.h.add(acVar);
                } else {
                    arrayList.add(acVar);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.h);
            this.h.clear();
        }
        return new a(arrayList);
    }

    public void a(ac acVar, IOException iOException) {
        if (acVar.b().type() != Proxy.Type.DIRECT && this.a.g() != null) {
            this.a.g().connectFailed(this.a.a().a(), acVar.b().address(), iOException);
        }
        this.b.a(acVar);
    }

    private void a(s sVar, Proxy proxy) {
        List<Proxy> listA;
        if (proxy != null) {
            this.e = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.a.g().select(sVar.a());
            if (listSelect != null && !listSelect.isEmpty()) {
                listA = com.bytedance.sdk.a.b.a.c.a(listSelect);
            } else {
                listA = com.bytedance.sdk.a.b.a.c.a(Proxy.NO_PROXY);
            }
            this.e = listA;
        }
        this.f = 0;
    }

    private boolean c() {
        return this.f < this.e.size();
    }

    private Proxy d() throws IOException {
        if (!c()) {
            throw new SocketException("No route to " + this.a.a().f() + "; exhausted proxy configurations: " + this.e);
        }
        List<Proxy> list = this.e;
        int i = this.f;
        this.f = i + 1;
        Proxy proxy = list.get(i);
        a(proxy);
        return proxy;
    }

    private void a(Proxy proxy) throws IOException {
        String strF;
        int iG;
        this.g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strF = this.a.a().f();
            iG = this.a.a().g();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strF = a(inetSocketAddress);
            iG = inetSocketAddress.getPort();
        }
        if (iG < 1 || iG > 65535) {
            throw new SocketException("No route to " + strF + ":" + iG + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.g.add(InetSocketAddress.createUnresolved(strF, iG));
            return;
        }
        this.d.a(this.c, strF);
        List<InetAddress> listA = this.a.b().a(strF);
        if (listA.isEmpty()) {
            throw new UnknownHostException(this.a.b() + " returned no addresses for " + strF);
        }
        this.d.a(this.c, strF, listA);
        int size = listA.size();
        for (int i = 0; i < size; i++) {
            this.g.add(new InetSocketAddress(listA.get(i), iG));
        }
    }

    static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }

    /* JADX INFO: compiled from: RouteSelector.java */
    public static final class a {
        private final List<ac> a;
        private int b = 0;

        a(List<ac> list) {
            this.a = list;
        }

        public boolean a() {
            return this.b < this.a.size();
        }

        public ac b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            List<ac> list = this.a;
            int i = this.b;
            this.b = i + 1;
            return list.get(i);
        }

        public List<ac> c() {
            return new ArrayList(this.a);
        }
    }
}
