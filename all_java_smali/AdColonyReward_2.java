package com.adcolony.sdk;

import com.ironsource.sdk.controller.BannerJSAdapter;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AdColonyReward {
    private int a;
    private String b;
    private String c;
    private boolean d;

    AdColonyReward(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        this.a = x.e(jSONObjectB, "reward_amount");
        this.b = x.i(jSONObjectB, "reward_name");
        this.d = x.c(jSONObjectB, BannerJSAdapter.SUCCESS);
        this.c = x.i(jSONObjectB, "zone_id");
    }

    public int getRewardAmount() {
        return this.a;
    }

    public String getRewardName() {
        return this.b;
    }

    public String getZoneID() {
        return this.c;
    }

    public boolean success() {
        return this.d;
    }
}
