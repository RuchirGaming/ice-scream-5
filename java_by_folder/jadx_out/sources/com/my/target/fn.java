package com.my.target;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tapjoy.TJAdUnitConstants;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fn extends FrameLayout {
    private final int dividerHeight;
    public final View iA;
    public final ImageButton iz;
    public final ListView listView;
    private final int maxWidth;

    public interface a {
        void a(bo.a aVar, Context context);

        void p();
    }

    static class b implements View.OnClickListener {
        private final a iB;

        public b(a aVar) {
            this.iB = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.iB.p();
        }
    }

    static class c implements AdapterView.OnItemClickListener {
        private final a iB;
        private final List<bo.a> iC;

        public c(a aVar, List<bo.a> list) {
            this.iB = aVar;
            this.iC = list;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (i < 0 || i >= this.iC.size()) {
                return;
            }
            this.iB.a(this.iC.get(i), view.getContext());
        }
    }

    static class d extends BaseAdapter {
        private final List<bo.a> iD;

        public d(List<bo.a> list) {
            this.iD = list;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.iD.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.iD.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            Button button = new Button(viewGroup.getContext());
            button.setFocusable(false);
            button.setFocusableInTouchMode(false);
            button.setClickable(false);
            io ioVarAe = io.ae(viewGroup.getContext());
            int iL = ioVarAe.L(24);
            button.setPadding(iL, button.getPaddingTop(), iL, button.getPaddingBottom());
            button.setAllCaps(false);
            if (Build.VERSION.SDK_INT >= 21) {
                button.setStateListAnimator(null);
            }
            button.setLines(1);
            button.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            button.setEllipsize(TextUtils.TruncateAt.END);
            button.setTypeface(null, 0);
            button.setGravity(8388627);
            button.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            Drawable drawableA = fn.a(ioVarAe, i == 0);
            if (Build.VERSION.SDK_INT >= 16) {
                button.setBackground(drawableA);
            } else {
                button.setBackgroundDrawable(drawableA);
            }
            if (i >= 0 && i < this.iD.size()) {
                button.setText(this.iD.get(i).name);
            }
            return button;
        }
    }

    public fn(Context context) {
        super(context);
        this.listView = new ListView(context);
        io ioVarAe = io.ae(context);
        this.maxWidth = ioVarAe.L(TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL);
        this.dividerHeight = ioVarAe.o(0.5f);
        ImageButton imageButton = new ImageButton(context);
        this.iz = imageButton;
        imageButton.setImageBitmap(fh.P(context));
        io.a(this.iz, -1, -3158065);
        View view = new View(context);
        this.iA = view;
        view.setBackgroundColor(-5131855);
        addView(this.listView);
        addView(this.iA);
        addView(this.iz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Drawable a(io ioVar, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1, -1});
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-3158065, -3158065});
        if (z) {
            float fL = ioVar.L(8);
            float[] fArr = {fL, fL, fL, fL, 0.0f, 0.0f, 0.0f, 0.0f};
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable2.setCornerRadii(fArr);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        return Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, StateSet.WILD_CARD}, new int[]{io.K(-3158065), io.K(-1)}), stateListDrawable, null) : stateListDrawable;
    }

    public void a(List<bo.a> list, a aVar) {
        if (list == null) {
            return;
        }
        this.listView.setAdapter((ListAdapter) new d(list));
        this.listView.setOnItemClickListener(new c(aVar, list));
        b bVar = new b(aVar);
        this.iz.setOnClickListener(bVar);
        setOnClickListener(bVar);
    }

    public void dS() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 512.0f, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        this.listView.startAnimation(translateAnimation);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax = Math.max((i3 - this.listView.getMeasuredWidth()) / 2, getPaddingLeft());
        this.iz.layout(iMax, (i4 - getPaddingBottom()) - this.iz.getMeasuredHeight(), this.iz.getMeasuredWidth() + iMax, i4 - getPaddingBottom());
        this.iA.layout(iMax, this.iz.getTop() - this.iA.getMeasuredHeight(), this.iA.getMeasuredWidth() + iMax, this.iz.getTop());
        this.listView.layout(iMax, this.iA.getTop() - this.listView.getMeasuredHeight(), this.listView.getMeasuredWidth() + iMax, this.iA.getTop());
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int iMin = (Math.min(size, this.maxWidth) - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        this.iz.measure(iMakeMeasureSpec, paddingTop);
        this.iA.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.dividerHeight, 1073741824));
        this.listView.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec((paddingTop - this.dividerHeight) - this.iz.getMeasuredHeight(), Integer.MIN_VALUE));
        setMeasuredDimension(size, size2);
    }
}
