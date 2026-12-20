package com.bytedance.sdk.openadsdk.k;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SkipProxySelector.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class j extends ProxySelector {
    private static final List<Proxy> a = Collections.singletonList(Proxy.NO_PROXY);
    private final ProxySelector b = ProxySelector.getDefault();
    private final String c;
    private final int d;

    private j(String str, int i) {
        this.c = str;
        this.d = i;
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        if (uri != null) {
            return (this.c.equalsIgnoreCase(uri.getHost()) && this.d == uri.getPort()) ? a : this.b.select(uri);
        }
        throw new IllegalArgumentException("URI can't be null");
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.b.connectFailed(uri, socketAddress, iOException);
    }

    static void a(String str, int i) {
        ProxySelector.setDefault(new j(str, i));
    }
}
