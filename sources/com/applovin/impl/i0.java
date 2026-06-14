package com.applovin.impl;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.firebase.dynamiclinks.DynamicLink;

/* JADX INFO: loaded from: classes3.dex */
public class i0 extends View {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f7562w = Color.rgb(66, 145, 241);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f7563x = Color.rgb(66, 145, 241);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f7564y = Color.rgb(66, 145, 241);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f7565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f7566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Paint f7567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f7568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f7569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f7574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f7575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f7576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f7577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f7578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f7579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f7580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f7581q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f7582r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f7583s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f7584t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f7585u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f7586v;

    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static float c(Resources resources, float f10) {
            return (f10 * resources.getDisplayMetrics().density) + 0.5f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static float d(Resources resources, float f10) {
            return f10 * resources.getDisplayMetrics().scaledDensity;
        }
    }

    public i0(Context context) {
        this(context, null);
    }

    private float getProgressAngle() {
        return (getProgress() / this.f7574j) * 360.0f;
    }

    protected void a() {
        this.f7575k = f7562w;
        this.f7571g = f7563x;
        this.f7570f = this.f7584t;
        setMax(100);
        setProgress(0);
        this.f7576l = this.f7583s;
        this.f7577m = 0;
        this.f7580p = this.f7585u;
        this.f7572h = f7564y;
    }

    protected void b() {
        TextPaint textPaint = new TextPaint();
        this.f7567c = textPaint;
        textPaint.setColor(this.f7571g);
        this.f7567c.setTextSize(this.f7570f);
        this.f7567c.setAntiAlias(true);
        TextPaint textPaint2 = new TextPaint();
        this.f7568d = textPaint2;
        textPaint2.setColor(this.f7572h);
        this.f7568d.setTextSize(this.f7580p);
        this.f7568d.setAntiAlias(true);
        Paint paint = new Paint();
        this.f7565a = paint;
        paint.setColor(this.f7575k);
        this.f7565a.setStyle(Paint.Style.STROKE);
        this.f7565a.setAntiAlias(true);
        this.f7565a.setStrokeWidth(this.f7576l);
        Paint paint2 = new Paint();
        this.f7566b = paint2;
        paint2.setColor(this.f7577m);
        this.f7566b.setAntiAlias(true);
    }

    public int getFinishedStrokeColor() {
        return this.f7575k;
    }

    public float getFinishedStrokeWidth() {
        return this.f7576l;
    }

    public int getInnerBackgroundColor() {
        return this.f7577m;
    }

    public String getInnerBottomText() {
        return this.f7581q;
    }

    public int getInnerBottomTextColor() {
        return this.f7572h;
    }

    public float getInnerBottomTextSize() {
        return this.f7580p;
    }

    public int getMax() {
        return this.f7574j;
    }

    public String getPrefixText() {
        return this.f7578n;
    }

    public int getProgress() {
        return this.f7573i;
    }

    public String getSuffixText() {
        return this.f7579o;
    }

    public int getTextColor() {
        return this.f7571g;
    }

    public float getTextSize() {
        return this.f7570f;
    }

    @Override // android.view.View
    public void invalidate() {
        b();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f10 = this.f7576l;
        this.f7569e.set(f10, f10, getWidth() - f10, getHeight() - f10);
        float width = getWidth();
        float f11 = this.f7576l;
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((width - f11) + f11) / 2.0f, this.f7566b);
        canvas.drawArc(this.f7569e, 270.0f, -getProgressAngle(), false, this.f7565a);
        String str = this.f7578n + this.f7573i + this.f7579o;
        if (!TextUtils.isEmpty(str)) {
            canvas.drawText(str, (getWidth() - this.f7567c.measureText(str)) / 2.0f, (getWidth() - (this.f7567c.descent() + this.f7567c.ascent())) / 2.0f, this.f7567c);
        }
        if (TextUtils.isEmpty(getInnerBottomText())) {
            return;
        }
        this.f7568d.setTextSize(this.f7580p);
        canvas.drawText(getInnerBottomText(), (getWidth() - this.f7568d.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.f7582r) - ((this.f7567c.descent() + this.f7567c.ascent()) / 2.0f), this.f7568d);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(a(i10), a(i11));
        this.f7582r = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f7571g = bundle.getInt("text_color");
        this.f7570f = bundle.getFloat("text_size");
        this.f7580p = bundle.getFloat("inner_bottom_text_size");
        this.f7581q = bundle.getString("inner_bottom_text");
        this.f7572h = bundle.getInt("inner_bottom_text_color");
        this.f7575k = bundle.getInt("finished_stroke_color");
        this.f7576l = bundle.getFloat("finished_stroke_width");
        this.f7577m = bundle.getInt("inner_background_color");
        b();
        setMax(bundle.getInt("max"));
        setProgress(bundle.getInt("progress"));
        this.f7578n = bundle.getString("prefix");
        this.f7579o = bundle.getString(DynamicLink.Builder.KEY_SUFFIX);
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        bundle.putFloat("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putString("inner_bottom_text", getInnerBottomText());
        bundle.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt("max", getMax());
        bundle.putInt("progress", getProgress());
        bundle.putString(DynamicLink.Builder.KEY_SUFFIX, getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        return bundle;
    }

    public void setFinishedStrokeColor(int i10) {
        this.f7575k = i10;
        invalidate();
    }

    public void setFinishedStrokeWidth(float f10) {
        this.f7576l = f10;
        invalidate();
    }

    public void setInnerBackgroundColor(int i10) {
        this.f7577m = i10;
        invalidate();
    }

    public void setInnerBottomText(String str) {
        this.f7581q = str;
        invalidate();
    }

    public void setInnerBottomTextColor(int i10) {
        this.f7572h = i10;
        invalidate();
    }

    public void setInnerBottomTextSize(float f10) {
        this.f7580p = f10;
        invalidate();
    }

    public void setMax(int i10) {
        if (i10 > 0) {
            this.f7574j = i10;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.f7578n = str;
        invalidate();
    }

    public void setProgress(int i10) {
        this.f7573i = i10;
        if (i10 > getMax()) {
            this.f7573i %= getMax();
        }
        invalidate();
    }

    public void setSuffixText(String str) {
        this.f7579o = str;
        invalidate();
    }

    public void setTextColor(int i10) {
        this.f7571g = i10;
        invalidate();
    }

    public void setTextSize(float f10) {
        this.f7570f = f10;
        invalidate();
    }

    public i0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public i0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f7569e = new RectF();
        this.f7573i = 0;
        this.f7578n = "";
        this.f7579o = "";
        this.f7581q = "";
        this.f7584t = a.d(getResources(), 14.0f);
        this.f7586v = (int) a.c(getResources(), 100.0f);
        this.f7583s = a.c(getResources(), 4.0f);
        this.f7585u = a.d(getResources(), 18.0f);
        a();
        b();
    }

    private int a(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        int i11 = this.f7586v;
        return mode == Integer.MIN_VALUE ? Math.min(i11, size) : i11;
    }
}
