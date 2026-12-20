package com.my.target;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hc extends LinearSnapHelper {
    private int gravity;
    private OrientationHelper mE;
    private OrientationHelper mF;
    private RecyclerView mG;
    private boolean mA = false;
    private float mB = 60.0f;
    private int mC = -1;
    private float mD = -1.0f;
    private final DecelerateInterpolator mz = new DecelerateInterpolator(1.7f);

    public hc(int i) {
        this.gravity = i;
    }

    private int a(View view, OrientationHelper orientationHelper) {
        boolean z = this.mA;
        int decoratedStart = orientationHelper.getDecoratedStart(view);
        return (z || decoratedStart >= orientationHelper.getStartAfterPadding() / 2) ? decoratedStart - orientationHelper.getStartAfterPadding() : decoratedStart;
    }

    private View a(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i, boolean z) {
        View view = null;
        if (layoutManager.getChildCount() != 0 && (layoutManager instanceof LinearLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (z && a(linearLayoutManager)) {
                return null;
            }
            int i2 = Integer.MAX_VALUE;
            int startAfterPadding = layoutManager.getClipToPadding() ? orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2) : orientationHelper.getEnd() / 2;
            boolean z2 = i == 8388611;
            for (int i3 = 0; i3 < linearLayoutManager.getChildCount(); i3++) {
                View childAt = linearLayoutManager.getChildAt(i3);
                int iAbs = Math.abs(z2 ? !this.mA ? orientationHelper.getDecoratedStart(childAt) : orientationHelper.getStartAfterPadding() - orientationHelper.getDecoratedStart(childAt) : (orientationHelper.getDecoratedStart(childAt) + (orientationHelper.getDecoratedMeasurement(childAt) / 2)) - startAfterPadding);
                if (iAbs < i2) {
                    view = childAt;
                    i2 = iAbs;
                }
            }
        }
        return view;
    }

    private View a(RecyclerView.LayoutManager layoutManager, boolean z) {
        OrientationHelper orientationHelperA;
        OrientationHelper orientationHelperA2;
        int i = this.gravity;
        if (i == 17) {
            return a(layoutManager, b(layoutManager), 17, z);
        }
        if (i != 48) {
            if (i == 80) {
                orientationHelperA2 = a(layoutManager);
            } else if (i == 8388611) {
                orientationHelperA = b(layoutManager);
            } else {
                if (i != 8388613) {
                    return null;
                }
                orientationHelperA2 = b(layoutManager);
            }
            return a(layoutManager, orientationHelperA2, GravityCompat.END, z);
        }
        orientationHelperA = a(layoutManager);
        return a(layoutManager, orientationHelperA, GravityCompat.START, z);
    }

    private OrientationHelper a(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.mE;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.mE = OrientationHelper.createVerticalHelper(layoutManager);
        }
        return this.mE;
    }

    private boolean a(LinearLayoutManager linearLayoutManager) {
        if ((!linearLayoutManager.getReverseLayout() && this.gravity == 8388611) || ((linearLayoutManager.getReverseLayout() && this.gravity == 8388613) || ((!linearLayoutManager.getReverseLayout() && this.gravity == 48) || (linearLayoutManager.getReverseLayout() && this.gravity == 80)))) {
            return linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1;
        }
        if (this.gravity == 17) {
            return linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0 || linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1;
        }
        return linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0;
    }

    private int b(View view, OrientationHelper orientationHelper) {
        int decoratedEnd;
        int endAfterPadding;
        if (this.mA) {
            decoratedEnd = orientationHelper.getDecoratedEnd(view);
            endAfterPadding = orientationHelper.getEndAfterPadding();
        } else {
            int decoratedEnd2 = orientationHelper.getDecoratedEnd(view);
            if (decoratedEnd2 < orientationHelper.getEnd() - ((orientationHelper.getEnd() - orientationHelper.getEndAfterPadding()) / 2)) {
                return decoratedEnd2 - orientationHelper.getEndAfterPadding();
            }
            decoratedEnd = orientationHelper.getDecoratedEnd(view);
            endAfterPadding = orientationHelper.getEnd();
        }
        return decoratedEnd - endAfterPadding;
    }

    private OrientationHelper b(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.mF;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.mF = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.mF;
    }

    private int eo() {
        int width;
        RecyclerView recyclerView = this.mG;
        if (recyclerView == null) {
            return Integer.MAX_VALUE;
        }
        if (this.mD == -1.0f) {
            int i = this.mC;
            if (i != -1) {
                return i;
            }
            return Integer.MAX_VALUE;
        }
        if (this.mE != null) {
            width = recyclerView.getHeight();
        } else {
            if (this.mF == null) {
                return Integer.MAX_VALUE;
            }
            width = recyclerView.getWidth();
        }
        return (int) (width * this.mD);
    }

    private void j(Boolean bool) {
        RecyclerView.LayoutManager layoutManager;
        View viewA;
        RecyclerView recyclerView = this.mG;
        if (recyclerView == null || recyclerView.getLayoutManager() == null || (viewA = a((layoutManager = this.mG.getLayoutManager()), false)) == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = calculateDistanceToFinalSnap(layoutManager, viewA);
        if (bool.booleanValue()) {
            this.mG.smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
        } else {
            this.mG.scrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
        }
    }

    public void a(int i, Boolean bool) {
        if (this.gravity != i) {
            this.gravity = i;
            j(bool);
        }
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
            this.mG = recyclerView;
        } else {
            this.mG = null;
        }
        try {
            super.attachToRecyclerView(recyclerView);
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        int i = this.gravity;
        if (i == 17) {
            return super.calculateDistanceToFinalSnap(layoutManager, view);
        }
        int[] iArr = new int[2];
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return iArr;
        }
        OrientationHelper orientationHelperB = b((LinearLayoutManager) layoutManager);
        if (i == 8388611) {
            iArr[0] = a(view, orientationHelperB);
        } else {
            iArr[0] = b(view, orientationHelperB);
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int[] calculateScrollDistance(int i, int i2) {
        if (this.mG == null || ((this.mE == null && this.mF == null) || (this.mC == -1 && this.mD == -1.0f))) {
            return super.calculateScrollDistance(i, i2);
        }
        Scroller scroller = new Scroller(this.mG.getContext(), new DecelerateInterpolator());
        int iEo = eo();
        int i3 = -iEo;
        scroller.fling(0, 0, i, i2, i3, iEo, i3, iEo);
        return new int[]{scroller.getFinalX(), scroller.getFinalY()};
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public RecyclerView.SmoothScroller createScroller(RecyclerView.LayoutManager layoutManager) {
        RecyclerView recyclerView;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (recyclerView = this.mG) == null) {
            return null;
        }
        return new LinearSmoothScroller(recyclerView.getContext()) { // from class: com.my.target.hc.1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return hc.this.mB / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected int calculateTimeForDeceleration(int i) {
                double dCalculateTimeForScrolling = calculateTimeForScrolling(i);
                Double.isNaN(dCalculateTimeForScrolling);
                return (int) Math.ceil(dCalculateTimeForScrolling / 0.3d);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            protected void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                if (hc.this.mG == null || hc.this.mG.getLayoutManager() == null) {
                    return;
                }
                hc hcVar = hc.this;
                int[] iArrCalculateDistanceToFinalSnap = hcVar.calculateDistanceToFinalSnap(hcVar.mG.getLayoutManager(), view);
                int i = iArrCalculateDistanceToFinalSnap[0];
                int i2 = iArrCalculateDistanceToFinalSnap[1];
                int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                if (iCalculateTimeForDeceleration > 0) {
                    action.update(i, i2, iCalculateTimeForDeceleration, hc.this.mz);
                }
            }
        };
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        return a(layoutManager, true);
    }

    public void setGravity(int i) {
        a(i, (Boolean) true);
    }

    public void smoothScrollToPosition(int i) {
        RecyclerView recyclerView;
        RecyclerView.SmoothScroller smoothScrollerCreateScroller;
        if (i == -1 || (recyclerView = this.mG) == null || recyclerView.getLayoutManager() == null || (smoothScrollerCreateScroller = createScroller(this.mG.getLayoutManager())) == null) {
            return;
        }
        smoothScrollerCreateScroller.setTargetPosition(i);
        this.mG.getLayoutManager().startSmoothScroll(smoothScrollerCreateScroller);
    }
}
