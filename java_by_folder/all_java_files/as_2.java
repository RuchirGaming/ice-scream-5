package com.yandex.mobile.ads.impl;

import com.ironsource.sdk.controller.BannerJSAdapter;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class as {
    private final a a;
    private final db b;
    private String c;

    public as(a aVar, db dbVar) {
        this.a = aVar;
        this.b = dbVar;
    }

    public final String a() {
        return this.c;
    }

    public final a b() {
        return this.a;
    }

    public final void a(String str) {
        this.c = str;
    }

    public final kc.b c() {
        return this.b.a(this.a);
    }

    public final kc.b d() {
        return this.b.b();
    }

    public final kc.b e() {
        return this.b.a();
    }

    public enum a {
        SUCCESS(BannerJSAdapter.SUCCESS),
        AD_NOT_LOADED("ad_not_loaded"),
        APPLICATION_INACTIVE("application_inactive"),
        INCONSISTENT_ASSET_VALUE("inconsistent_asset_value"),
        NO_AD_VIEW("no_ad_view"),
        NO_VISIBLE_ADS("no_visible_ads"),
        NO_VISIBLE_REQUIRED_ASSETS("no_visible_required_assets"),
        NOT_ADDED_TO_HIERARCHY("not_added_to_hierarchy"),
        NOT_VISIBLE_FOR_PERCENT("not_visible_for_percent"),
        REQUIRED_ASSET_CAN_NOT_BE_VISIBLE("required_asset_can_not_be_visible"),
        REQUIRED_ASSET_IS_NOT_SUBVIEW("required_asset_is_not_subview"),
        SUPERVIEW_HIDDEN("superview_hidden"),
        TOO_SMALL("too_small"),
        VISIBLE_AREA_TOO_SMALL("visible_area_too_small");

        private final String o;

        a(String str) {
            this.o = str;
        }

        public final String a() {
            return this.o;
        }
    }
}
