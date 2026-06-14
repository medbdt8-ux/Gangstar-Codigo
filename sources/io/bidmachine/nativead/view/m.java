package io.bidmachine.nativead.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.utils.ViewHelper;

/* JADX INFO: loaded from: classes9.dex */
class m extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final FrameLayout f63492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final o f63493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    View f63494c;

    public m(@NonNull Context context) {
        this(context, null);
    }

    protected void a(ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        super.removeView(this.f63492a);
        ViewHelper.removeViewFromParent(this.f63492a);
        ViewHelper.removeViewFromParent(viewGroup);
        c();
        super.addView(viewGroup, 0, layoutParams);
        viewGroup.addView(this.f63492a, 0, layoutParams);
        this.f63494c = viewGroup;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        FrameLayout frameLayout = this.f63492a;
        if (view != frameLayout) {
            frameLayout.addView(view);
        } else {
            super.addView(view);
        }
    }

    protected void b() {
        if (this.f63494c != null) {
            ViewHelper.removeViewFromParent(this.f63492a);
            c();
            super.addView(this.f63492a, 0, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View view) {
        this.f63492a.bringChildToFront(view);
    }

    protected void c() {
        View view = this.f63494c;
        if (view != null) {
            super.removeView(view);
            this.f63494c = null;
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        this.f63492a.removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.f63494c) {
            c();
        } else {
            this.f63492a.removeView(view);
        }
    }

    public m(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public m(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public m(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f63492a = frameLayout;
        o oVar = new o(context);
        this.f63493b = oVar;
        super.addView(frameLayout, -1, new FrameLayout.LayoutParams(-1, -1));
        super.addView(oVar, -1, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        FrameLayout frameLayout = this.f63492a;
        if (view != frameLayout) {
            frameLayout.addView(view, i10);
        } else {
            super.addView(view, i10);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, int i11) {
        FrameLayout frameLayout = this.f63492a;
        if (view != frameLayout) {
            frameLayout.addView(view, i10, i11);
        } else {
            super.addView(view, i10, i11);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = this.f63492a;
        if (view != frameLayout) {
            frameLayout.addView(view, layoutParams);
        } else {
            super.addView(view, layoutParams);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = this.f63492a;
        if (view != frameLayout) {
            frameLayout.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }
}
