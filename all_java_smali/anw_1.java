package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.view.Menu;
import android.view.View;
import android.widget.PopupMenu;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class anw {
    private final hg a;
    private final any b;
    private final com.yandex.mobile.ads.nativeads.j c;
    private final com.yandex.mobile.ads.nativeads.s d;
    private final com.yandex.mobile.ads.nativeads.am e;
    private final akn f;
    private final anx g = new anx();

    public anw(hg hgVar, any anyVar, com.yandex.mobile.ads.nativeads.s sVar, com.yandex.mobile.ads.nativeads.am amVar, akn aknVar) {
        this.a = hgVar;
        this.b = anyVar;
        this.d = sVar;
        this.e = amVar;
        this.f = aknVar;
        this.c = amVar.f();
    }

    public final void a(View view, alo aloVar) {
        PopupMenu popupMenu;
        List<alp> listB = aloVar.b();
        if (listB.isEmpty()) {
            return;
        }
        com.yandex.mobile.ads.nativeads.j jVar = this.c;
        Context context = view.getContext();
        if (Build.VERSION.SDK_INT >= 19) {
            popupMenu = new PopupMenu(context, view, 5);
        } else {
            popupMenu = new PopupMenu(context, view);
        }
        PopupMenu popupMenu2 = popupMenu;
        if (Build.VERSION.SDK_INT >= 29) {
            popupMenu2.setForceShowIcon(true);
        } else {
            Object objA = km.a(popupMenu2, "mPopup");
            if (objA != null) {
                try {
                    objA.getClass().getMethod("setForceShowIcon", Boolean.TYPE).invoke(objA, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
        Menu menu = popupMenu2.getMenu();
        Context context2 = view.getContext();
        for (int i = 0; i < listB.size(); i++) {
            alq alqVarC = listB.get(i).c();
            menu.add(0, i, i, alqVarC.b()).setIcon(new BitmapDrawable(context2.getResources(), jVar.a(alqVarC.a())));
        }
        popupMenu2.setOnMenuItemClickListener(new anv(new ako(new en(view.getContext(), this.a)), this.b, listB, this.d, this.f));
        popupMenu2.show();
    }
}
