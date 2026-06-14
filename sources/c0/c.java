package c0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import c0.g;
import com.bumptech.glide.Glide;
import com.bumptech.glide.util.Preconditions;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable, Animatable2Compat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f5000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5002c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Paint f5008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f5009k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f5010l;

    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f5011a;

        a(g gVar) {
            this.f5011a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    @Deprecated
    public c(Context context, r.a aVar, t.d dVar, s.g gVar, int i10, int i11, Bitmap bitmap) {
        this(context, aVar, gVar, i10, i11, bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback a() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect b() {
        if (this.f5009k == null) {
            this.f5009k = new Rect();
        }
        return this.f5009k;
    }

    private Paint c() {
        if (this.f5008j == null) {
            this.f5008j = new Paint(2);
        }
        return this.f5008j;
    }

    private void d() {
        List list = this.f5010l;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((Animatable2Compat.AnimationCallback) this.f5010l.get(i10)).onAnimationEnd(this);
            }
        }
    }

    private void e() {
        this.f5005g = 0;
    }

    private void f() {
        Preconditions.checkArgument(!this.f5003e, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f5000a.f5011a.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f5001b) {
                return;
            }
            this.f5001b = true;
            this.f5000a.f5011a.u(this);
            invalidateSelf();
        }
    }

    private void g() {
        this.f5001b = false;
        this.f5000a.f5011a.v(this);
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void clearAnimationCallbacks() {
        List list = this.f5010l;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f5003e) {
            return;
        }
        if (this.f5007i) {
            Gravity.apply(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), b());
            this.f5007i = false;
        }
        canvas.drawBitmap(this.f5000a.f5011a.c(), (Rect) null, b(), c());
    }

    public ByteBuffer getBuffer() {
        return this.f5000a.f5011a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f5000a;
    }

    public Bitmap getFirstFrame() {
        return this.f5000a.f5011a.e();
    }

    public int getFrameCount() {
        return this.f5000a.f5011a.f();
    }

    public int getFrameIndex() {
        return this.f5000a.f5011a.d();
    }

    public s.g getFrameTransformation() {
        return this.f5000a.f5011a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f5000a.f5011a.i();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f5000a.f5011a.m();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int getSize() {
        return this.f5000a.f5011a.l();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f5001b;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f5007i = true;
    }

    @Override // c0.g.b
    public void onFrameReady() {
        if (a() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (getFrameIndex() == getFrameCount() - 1) {
            this.f5005g++;
        }
        int i10 = this.f5006h;
        if (i10 == -1 || this.f5005g < i10) {
            return;
        }
        d();
        stop();
    }

    public void recycle() {
        this.f5003e = true;
        this.f5000a.f5011a.a();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void registerAnimationCallback(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        if (animationCallback == null) {
            return;
        }
        if (this.f5010l == null) {
            this.f5010l = new ArrayList();
        }
        this.f5010l.add(animationCallback);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c().setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        c().setColorFilter(colorFilter);
    }

    public void setFrameTransformation(s.g gVar, Bitmap bitmap) {
        this.f5000a.f5011a.q(gVar, bitmap);
    }

    public void setLoopCount(int i10) {
        if (i10 <= 0 && i10 != -1 && i10 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        }
        if (i10 != 0) {
            this.f5006h = i10;
        } else {
            int iJ = this.f5000a.f5011a.j();
            this.f5006h = iJ != 0 ? iJ : -1;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Preconditions.checkArgument(!this.f5003e, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f5004f = z10;
        if (!z10) {
            g();
        } else if (this.f5002c) {
            f();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f5002c = true;
        e();
        if (this.f5004f) {
            f();
        }
    }

    public void startFromFirstFrame() {
        Preconditions.checkArgument(!this.f5001b, "You cannot restart a currently running animation.");
        this.f5000a.f5011a.r();
        start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f5002c = false;
        g();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public boolean unregisterAnimationCallback(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        List list = this.f5010l;
        if (list == null || animationCallback == null) {
            return false;
        }
        return list.remove(animationCallback);
    }

    public c(Context context, r.a aVar, s.g gVar, int i10, int i11, Bitmap bitmap) {
        this(new a(new g(Glide.get(context), aVar, i10, i11, gVar, bitmap)));
    }

    c(a aVar) {
        this.f5004f = true;
        this.f5006h = -1;
        this.f5000a = (a) Preconditions.checkNotNull(aVar);
    }
}
