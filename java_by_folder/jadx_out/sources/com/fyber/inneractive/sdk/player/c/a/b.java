package com.fyber.inneractive.sdk.player.c.a;

import com.ironsource.sdk.constants.Constants;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class b {
    public static final b a = new b(new int[]{2});
    final int[] b;
    private final int c;

    private b(int[] iArr) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, 1);
        this.b = iArrCopyOf;
        Arrays.sort(iArrCopyOf);
        this.c = 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Arrays.equals(this.b, bVar.b) && this.c == bVar.c;
    }

    public final int hashCode() {
        return this.c + (Arrays.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.c + ", supportedEncodings=" + Arrays.toString(this.b) + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
