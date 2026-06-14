package io.didomi.sdk;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class r7 extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f67485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final oc.l f67486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Pair<Integer, ? extends RecyclerView.ViewHolder> f67487c;

    public static final class a extends RecyclerView.AdapterDataObserver {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            r7.this.f67487c = null;
        }
    }

    public static final class b extends RecyclerView.SimpleOnItemTouchListener {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public boolean onInterceptTouchEvent(@NotNull RecyclerView recyclerView, @NotNull MotionEvent motionEvent) {
            RecyclerView.ViewHolder viewHolder;
            View view;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            if (motionEvent.getAction() == 0) {
                float y10 = motionEvent.getY();
                Pair pair = r7.this.f67487c;
                if (y10 <= ((pair == null || (viewHolder = (RecyclerView.ViewHolder) pair.getSecond()) == null || (view = viewHolder.itemView) == null) ? 0 : view.getBottom())) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final class c implements View.OnLayoutChangeListener {
        public c() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            Intrinsics.checkNotNull(view);
            r7.this.f67487c = null;
        }
    }

    public /* synthetic */ r7(RecyclerView recyclerView, boolean z10, oc.l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this(recyclerView, (i10 & 2) != 0 ? false : z10, lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(@NotNull Canvas c10, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        int childAdapterPosition;
        View viewA;
        View viewA2;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDrawOver(c10, parent, state);
        View childAt = parent.getChildAt(0);
        if (childAt == null || (childAdapterPosition = parent.getChildAdapterPosition(childAt)) == -1 || (viewA = a(childAdapterPosition, parent)) == null || (viewA2 = a(parent, viewA.getBottom() + parent.getPaddingTop())) == null) {
            return;
        }
        if (((Boolean) this.f67486b.invoke(Integer.valueOf(parent.getChildAdapterPosition(viewA2)))).booleanValue()) {
            a(c10, viewA, viewA2, parent.getPaddingTop(), parent);
        } else {
            a(c10, viewA, parent.getPaddingTop(), parent);
        }
    }

    public r7(@NotNull RecyclerView parent, boolean z10, @NotNull oc.l isHeader) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(isHeader, "isHeader");
        this.f67485a = z10;
        this.f67486b = isHeader;
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(new a());
        }
        parent.addOnLayoutChangeListener(new c());
        parent.addOnItemTouchListener(new b());
    }

    private final View a(int i10, RecyclerView recyclerView) {
        int iA;
        RecyclerView.Adapter adapter;
        Pair<Integer, ? extends RecyclerView.ViewHolder> pair;
        RecyclerView.ViewHolder second;
        RecyclerView.ViewHolder second2;
        if (recyclerView.getAdapter() != null && (iA = a(i10)) != -1 && (adapter = recyclerView.getAdapter()) != null) {
            int itemViewType = adapter.getItemViewType(iA);
            Pair<Integer, ? extends RecyclerView.ViewHolder> pair2 = this.f67487c;
            if (pair2 != null && pair2.getFirst().intValue() == iA && (pair = this.f67487c) != null && (second = pair.getSecond()) != null && second.getItemViewType() == itemViewType) {
                Pair<Integer, ? extends RecyclerView.ViewHolder> pair3 = this.f67487c;
                if (pair3 == null || (second2 = pair3.getSecond()) == null) {
                    return null;
                }
                return second2.itemView;
            }
            RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
            RecyclerView.ViewHolder viewHolderCreateViewHolder = adapter2 != null ? adapter2.createViewHolder(recyclerView, itemViewType) : null;
            if (viewHolderCreateViewHolder != null) {
                RecyclerView.Adapter adapter3 = recyclerView.getAdapter();
                if (adapter3 != null) {
                    adapter3.onBindViewHolder(viewHolderCreateViewHolder, iA);
                }
                View itemView = viewHolderCreateViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                a(recyclerView, itemView);
                this.f67487c = TuplesKt.to(Integer.valueOf(iA), viewHolderCreateViewHolder);
            }
            if (viewHolderCreateViewHolder != null) {
                return viewHolderCreateViewHolder.itemView;
            }
        }
        return null;
    }

    private final void a(Canvas canvas, View view, int i10, RecyclerView recyclerView) {
        int iSave = canvas.save();
        canvas.translate(recyclerView.getPaddingStart(), i10);
        try {
            view.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    private final View a(RecyclerView recyclerView, int i10) {
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView.getChildAt(i11);
            Rect rect = new Rect();
            recyclerView.getDecoratedBoundsWithMargins(childAt, rect);
            if (rect.bottom > i10 && rect.top <= i10) {
                return childAt;
            }
        }
        return null;
    }

    private final void a(ViewGroup viewGroup, View view) {
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824), viewGroup.getPaddingStart() + viewGroup.getPaddingEnd(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), 0), viewGroup.getPaddingTop() + viewGroup.getPaddingBottom(), view.getLayoutParams().height));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    private final int a(int i10) {
        while (!((Boolean) this.f67486b.invoke(Integer.valueOf(i10))).booleanValue()) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
        }
        return i10;
    }

    private final void a(Canvas canvas, View view, View view2, int i10, RecyclerView recyclerView) {
        int iSave = canvas.save();
        try {
            if (!this.f67485a) {
                canvas.clipRect(recyclerView.getPaddingStart(), i10, canvas.getWidth() - recyclerView.getPaddingEnd(), view.getHeight() + i10);
            } else {
                canvas.saveLayerAlpha(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), (int) (((view2.getTop() - i10) / view2.getHeight()) * 255));
            }
            canvas.translate(recyclerView.getPaddingStart(), view2.getTop() - view.getHeight());
            view.draw(canvas);
            if (this.f67485a) {
                canvas.restore();
            }
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }
}
