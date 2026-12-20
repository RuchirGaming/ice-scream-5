package com.inmobi.media;

import org.json.JSONObject;

/* JADX INFO: compiled from: PkConfig.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fm extends fa {
    private static final String DEFAULT_ALGORITHM = "rsa";
    private static final String DEFAULT_EXPONENT = "010001";
    private static final String DEFAULT_MODULUS = "E72409364B865B757E1D6B8DB73011BBB1D20C1A9F931ADD3C4C09E2794CE102F8AA7F2D50EB88F9880A576E6C7B0E95712CAE9416F7BACB798564627846E93B";
    private static final String DEFAULT_VERSION = "1";
    private String alg;
    public String e;
    public String m;
    public String ver;

    @Override // com.inmobi.media.fa
    public String b() {
        return "pk";
    }

    public static hq<fm> a() {
        return new hq<>();
    }

    fm(String str) {
        super(str);
        this.e = DEFAULT_EXPONENT;
        this.m = DEFAULT_MODULUS;
        this.alg = DEFAULT_ALGORITHM;
        this.ver = "1";
    }

    @Override // com.inmobi.media.fa
    public boolean d() {
        return (this.e.trim().length() == 0 || this.m.trim().length() == 0 || this.alg.trim().length() == 0 || this.ver.trim().length() == 0) ? false : true;
    }

    @Override // com.inmobi.media.fa
    public JSONObject c() {
        return new hq().a(this);
    }
}
