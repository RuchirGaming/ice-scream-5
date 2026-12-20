package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.my.target.common.models.ImageData;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ag {
    WeakReference<fo> A;
    final bo adChoices;
    final ah y;
    private final a z;

    class a implements View.OnClickListener {
        private final String B;

        a(String str) {
            this.B = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = view.getContext();
            if (ag.this.y == null) {
                ib.m(this.B, context);
            } else {
                if (ag.this.y.isOpened()) {
                    return;
                }
                ag.this.y.j(context);
            }
        }
    }

    public interface b {
        void i(Context context);
    }

    ag(bo boVar) {
        this.adChoices = boVar;
        ah ahVarA = null;
        a aVar = null;
        ahVarA = null;
        if (boVar == null) {
            this.y = null;
        } else {
            List<bo.a> listAX = boVar.aX();
            if (listAX != null && !listAX.isEmpty()) {
                ahVarA = ah.a(listAX);
            }
            this.y = ahVarA;
            aVar = new a(boVar.aW());
        }
        this.z = aVar;
    }

    public static ag a(bo boVar) {
        return new ag(boVar);
    }

    void a(fo foVar) {
        foVar.setImageBitmap(null);
        foVar.setVisibility(8);
        foVar.setOnClickListener(null);
    }

    public void a(fo foVar, b bVar) {
        if (this.adChoices == null) {
            a(foVar);
            return;
        }
        ah ahVar = this.y;
        if (ahVar != null) {
            ahVar.a(bVar);
        }
        this.A = new WeakReference<>(foVar);
        foVar.setVisibility(0);
        foVar.setOnClickListener(this.z);
        ImageData icon = this.adChoices.getIcon();
        Bitmap bitmap = icon.getBitmap();
        if (icon.getBitmap() != null) {
            foVar.setImageBitmap(bitmap);
        } else {
            ia.a(icon, foVar);
        }
    }

    public void unregister() {
        ah ahVar = this.y;
        if (ahVar != null) {
            ahVar.a((b) null);
        }
        WeakReference<fo> weakReference = this.A;
        fo foVar = weakReference != null ? weakReference.get() : null;
        if (foVar == null) {
            return;
        }
        bo boVar = this.adChoices;
        if (boVar != null) {
            ia.b(boVar.getIcon(), foVar);
        }
        a(foVar);
        this.A.clear();
        this.A = null;
    }
}
