package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Build;
import android.view.Menu;
import android.widget.PopupMenu;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class anp {
    private final hg a;
    private final dc b;
    private final com.yandex.mobile.ads.nativeads.am c;
    private final ano d = new ano();
    private final com.yandex.mobile.ads.nativeads.s e;

    public anp(hg hgVar, dc dcVar, com.yandex.mobile.ads.nativeads.am amVar, com.yandex.mobile.ads.nativeads.s sVar) {
        this.a = hgVar;
        this.b = dcVar;
        this.c = amVar;
        this.e = sVar;
    }

    public final void a(Context context, alk alkVar) {
        PopupMenu popupMenu;
        TextView textViewH = this.c.d().h();
        if (textViewH != null) {
            List<alk.a> listB = alkVar.b();
            if (listB.isEmpty()) {
                return;
            }
            try {
                en enVar = new en(context, this.a);
                if (Build.VERSION.SDK_INT >= 19) {
                    popupMenu = new PopupMenu(context, textViewH, 5);
                } else {
                    popupMenu = new PopupMenu(context, textViewH);
                }
                Menu menu = popupMenu.getMenu();
                for (int i = 0; i < listB.size(); i++) {
                    menu.add(0, i, 0, listB.get(i).a());
                }
                popupMenu.setOnMenuItemClickListener(new anq(enVar, listB, this.b, this.e));
                popupMenu.show();
            } catch (Exception unused) {
            }
        }
    }
}
