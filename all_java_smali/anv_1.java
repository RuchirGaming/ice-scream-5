package com.yandex.mobile.ads.impl;

import android.view.MenuItem;
import android.widget.PopupMenu;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class anv implements PopupMenu.OnMenuItemClickListener {
    private final ako a;
    private final any b;
    private final List<alp> c;
    private final com.yandex.mobile.ads.nativeads.s d;
    private final akn e;

    anv(ako akoVar, any anyVar, List<alp> list, com.yandex.mobile.ads.nativeads.s sVar, akn aknVar) {
        this.a = akoVar;
        this.b = anyVar;
        this.c = list;
        this.d = sVar;
        this.e = aknVar;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId >= this.c.size()) {
            return true;
        }
        alp alpVar = this.c.get(itemId);
        alb albVarA = alpVar.a();
        akm akmVarA = this.e.a(this.b.a(alpVar.b(), "social_action"));
        this.d.a(albVarA);
        this.a.a(albVarA.c());
        akmVarA.a(albVarA.d());
        return true;
    }
}
