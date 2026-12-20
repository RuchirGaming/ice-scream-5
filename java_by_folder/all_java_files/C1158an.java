package com.facebook.ads.redexgen.X;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.an, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1158an implements InterfaceC03575r {
    public static String[] A01 = {"00MHKwkDmYoCx2OGjgEThOFtXdhQRjTN", "7Ria84C0K", "Ef46Z6TVH4NcbkjVvmEOqYFgRFOKpwYs", "vDkYYDvZcNCUpf8elhY6lCtHoiks0igx", "DcHCx27DST8xJ8i8V4O5Sgcxtk3BoSo4", "aRh12LJ8xJf1WwvMgk22O9V5avURmtja", "8W8Gty0itChe2KZHdRNz96726BmzX04b", "FJvJLlvq782Xeh3qU1n4ZIKrAnM2Vabf"};
    public final Map<String, C03555p> A00 = new HashMap();

    @Override // com.facebook.ads.redexgen.X.InterfaceC03575r
    public final synchronized String ADi() {
        StringBuilder sb;
        sb = new StringBuilder();
        for (C03555p stat : this.A00.values()) {
            sb.append(stat.toString());
            sb.append('\n');
        }
        return sb.toString();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03575r
    public final synchronized void reset() {
        this.A00.clear();
        if (A01[6].charAt(31) == 'v') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[0] = "pUfrmNlD3Jjwd3BaOF4VLqTdMmEyzhLC";
        strArr[5] = "lXluT4ZzsD6fM7rO3zGi3X1PCHmREvtS";
    }
}
