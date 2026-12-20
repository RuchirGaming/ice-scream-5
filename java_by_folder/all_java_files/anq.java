package com.yandex.mobile.ads.impl;

import android.view.MenuItem;
import android.widget.PopupMenu;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class anq implements PopupMenu.OnMenuItemClickListener {
    private final dc a;
    private final en b;
    private final List<alk.a> c;
    private final com.yandex.mobile.ads.nativeads.s d;

    anq(en enVar, List<alk.a> list, dc dcVar, com.yandex.mobile.ads.nativeads.s sVar) {
        this.c = list;
        this.b = enVar;
        this.a = dcVar;
        this.d = sVar;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId >= this.c.size()) {
            return true;
        }
        this.b.a(this.c.get(itemId).b());
        this.a.a(kc.b.FEEDBACK);
        this.d.f();
        return true;
    }
}
