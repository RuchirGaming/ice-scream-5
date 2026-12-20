package com.facebook.ads.redexgen.X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class HT implements InterfaceC0872Qu {
    public static byte[] A01;
    public static String[] A02 = {"rzjVC70O4bd9DzHjbWZgWXgUSmVLYSU4", "d5zo8W4K", "Hv98ROwnq0amXTKQof8zpMynpU6nXYzw", "m02wtPmJvn7xvEVIhgILVdsvYaekd1y1", "NwXA6aDXoJPzKJxJycW", "lujFiBBwg3lGF", "5iNla1hEs57TMoL8Mlh58N0Q757SBHKY", "iek06qmxI9TIJY"};
    public final InterfaceC0873Qv A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 14);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{89, 123, 123, 125, -120, -116, 69, 91, -128, 121, -118, -117, 125, -116, -98, -67, -49, -59, -65, -82, -63, -51, -47, -63, -49, -48, -92, -67, -54, -64, -56, -63, -50, -118, -53, -54, -95, -50, -50, -53, -50, 124, -61, -53, -48, -102, -58, -59, -53, -68, -59, -53, -124, -85, -48, -57, -68, -71, -72, -86, -111, -100};
    }

    static {
        A01();
    }

    public HT() {
        this(new C0617Gq());
    }

    public HT(InterfaceC0873Qv interfaceC0873Qv) {
        this.A00 = interfaceC0873Qv;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0872Qu
    public final boolean AAY(C0870Qs c0870Qs) {
        InterfaceC0856Qe interfaceC0856QeA00 = c0870Qs.A00();
        if (this.A00.A8R()) {
            this.A00.A8h(A00(14, 31, 78));
            c0870Qs.printStackTrace();
        }
        if (interfaceC0856QeA00 != null && interfaceC0856QeA00.A7U() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0872Qu
    public final HttpURLConnection ACi(String str, Proxy proxy) throws IOException {
        return (HttpURLConnection) new URL(str).openConnection(proxy);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0872Qu
    public final InputStream ACj(HttpURLConnection httpURLConnection) throws IOException {
        return httpURLConnection.getInputStream();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0872Qu
    public final OutputStream ACk(HttpURLConnection httpURLConnection) throws IOException {
        return httpURLConnection.getOutputStream();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0872Qu
    public final void AD0(HttpURLConnection httpURLConnection, EnumC0868Qq enumC0868Qq, String str) throws IOException {
        httpURLConnection.setRequestMethod(enumC0868Qq.A02());
        httpURLConnection.setDoOutput(enumC0868Qq.A04());
        httpURLConnection.setDoInput(enumC0868Qq.A03());
        if (str != null) {
            httpURLConnection.setRequestProperty(A00(45, 12, 73), str);
        }
        httpURLConnection.setRequestProperty(A00(0, 14, 10), A00(57, 5, 86));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0872Qu
    public final byte[] ADK(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[16384];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            if (A02[4].length() != 19) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[2] = "eO7qbggyddGiOQuVn8N8jDULGwym82oB";
            strArr[6] = "iN6CFd4LV6hdOWp44ZZbGtT2nODAuDvC";
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0872Qu
    public final void AFX(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(bArr);
    }
}
