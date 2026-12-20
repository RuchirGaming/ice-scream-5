package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class gk extends RecyclerView.Adapter<b> {
    private final Context context;
    private c kO;
    private final List<ch> nativeAdCards = new ArrayList();

    public static class a extends FrameLayout {
        public int height;
        public int width;

        public a(Context context) {
            super(context);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            if (size == 0) {
                size = this.width;
            }
            if (size2 == 0) {
                size2 = this.height;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
        }
    }

    static class b extends RecyclerView.ViewHolder {
        private final gc kP;
        private final FrameLayout kQ;

        b(FrameLayout frameLayout, gc gcVar, FrameLayout frameLayout2) {
            super(frameLayout);
            this.kP = gcVar;
            this.kQ = frameLayout2;
        }
    }

    interface c extends View.OnClickListener {
        void onCardRender(int i);
    }

    gk(Context context) {
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        a aVar = new a(this.context);
        aVar.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        gc gcVar = new gc(this.context);
        io.a(gcVar, "card_media_view");
        aVar.addView(gcVar, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(this.context);
        if (viewGroup.isClickable()) {
            io.a(frameLayout, 0, 1153821432);
        }
        aVar.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        return new b(aVar, gcVar, frameLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(b bVar) {
        int adapterPosition = bVar.getAdapterPosition();
        ch chVar = (adapterPosition <= 0 || adapterPosition >= this.nativeAdCards.size()) ? null : this.nativeAdCards.get(adapterPosition);
        bVar.kP.setImageData(null);
        ImageData image = chVar != null ? chVar.getImage() : null;
        if (image != null) {
            ia.b(image, bVar.kP);
        }
        bVar.kQ.setOnClickListener(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        c cVar = this.kO;
        if (cVar != null) {
            cVar.onCardRender(i);
        }
        ch chVar = i < this.nativeAdCards.size() ? this.nativeAdCards.get(i) : null;
        ImageData image = chVar != null ? chVar.getImage() : null;
        if (image != null) {
            bVar.kP.h(image.getWidth(), image.getHeight());
            Bitmap bitmap = image.getBitmap();
            if (bitmap != null) {
                bVar.kP.setImageBitmap(bitmap);
            } else {
                ia.a(image, bVar.kP);
            }
        }
        bVar.kP.setContentDescription("card_" + i);
        bVar.kQ.setOnClickListener(this.kO);
    }

    void a(c cVar) {
        this.kO = cVar;
    }

    public void dispose() {
        this.nativeAdCards.clear();
        notifyDataSetChanged();
        this.kO = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.nativeAdCards.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 1;
        }
        return i == this.nativeAdCards.size() - 1 ? 2 : 0;
    }

    public void setCards(List<ch> list) {
        this.nativeAdCards.addAll(list);
    }
}
