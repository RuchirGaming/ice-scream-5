package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.aky;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class m extends NativeAdAssets {
    private bb a;

    m() {
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdAssets
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        bb bbVar = this.a;
        bb bbVar2 = ((m) obj).a;
        if (bbVar != null) {
            return bbVar.equals(bbVar2);
        }
        return bbVar2 == null;
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdAssets
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        bb bbVar = this.a;
        return iHashCode + (bbVar != null ? bbVar.hashCode() : 0);
    }

    final void a(aky akyVar) {
        this.a = akyVar != null ? new bb(akyVar) : null;
    }
}
