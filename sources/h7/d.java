package h7;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e7.h;
import io.bidmachine.iab.utils.Assets;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.utils.Utils;

/* JADX INFO: loaded from: classes9.dex */
public class d extends View implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f55031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f55032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f55033c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55035f;

    public d(@NonNull Context context) {
        super(context);
        this.f55031a = new Paint(1);
        this.f55032b = 0.0f;
        this.f55033c = 15.0f;
        this.f55034e = Assets.f56723a;
        this.f55035f = 0;
        a();
    }

    private void a() {
        this.f55033c = Utils.dpToPx(getContext(), 4.0f);
    }

    public void changePercentage(float f10) {
        this.f55032b = f10;
        postInvalidate();
    }

    public int getLineColor() {
        return this.f55034e;
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float measuredHeight = (getMeasuredHeight() / 2.0f) + getPaddingTop();
        this.f55031a.setStrokeWidth(this.f55033c);
        this.f55031a.setColor(this.f55035f);
        canvas.drawLine(getPaddingLeft(), measuredHeight, getPaddingLeft() + width, measuredHeight, this.f55031a);
        this.f55031a.setColor(this.f55034e);
        canvas.drawLine(getPaddingLeft(), measuredHeight, getPaddingLeft() + ((width * this.f55032b) / 100.0f), measuredHeight, this.f55031a);
    }

    @Override // e7.h
    public void setStyle(@NonNull IabElementStyle iabElementStyle) {
        this.f55034e = iabElementStyle.getStrokeColor().intValue();
        this.f55035f = iabElementStyle.getFillColor().intValue();
        this.f55033c = iabElementStyle.getStrokeWidth(getContext()).floatValue();
        setAlpha(iabElementStyle.getOpacity().floatValue());
        postInvalidate();
    }

    public d(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55031a = new Paint(1);
        this.f55032b = 0.0f;
        this.f55033c = 15.0f;
        this.f55034e = Assets.f56723a;
        this.f55035f = 0;
        a();
    }
}
