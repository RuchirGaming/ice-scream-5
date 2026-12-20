package com.my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ak extends ag {
    int Y;
    private a Z;

    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int paddingLeft;
            int paddingTop;
            int paddingTop2;
            int paddingRight;
            int paddingBottom;
            int paddingBottom2;
            fo foVar = ak.this.A != null ? ak.this.A.get() : null;
            if (foVar == null) {
                return;
            }
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int measuredWidth2 = foVar.getMeasuredWidth();
            int measuredHeight2 = foVar.getMeasuredHeight();
            int i9 = ak.this.Y;
            if (i9 != 1) {
                if (i9 == 2) {
                    int paddingLeft2 = (measuredWidth - measuredWidth2) - view.getPaddingLeft();
                    paddingBottom = (measuredHeight - view.getPaddingBottom()) - measuredHeight2;
                    paddingRight = measuredWidth - view.getPaddingRight();
                    paddingBottom2 = measuredHeight - view.getPaddingBottom();
                    paddingLeft = paddingLeft2;
                } else if (i9 != 3) {
                    paddingLeft = (measuredWidth - measuredWidth2) - view.getPaddingLeft();
                    paddingTop2 = view.getPaddingTop();
                    paddingRight = measuredWidth - view.getPaddingRight();
                    paddingTop = measuredHeight2 + view.getPaddingTop();
                } else {
                    int paddingLeft3 = view.getPaddingLeft();
                    paddingBottom = (measuredHeight - view.getPaddingBottom()) - measuredHeight2;
                    int paddingLeft4 = measuredWidth2 + view.getPaddingLeft();
                    paddingBottom2 = measuredHeight - view.getPaddingBottom();
                    paddingLeft = paddingLeft3;
                    paddingRight = paddingLeft4;
                }
                paddingTop2 = paddingBottom;
                paddingTop = paddingBottom2;
            } else {
                paddingLeft = view.getPaddingLeft();
                int paddingTop3 = view.getPaddingTop();
                int paddingLeft5 = measuredWidth2 + view.getPaddingLeft();
                paddingTop = measuredHeight2 + view.getPaddingTop();
                paddingTop2 = paddingTop3;
                paddingRight = paddingLeft5;
            }
            foVar.layout(paddingLeft, paddingTop2, paddingRight, paddingTop);
        }
    }

    private ak(bo boVar) {
        super(boVar);
        if (boVar == null) {
            return;
        }
        this.Z = new a();
    }

    public static ak b(bo boVar) {
        return new ak(boVar);
    }

    public void a(View view) {
        super.unregister();
        a aVar = this.Z;
        if (aVar == null) {
            return;
        }
        view.removeOnLayoutChangeListener(aVar);
    }

    public void a(ViewGroup viewGroup, fo foVar, ag.b bVar, int i) {
        this.Y = i;
        if (this.adChoices == null) {
            if (foVar != null) {
                a(foVar);
                return;
            }
            return;
        }
        if (foVar == null) {
            Context context = viewGroup.getContext();
            fo foVar2 = new fo(context);
            io.a(foVar2, "ad_choices");
            int iC = io.c(2, context);
            foVar2.setPadding(iC, iC, iC, iC);
            foVar = foVar2;
        }
        if (foVar.getParent() == null) {
            try {
                viewGroup.addView(foVar);
            } catch (Throwable th) {
                ae.a("Unable to add AdChoices View: " + th.getMessage());
            }
        }
        viewGroup.addOnLayoutChangeListener(this.Z);
        super.a(foVar, bVar);
    }
}
