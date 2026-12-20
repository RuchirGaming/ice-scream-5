package com.yandex.mobile.ads.impl;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xa extends we {
    private final int a;
    private final byte[] b;
    private final DatagramPacket c;
    private Uri d;
    private DatagramSocket e;
    private MulticastSocket f;
    private InetAddress g;
    private InetSocketAddress h;
    private boolean i;
    private int j;

    public static final class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public xa() {
        this((byte) 0);
    }

    private xa(byte b) {
        this((char) 0);
    }

    private xa(char c) {
        super(true);
        this.a = 8000;
        this.b = new byte[2000];
        this.c = new DatagramPacket(this.b, 0, 2000);
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final long a(wk wkVar) throws a {
        Uri uri = wkVar.a;
        this.d = uri;
        String host = uri.getHost();
        int port = this.d.getPort();
        d();
        try {
            this.g = InetAddress.getByName(host);
            this.h = new InetSocketAddress(this.g, port);
            if (this.g.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.h);
                this.f = multicastSocket;
                multicastSocket.joinGroup(this.g);
                this.e = this.f;
            } else {
                this.e = new DatagramSocket(this.h);
            }
            try {
                this.e.setSoTimeout(this.a);
                this.i = true;
                b(wkVar);
                return -1L;
            } catch (SocketException e) {
                throw new a(e);
            }
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final int a(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        if (this.j == 0) {
            try {
                this.e.receive(this.c);
                int length = this.c.getLength();
                this.j = length;
                a(length);
            } catch (IOException e) {
                throw new a(e);
            }
        }
        int length2 = this.c.getLength();
        int i3 = this.j;
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.b, length2 - i3, bArr, i, iMin);
        this.j -= iMin;
        return iMin;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final Uri a() {
        return this.d;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final void c() {
        this.d = null;
        MulticastSocket multicastSocket = this.f;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.g);
            } catch (IOException unused) {
            }
            this.f = null;
        }
        DatagramSocket datagramSocket = this.e;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.e = null;
        }
        this.g = null;
        this.h = null;
        this.j = 0;
        if (this.i) {
            this.i = false;
            e();
        }
    }
}
