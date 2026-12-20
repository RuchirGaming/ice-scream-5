package com.my.target;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.my.target.common.NavigationType;
import com.my.target.common.models.ImageData;
import com.my.target.common.views.StarsRatingView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ha extends RecyclerView {
    private final View.OnClickListener cardClickListener;
    private List<cb> gS;
    private final gz mm;
    private final View.OnClickListener mn;
    private final LinearSnapHelper mo;
    private boolean moving;
    private hb.a mp;
    private boolean mq;

    static class a extends RecyclerView.Adapter<b> {
        View.OnClickListener cardClickListener;
        final Context context;
        final List<cb> interstitialAdCards;
        private final boolean ld;
        View.OnClickListener mn;
        final List<cb> ms = new ArrayList();

        a(List<cb> list, Context context) {
            this.interstitialAdCards = list;
            this.context = context;
            this.ld = (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        }

        private void a(cb cbVar, gy gyVar) {
            ImageData image = cbVar.getImage();
            if (image != null) {
                gc smartImageView = gyVar.getSmartImageView();
                smartImageView.h(image.getWidth(), image.getHeight());
                ia.a(image, smartImageView);
            }
            gyVar.getTitleTextView().setText(cbVar.getTitle());
            gyVar.getDescriptionTextView().setText(cbVar.getDescription());
            gyVar.getCtaButtonView().setText(cbVar.getCtaText());
            TextView domainTextView = gyVar.getDomainTextView();
            String domain = cbVar.getDomain();
            StarsRatingView ratingView = gyVar.getRatingView();
            if (NavigationType.WEB.equals(cbVar.getNavigationType())) {
                ratingView.setVisibility(8);
                domainTextView.setVisibility(0);
                domainTextView.setText(domain);
                return;
            }
            domainTextView.setVisibility(8);
            float rating = cbVar.getRating();
            if (rating <= 0.0f) {
                ratingView.setVisibility(8);
            } else {
                ratingView.setVisibility(0);
                ratingView.setRating(rating);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(b bVar) {
            gy gyVarEn = bVar.en();
            gyVarEn.a(null, null);
            gyVarEn.getCtaButtonView().setOnClickListener(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(b bVar, int i) {
            gy gyVarEn = bVar.en();
            cb cbVar = getInterstitialAdCards().get(i);
            if (!this.ms.contains(cbVar)) {
                this.ms.add(cbVar);
                im.a(cbVar.getStatHolder().K("render"), bVar.itemView.getContext());
            }
            a(cbVar, gyVarEn);
            gyVarEn.a(this.cardClickListener, cbVar.getClickArea());
            gyVarEn.getCtaButtonView().setOnClickListener(this.mn);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new b(new gy(this.ld, this.context));
        }

        void b(View.OnClickListener onClickListener) {
            this.mn = onClickListener;
        }

        void c(View.OnClickListener onClickListener) {
            this.cardClickListener = onClickListener;
        }

        List<cb> getInterstitialAdCards() {
            return this.interstitialAdCards;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return getInterstitialAdCards().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            if (i == 0) {
                return 1;
            }
            return i == getItemCount() - 1 ? 2 : 0;
        }
    }

    static class b extends RecyclerView.ViewHolder {
        private final gy mt;

        b(gy gyVar) {
            super(gyVar);
            this.mt = gyVar;
        }

        gy en() {
            return this.mt;
        }
    }

    public ha(Context context) {
        this(context, null);
    }

    public ha(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ha(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cardClickListener = new View.OnClickListener() { // from class: com.my.target.ha.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                View viewFindContainingItemView;
                if (ha.this.moving || (viewFindContainingItemView = ha.this.getCardLayoutManager().findContainingItemView(view)) == null) {
                    return;
                }
                if (!ha.this.getCardLayoutManager().f(viewFindContainingItemView) && !ha.this.mq) {
                    ha.this.g(viewFindContainingItemView);
                } else {
                    if (!view.isClickable() || ha.this.mp == null || ha.this.gS == null) {
                        return;
                    }
                    ha.this.mp.a((cb) ha.this.gS.get(ha.this.getCardLayoutManager().getPosition(viewFindContainingItemView)));
                }
            }
        };
        this.mn = new View.OnClickListener() { // from class: com.my.target.ha.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewParent parent = view.getParent();
                while (parent != 0 && !(parent instanceof gy)) {
                    parent = parent.getParent();
                }
                if (ha.this.mp == null || ha.this.gS == null || parent == 0) {
                    return;
                }
                ha.this.mp.a((cb) ha.this.gS.get(ha.this.getCardLayoutManager().getPosition((View) parent)));
            }
        };
        setOverScrollMode(2);
        this.mm = new gz(context);
        LinearSnapHelper linearSnapHelper = new LinearSnapHelper();
        this.mo = linearSnapHelper;
        linearSnapHelper.attachToRecyclerView(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkCardChanged() {
        hb.a aVar = this.mp;
        if (aVar != null) {
            aVar.d(getVisibleCards());
        }
    }

    private List<cb> getVisibleCards() {
        int iFindFirstCompletelyVisibleItemPosition;
        int iFindLastCompletelyVisibleItemPosition;
        ArrayList arrayList = new ArrayList();
        if (this.gS != null && (iFindFirstCompletelyVisibleItemPosition = getCardLayoutManager().findFirstCompletelyVisibleItemPosition()) <= (iFindLastCompletelyVisibleItemPosition = getCardLayoutManager().findLastCompletelyVisibleItemPosition()) && iFindFirstCompletelyVisibleItemPosition >= 0 && iFindLastCompletelyVisibleItemPosition < this.gS.size()) {
            while (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
                arrayList.add(this.gS.get(iFindFirstCompletelyVisibleItemPosition));
                iFindFirstCompletelyVisibleItemPosition++;
            }
        }
        return arrayList;
    }

    private void setCardLayoutManager(gz gzVar) {
        gzVar.a(new gz.a() { // from class: com.my.target.ha.3
            @Override // com.my.target.gz.a
            public void ej() {
                ha.this.checkCardChanged();
            }
        });
        super.setLayoutManager(gzVar);
    }

    public void K(boolean z) {
        if (z) {
            this.mo.attachToRecyclerView(this);
        } else {
            this.mo.attachToRecyclerView(null);
        }
    }

    public void e(List<cb> list) {
        a aVar = new a(list, getContext());
        this.gS = list;
        aVar.c(this.cardClickListener);
        aVar.b(this.mn);
        setCardLayoutManager(this.mm);
        setAdapter(aVar);
    }

    protected void g(View view) {
        int[] iArrCalculateDistanceToFinalSnap = this.mo.calculateDistanceToFinalSnap(getCardLayoutManager(), view);
        if (iArrCalculateDistanceToFinalSnap != null) {
            smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], 0);
        }
    }

    public gz getCardLayoutManager() {
        return this.mm;
    }

    public LinearSnapHelper getSnapHelper() {
        return this.mo;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (i3 > i4) {
            this.mq = true;
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        boolean z = i != 0;
        this.moving = z;
        if (z) {
            return;
        }
        checkCardChanged();
    }

    public void setCarouselListener(hb.a aVar) {
        this.mp = aVar;
    }

    public void setSideSlidesMargins(int i) {
        getCardLayoutManager().E(i);
    }
}
