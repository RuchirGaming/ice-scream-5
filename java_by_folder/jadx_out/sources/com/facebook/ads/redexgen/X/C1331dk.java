package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1331dk<ModelType, StateType> {
    public final ModelType A02;
    public final StateType A03;
    public final String A04;

    @Nullable
    public List<InterfaceC1333dm<ModelType, StateType>> A01 = null;
    public C1330dj A00 = C1330dj.A06;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dk != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    public C1331dk(ModelType modeltype, StateType statetype, String str) {
        this.A02 = modeltype;
        this.A03 = statetype;
        this.A04 = str;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dk != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dm != com.instagram.common.viewpoint.core.ViewpointAction<ModelType, StateType> */
    public final C1331dk<ModelType, StateType> A05(InterfaceC1333dm<ModelType, StateType> interfaceC1333dm) {
        if (this.A01 == null) {
            this.A01 = new ArrayList();
        }
        this.A01.add(interfaceC1333dm);
        return this;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dk != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    public final C1330dj<ModelType, StateType> A06() {
        return new C1330dj<>(this);
    }
}
