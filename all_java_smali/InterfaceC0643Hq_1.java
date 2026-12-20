package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.NavigableSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public interface InterfaceC0643Hq {
    void A3N(String str, I2 i2) throws C0641Ho;

    void A42(File file) throws C0641Ho;

    long A5r();

    long A5s(String str, long j, long j2);

    @NonNull
    NavigableSet<C0647Hu> A5t(String str);

    long A64(String str);

    I0 A65(String str);

    void ADW(C0647Hu c0647Hu);

    void ADd(C0647Hu c0647Hu) throws C0641Ho;

    void AEK(String str, long j) throws C0641Ho;

    File AEl(String str, long j, long j2) throws C0641Ho;

    C0647Hu AEn(String str, long j) throws C0641Ho, InterruptedException;

    @Nullable
    C0647Hu AEo(String str, long j) throws C0641Ho;
}
