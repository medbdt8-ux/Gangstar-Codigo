package com.mbridge.msdk.video.dynview.shape;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;

/* JADX INFO: loaded from: classes8.dex */
public class a extends ShapeDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f46235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f46236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f46237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f46238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f46239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f46240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f46241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f46242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f46243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Matrix f46244j;

    public static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RectShape f46245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f46246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f46247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f46248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f46249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f46250f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f46251g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f46252h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f46253i;

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public a build() {
            return new a(this);
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c orientation(int i10) {
            this.f46249e = i10;
            return this;
        }

        private b() {
            this.f46250f = 100;
            this.f46251g = 10;
            this.f46245a = new RectShape();
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(Bitmap bitmap) {
            this.f46247c = bitmap;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c b(Bitmap bitmap) {
            this.f46246b = bitmap;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(boolean z10) {
            this.f46248d = z10;
            return this;
        }

        public c b(float f10) {
            this.f46252h = f10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(float f10) {
            this.f46253i = f10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(int i10) {
            this.f46251g = i10;
            return this;
        }
    }

    public interface c {
        c a(float f10);

        c a(int i10);

        c a(Bitmap bitmap);

        c a(boolean z10);

        c b(Bitmap bitmap);

        a build();

        c orientation(int i10);
    }

    private void a(Canvas canvas) {
        float f10 = this.f46236b / 2.0f;
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, this.f46237c);
        path.lineTo((f10 - this.f46238d) - this.f46239e, this.f46237c);
        path.lineTo((this.f46238d + f10) - this.f46239e, 0.0f);
        if (this.f46242h) {
            try {
                a(canvas, path);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else {
            Bitmap bitmap = this.f46240f;
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    a(canvas, path, this.f46240f);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        Path path2 = new Path();
        path2.moveTo(this.f46238d + f10 + this.f46239e, 0.0f);
        path2.lineTo(this.f46236b, 0.0f);
        path2.lineTo(this.f46236b, this.f46237c);
        path2.lineTo((f10 - this.f46238d) + this.f46239e, this.f46237c);
        if (this.f46242h) {
            try {
                a(canvas, path2);
                return;
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        Bitmap bitmap2 = this.f46241g;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        try {
            a(canvas, path2, this.f46241g);
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    private void b(Canvas canvas) {
        float f10 = this.f46237c / 2.0f;
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, (this.f46238d + f10) - this.f46239e);
        path.lineTo(this.f46236b, (f10 - this.f46238d) - this.f46239e);
        path.lineTo(this.f46236b, 0.0f);
        if (this.f46242h) {
            try {
                a(canvas, path);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else {
            Bitmap bitmap = this.f46240f;
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    a(canvas, path, this.f46240f);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        Path path2 = new Path();
        path2.moveTo(0.0f, this.f46238d + f10 + this.f46239e);
        path2.lineTo(0.0f, this.f46237c);
        path2.lineTo(this.f46236b, this.f46237c);
        path2.lineTo(this.f46236b, (f10 - this.f46238d) + this.f46239e);
        if (this.f46242h) {
            try {
                a(canvas, path2);
                return;
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        Bitmap bitmap2 = this.f46241g;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        try {
            a(canvas, path2, this.f46241g);
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f46235a == 1) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    private a(b bVar) {
        super(bVar.f46245a);
        this.f46242h = false;
        this.f46240f = bVar.f46246b;
        this.f46241g = bVar.f46247c;
        this.f46242h = bVar.f46248d;
        this.f46235a = bVar.f46249e;
        this.f46238d = bVar.f46250f;
        this.f46239e = bVar.f46251g;
        this.f46236b = bVar.f46252h;
        this.f46237c = bVar.f46253i;
        Paint paint = new Paint();
        this.f46243i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f46243i.setAntiAlias(true);
        this.f46244j = new Matrix();
    }

    private void a(Canvas canvas, Path path, Bitmap bitmap) {
        if (canvas == null || path == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            float fMax = Math.max(this.f46236b / bitmap.getWidth(), this.f46237c / bitmap.getHeight());
            if (this.f46244j == null) {
                this.f46244j = new Matrix();
            }
            this.f46244j.reset();
            this.f46244j.preScale(fMax, fMax);
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(this.f46244j);
        this.f46243i.setShader(bitmapShader);
        canvas.drawPath(path, this.f46243i);
    }

    private void a(Canvas canvas, Path path) {
        this.f46243i.setColor(Color.parseColor("#40EAEAEA"));
        canvas.drawPath(path, this.f46243i);
    }

    public static b a() {
        return new b();
    }
}
