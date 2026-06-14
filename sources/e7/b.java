package e7;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.utils.Utils;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends ProgressBar implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f54509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Paint f54510b;

    public b(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.f54510b = paint;
        paint.setColor(0);
        a(context);
    }

    void a(Context context) {
        float f10 = getResources().getDisplayMetrics().density;
        int iDpToPx = Utils.dpToPx(context, 8.0f);
        setPadding(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
        c cVar = new c(context);
        this.f54509a = cVar;
        cVar.setStrokeWidth(f10 * 4.0f);
        this.f54509a.setColorSchemeColors(SupportMenu.CATEGORY_MASK);
        this.f54509a.setStrokeCap(Paint.Cap.ROUND);
        setIndeterminateDrawable(this.f54509a);
        setIndeterminate(true);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, this.f54510b);
        super.onDraw(canvas);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f54509a.setCenterRadius((Math.min((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) / 2.0f) - this.f54509a.getStrokeWidth());
    }

    public void setColorSchemeColors(int... iArr) {
        this.f54509a.setColorSchemeColors(iArr);
    }

    public void setProgressBackgroundColor(int i10) {
        this.f54510b.setColor(i10);
    }

    @Override // e7.h
    public void setStyle(@NonNull IabElementStyle iabElementStyle) {
        this.f54509a.setStrokeWidth(iabElementStyle.getStrokeWidth(getContext()).floatValue());
        this.f54509a.setColorSchemeColors(iabElementStyle.getStrokeColor().intValue());
        this.f54510b.setColor(iabElementStyle.getFillColor().intValue());
        postInvalidate();
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.f54510b = paint;
        paint.setColor(0);
        a(context);
    }

    public b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Paint paint = new Paint(1);
        this.f54510b = paint;
        paint.setColor(0);
        a(context);
    }
}
