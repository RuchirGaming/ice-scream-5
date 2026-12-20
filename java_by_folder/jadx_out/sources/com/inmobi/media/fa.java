package com.inmobi.media;

import org.json.JSONObject;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class fa {
    private fk includeIds = new fk();

    @hp
    private String mAccountId;

    public abstract String b();

    public abstract JSONObject c();

    public abstract boolean d();

    public fa(String str) {
        this.mAccountId = str;
    }

    public fk f() {
        return this.includeIds;
    }

    public String g() {
        return this.mAccountId;
    }

    public boolean equals(Object obj) {
        String str;
        if (!(obj instanceof fa)) {
            return false;
        }
        fa faVar = (fa) obj;
        if (faVar.b().equals(b())) {
            return (this.mAccountId == null && faVar.mAccountId == null) || ((str = this.mAccountId) != null && str.equals(faVar.mAccountId));
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = b().hashCode();
        String str = this.mAccountId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    public static fa a(String str, String str2) {
        byte b;
        switch (str) {
            case "crashReporting":
                b = 2;
                break;
            case "pk":
                b = 3;
                break;
            case "ads":
                b = 1;
                break;
            case "root":
                b = 4;
                break;
            case "telemetry":
                b = 6;
                break;
            case "signals":
                b = 5;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 2) {
            return new fj(str2);
        }
        if (b == 3) {
            return new fm(str2);
        }
        if (b == 4) {
            return new fn(str2);
        }
        if (b == 5) {
            return new fo(str2);
        }
        if (b != 6) {
            return new ez(str2);
        }
        return new fp(str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    public static fa a(String str, JSONObject jSONObject, String str2) {
        ez ezVarA;
        switch (str) {
            case "ads":
                ezVarA = ez.a().a(jSONObject, ez.class);
                break;
            case "crashReporting":
                ezVarA = fj.a().a(jSONObject, fj.class);
                break;
            case "pk":
                ezVarA = fm.a().a(jSONObject, fm.class);
                break;
            case "root":
                ezVarA = fn.a().a(jSONObject, fn.class);
                break;
            case "signals":
                ezVarA = fo.a().a(jSONObject, fo.class);
                break;
            case "telemetry":
                ezVarA = fp.a().a(jSONObject, fp.class);
                break;
            default:
                ezVarA = null;
                break;
        }
        if (ezVarA != null) {
            ezVarA.mAccountId = str2;
        }
        return ezVarA;
    }
}
