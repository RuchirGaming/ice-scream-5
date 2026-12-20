package com.adcolony.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AdColonyZone {
    public static final int BANNER = 1;
    public static final int INTERSTITIAL = 0;

    @Deprecated
    public static final int NATIVE = 2;
    static final int l = 0;
    static final int m = 1;
    static final int n = 5;
    static final int o = 6;
    private String a;
    private String b;
    private int c = 5;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;

    AdColonyZone(String str) {
        this.a = str;
    }

    private int a(int i) {
        if (a.e() && !a.c().D() && !a.c().E()) {
            return i;
        }
        c();
        return 0;
    }

    boolean b() {
        return this.c == 0;
    }

    void c(int i) {
        this.c = i;
    }

    public int getPlayFrequency() {
        return a(this.g);
    }

    public int getRemainingViewsUntilReward() {
        return a(this.e);
    }

    public int getRewardAmount() {
        return a(this.h);
    }

    public String getRewardName() {
        return a(this.b);
    }

    public int getViewsPerReward() {
        return a(this.f);
    }

    public String getZoneID() {
        return a(this.a);
    }

    public int getZoneType() {
        return this.d;
    }

    public boolean isRewarded() {
        return this.k;
    }

    public boolean isValid() {
        return a(this.j);
    }

    private void c() {
        new z.a().a("The AdColonyZone API is not available while AdColony is disabled.").a(z.i);
    }

    void b(int i) {
        this.i = i;
    }

    private boolean a(boolean z) {
        if (a.e() && !a.c().D() && !a.c().E()) {
            return z;
        }
        c();
        return false;
    }

    private String a(String str) {
        return a(str, "");
    }

    private String a(String str, String str2) {
        if (a.e() && !a.c().D() && !a.c().E()) {
            return str;
        }
        c();
        return str2;
    }

    void a(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        JSONObject jSONObjectG = x.g(jSONObjectB, "reward");
        this.b = x.i(jSONObjectG, "reward_name");
        this.h = x.e(jSONObjectG, "reward_amount");
        this.f = x.e(jSONObjectG, "views_per_reward");
        this.e = x.e(jSONObjectG, "views_until_reward");
        this.k = x.c(jSONObjectB, "rewarded");
        this.c = x.e(jSONObjectB, "status");
        this.d = x.e(jSONObjectB, "type");
        this.g = x.e(jSONObjectB, "play_interval");
        this.a = x.i(jSONObjectB, "zone_id");
        this.j = this.c != 1;
    }

    int a() {
        return this.i;
    }
}
