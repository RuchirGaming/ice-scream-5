package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ald {
    private final alc a;
    private final alh b;
    private final ala c;

    public ald(alc alcVar, alh alhVar, ala alaVar) {
        this.a = alcVar;
        this.b = alhVar;
        this.c = alaVar;
    }

    public final alc a() {
        return this.a;
    }

    public final alh b() {
        return this.b;
    }

    public final ala c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ald)) {
            return false;
        }
        ald aldVar = (ald) obj;
        alc alcVar = this.a;
        if (alcVar == null ? aldVar.a != null : !alcVar.equals(aldVar.a)) {
            return false;
        }
        alh alhVar = this.b;
        if (alhVar == null ? aldVar.b != null : !alhVar.equals(aldVar.b)) {
            return false;
        }
        ala alaVar = this.c;
        ala alaVar2 = aldVar.c;
        if (alaVar != null) {
            return alaVar.equals(alaVar2);
        }
        return alaVar2 == null;
    }

    public final int hashCode() {
        alc alcVar = this.a;
        int iHashCode = (alcVar != null ? alcVar.hashCode() : 0) * 31;
        alh alhVar = this.b;
        int iHashCode2 = (iHashCode + (alhVar != null ? alhVar.hashCode() : 0)) * 31;
        ala alaVar = this.c;
        return iHashCode2 + (alaVar != null ? alaVar.hashCode() : 0);
    }
}
