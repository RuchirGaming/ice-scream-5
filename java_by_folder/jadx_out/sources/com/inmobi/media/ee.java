package com.inmobi.media;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: AnimationManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ee {
    private static final String b = ee.class.getSimpleName();
    public List<a> a = new ArrayList();
    private boolean c = false;

    /* JADX INFO: compiled from: AnimationManager.java */
    public class a {
        public Animator a;
        long b;
        boolean c;

        a(Animator animator) {
            this.a = animator;
        }
    }

    final List<a> a(final View view, bh bhVar) {
        LinkedList linkedList = new LinkedList();
        try {
            float fC = eu.c(bhVar.c.c.x);
            float fC2 = eu.c(bhVar.c.d.x);
            if (fC != fC2) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((int) fC, (int) fC2);
                final ei.a aVar = (ei.a) view.getLayoutParams();
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.inmobi.media.ee.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        aVar.a = ((Float) valueAnimator.getAnimatedValue()).intValue();
                        view.setLayoutParams(aVar);
                        view.requestLayout();
                    }
                });
                linkedList.add(a(valueAnimatorOfFloat, bhVar));
            }
            float fC3 = eu.c(bhVar.c.c.y);
            float fC4 = eu.c(bhVar.c.d.y);
            if (fC3 != fC4) {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat((int) fC3, (int) fC4);
                final ei.a aVar2 = (ei.a) view.getLayoutParams();
                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.inmobi.media.ee.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        aVar2.b = ((Float) valueAnimator.getAnimatedValue()).intValue();
                        view.setLayoutParams(aVar2);
                        view.requestLayout();
                    }
                });
                linkedList.add(a(valueAnimatorOfFloat2, bhVar));
            }
            float fC5 = eu.c(bhVar.c.a.x);
            float fC6 = eu.c(bhVar.c.b.x);
            if (fC5 != fC6) {
                linkedList.add(a(a(view, "scaleX", fC5, fC6), bhVar));
            }
            float fC7 = eu.c(bhVar.c.a.y);
            float fC8 = eu.c(bhVar.c.b.y);
            if (fC7 != fC8) {
                linkedList.add(a(a(view, "scaleY", fC7, fC8), bhVar));
            }
        } catch (Exception unused) {
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return linkedList;
    }

    private a a(Animator animator, bh bhVar) {
        b(animator, bhVar);
        return new a(animator);
    }

    private static void b(Animator animator, bh bhVar) {
        animator.setDuration(0L);
        animator.setStartDelay(0L);
        bq bqVarG = bhVar.c.g();
        if (bqVarG != null) {
            bq.a aVar = bqVarG.a;
            bq.a aVar2 = bqVarG.b;
            if (aVar2 != null) {
                animator.setDuration(aVar2.a() * 1000);
            }
            if (aVar != null) {
                animator.setStartDelay(aVar.a() * 1000);
            }
        }
    }

    private static Animator a(View view, String str, float f, float f2) {
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        return ObjectAnimator.ofFloat(view, str, f2 / f);
    }

    public final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        a(this.a);
    }

    public final void a(List<a> list) {
        if (list == null) {
            return;
        }
        for (a aVar : list) {
            if (!aVar.c) {
                ValueAnimator valueAnimator = (ValueAnimator) aVar.a;
                valueAnimator.setCurrentPlayTime(aVar.b);
                valueAnimator.start();
            }
            if (!this.a.contains(aVar)) {
                this.a.add(aVar);
            }
        }
    }

    public final void b() {
        if (this.c) {
            this.c = false;
            for (a aVar : this.a) {
                ValueAnimator valueAnimator = (ValueAnimator) aVar.a;
                aVar.b = valueAnimator.getCurrentPlayTime();
                if (valueAnimator.getAnimatedFraction() == 1.0d) {
                    aVar.c = true;
                }
                valueAnimator.cancel();
            }
        }
    }
}
