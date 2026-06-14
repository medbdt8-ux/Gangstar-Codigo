package io.didomi.sdk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ac extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f65200e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f65201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f65202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final ColorDrawable f65203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f65204d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ ac(Context context, ok okVar, boolean z10, boolean z11, int i10, kotlin.jvm.internal.l lVar) {
        this(context, okVar, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11);
    }

    private final boolean a(RecyclerView.ViewHolder viewHolder) {
        if ((viewHolder instanceof bc) || (viewHolder instanceof gb)) {
            return true;
        }
        return ((viewHolder instanceof kb) && this.f65201a) || (viewHolder instanceof cc);
    }

    private final boolean b(RecyclerView.ViewHolder viewHolder) {
        return (viewHolder instanceof cc) && this.f65202b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(@NotNull Canvas canvas, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int paddingStart = parent.getPaddingStart() + this.f65204d;
        int width = (parent.getWidth() - parent.getPaddingEnd()) - this.f65204d;
        int childCount = parent.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = parent.getChildAt(i10);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            RecyclerView.ViewHolder childViewHolder = parent.getChildViewHolder(childAt);
            Intrinsics.checkNotNull(childViewHolder);
            if (a(childViewHolder)) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin;
                this.f65203c.setBounds(paddingStart, bottom, width, bottom + 1);
                this.f65203c.draw(canvas);
            }
            if (b(childViewHolder)) {
                int top = childAt.getTop();
                this.f65203c.setBounds(paddingStart, top, width, top + 1);
                this.f65203c.draw(canvas);
            }
        }
    }

    public ac(@NotNull Context context, @NotNull ok themeProvider, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f65201a = z10;
        this.f65202b = z11;
        this.f65203c = new ColorDrawable(ContextCompat.getColor(context, themeProvider.t() ? R.color.didomi_dark_divider : R.color.didomi_light_divider));
        this.f65204d = context.getResources().getDimensionPixelSize(R.dimen.didomi_list_item_horizontal_padding);
    }
}
