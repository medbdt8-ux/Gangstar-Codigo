package e7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.utils.Utils;

/* JADX INFO: loaded from: classes9.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View.OnClickListener f54543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected View f54544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected IabElementStyle f54545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54546d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f54547e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Animator.AnimatorListener f54548f = new b();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f54546d = false;
            i iVar = i.this;
            View view = iVar.f54544b;
            if (view == null || iVar.f54545c == null) {
                return;
            }
            view.animate().alpha(0.0f).setDuration(400L).setListener(i.this.f54548f).withLayer();
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            animator.removeAllListeners();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            View view = i.this.f54544b;
            if (view != null) {
                view.setClickable(view.getAlpha() != 0.0f);
            }
        }
    }

    public i(@Nullable View.OnClickListener onClickListener) {
        this.f54543a = onClickListener;
    }

    public void attach(@NonNull Context context, @NonNull ViewGroup viewGroup, @Nullable IabElementStyle iabElementStyle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        IabElementStyle iabElementStyle2;
        IabElementStyle iabElementStyleCopyWith = h(context, iabElementStyle).copyWith(iabElementStyle);
        if (!iabElementStyleCopyWith.isVisible().booleanValue()) {
            detach();
            return;
        }
        if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b(context, iabElementStyleCopyWith));
            iabElementStyleCopyWith.applyAlignment(layoutParams);
            marginLayoutParams = layoutParams;
        } else {
            if (!(viewGroup instanceof RelativeLayout)) {
                throw new IllegalArgumentException("Parent should be instance of FrameLayout or RelativeLayout");
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(b(context, iabElementStyleCopyWith));
            iabElementStyleCopyWith.applyRelativeAlignment(layoutParams2);
            marginLayoutParams = layoutParams2;
        }
        iabElementStyleCopyWith.applyMargin(context, marginLayoutParams);
        View view = this.f54544b;
        if (view == null || (iabElementStyle2 = this.f54545c) == null || e(view, iabElementStyle2, iabElementStyleCopyWith)) {
            Utils.removeFromParent(this.f54544b);
            View viewG = g(context, iabElementStyleCopyWith);
            this.f54544b = viewG;
            viewGroup.addView(viewG, marginLayoutParams);
        } else {
            this.f54544b.setLayoutParams(marginLayoutParams);
            this.f54544b.setVisibility(0);
        }
        this.f54544b.setAlpha(iabElementStyleCopyWith.getOpacity().floatValue());
        iabElementStyleCopyWith.applyPadding(context, this.f54544b);
        this.f54544b.setOnClickListener(this.f54543a);
        this.f54545c = iabElementStyleCopyWith;
        d(this.f54544b, iabElementStyleCopyWith);
        c(context, this.f54544b, iabElementStyleCopyWith);
    }

    protected ViewGroup.MarginLayoutParams b(Context context, IabElementStyle iabElementStyle) {
        return new ViewGroup.MarginLayoutParams(iabElementStyle.getWidth(context).intValue(), iabElementStyle.getHeight(context).intValue());
    }

    public void bringToFront() {
        View view = this.f54544b;
        if (view != null) {
            view.bringToFront();
        }
    }

    public void cancelHide() {
        this.f54546d = false;
        View view = this.f54544b;
        if (view == null || this.f54545c == null) {
            return;
        }
        view.animate().cancel();
        this.f54544b.removeCallbacks(this.f54547e);
        this.f54544b.setClickable(true);
        this.f54544b.setAlpha(this.f54545c.getOpacity().floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void d(View view, IabElementStyle iabElementStyle) {
        if (view instanceof h) {
            ((h) view).setStyle(iabElementStyle);
        }
    }

    public void detach() {
        if (this.f54544b != null) {
            cancelHide();
            Utils.removeFromParent(this.f54544b);
            this.f54544b = null;
            this.f54545c = null;
        }
    }

    protected boolean e(View view, IabElementStyle iabElementStyle, IabElementStyle iabElementStyle2) {
        return !TextUtils.equals(iabElementStyle.getStyle(), iabElementStyle2.getStyle());
    }

    abstract View g(Context context, IabElementStyle iabElementStyle);

    @Nullable
    @VisibleForTesting
    public View getCachedView() {
        return this.f54544b;
    }

    protected abstract IabElementStyle h(Context context, IabElementStyle iabElementStyle);

    public void invalidate() {
        View view;
        if (!isAttached() || (view = this.f54544b) == null || this.f54545c == null) {
            return;
        }
        c(view.getContext(), this.f54544b, this.f54545c);
    }

    public boolean isAttached() {
        return this.f54544b != null;
    }

    public void setVisibility(int i10) {
        View view = this.f54544b;
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    public void toggleHide() {
        IabElementStyle iabElementStyle;
        Float hideAfter;
        if (this.f54546d || this.f54544b == null || (iabElementStyle = this.f54545c) == null || (hideAfter = iabElementStyle.getHideAfter()) == null || hideAfter.floatValue() == 0.0f) {
            return;
        }
        this.f54546d = true;
        this.f54544b.postDelayed(this.f54547e, (long) (hideAfter.floatValue() * 1000.0f));
    }

    public void toggleShow() {
        if (this.f54544b == null || this.f54545c == null) {
            return;
        }
        cancelHide();
        toggleHide();
    }

    protected void c(Context context, View view, IabElementStyle iabElementStyle) {
    }
}
