package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f24432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f24433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24434c;

    public interface b {
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f24435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f24436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f24437c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f24438e;

        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f24438e = false;
            AspectRatioFrameLayout.a(AspectRatioFrameLayout.this);
        }

        public void scheduleUpdate(float f10, float f11, boolean z10) {
            this.f24435a = f10;
            this.f24436b = f11;
            this.f24437c = z10;
            if (this.f24438e) {
                return;
            }
            this.f24438e = true;
            AspectRatioFrameLayout.this.post(this);
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    static /* synthetic */ b a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f24434c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        float f10;
        float f11;
        super.onMeasure(i10, i11);
        if (this.f24433b <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth;
        float f13 = measuredHeight;
        float f14 = f12 / f13;
        float f15 = (this.f24433b / f14) - 1.0f;
        if (Math.abs(f15) <= 0.01f) {
            this.f24432a.scheduleUpdate(this.f24433b, f14, false);
            return;
        }
        int i12 = this.f24434c;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    f10 = this.f24433b;
                } else if (i12 == 4) {
                    if (f15 > 0.0f) {
                        f10 = this.f24433b;
                    } else {
                        f11 = this.f24433b;
                    }
                }
                measuredWidth = (int) (f13 * f10);
            } else {
                f11 = this.f24433b;
            }
            measuredHeight = (int) (f12 / f11);
        } else if (f15 > 0.0f) {
            f11 = this.f24433b;
            measuredHeight = (int) (f12 / f11);
        } else {
            f10 = this.f24433b;
            measuredWidth = (int) (f13 * f10);
        }
        this.f24432a.scheduleUpdate(this.f24433b, f14, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f10) {
        if (this.f24433b != f10) {
            this.f24433b = f10;
            requestLayout();
        }
    }

    public void setAspectRatioListener(@Nullable b bVar) {
    }

    public void setResizeMode(int i10) {
        if (this.f24434c != i10) {
            this.f24434c = i10;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24434c = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.f24597a, 0, 0);
            try {
                this.f24434c = typedArrayObtainStyledAttributes.getInt(R$styleable.f24599b, 0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f24432a = new c();
    }
}
