package io.odeeo.internal.m2;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import io.odeeo.internal.k2.r;
import io.odeeo.internal.l2.c;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends TextView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C0991a f73407b = new C0991a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f73408a;

    /* JADX INFO: renamed from: io.odeeo.internal.m2.a$a, reason: collision with other inner class name */
    public static final class C0991a {
        public C0991a() {
        }

        public /* synthetic */ C0991a(l lVar) {
            this();
        }
    }

    public static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f73409a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.f73409a = context;
        }

        @Override // oc.a
        @NotNull
        public final Float invoke() {
            return Float.valueOf(r.f72921a.getDeviceDensityPixelScale(this.f73409a));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final float getDensityPixelsToPixelScale() {
        return ((Number) this.f73408a.getValue()).floatValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ a(Context context, AttributeSet attributeSet, int i10, int i11, l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f73408a = g.lazy(new b(context));
        float fDensityPixelsToPixels = r.f72921a.densityPixelsToPixels(getDensityPixelsToPixelScale(), 2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(ViewCompat.MEASURED_STATE_MASK);
        gradientDrawable.setAlpha(c.f73155p.getAD_MARK_TRANSPARENCY$odeeoSdk_release());
        gradientDrawable.setCornerRadii(new float[]{fDensityPixelsToPixels, fDensityPixelsToPixels, 0.0f, 0.0f, 0.0f, 0.0f, fDensityPixelsToPixels, fDensityPixelsToPixels});
        setTextSize(1, 6.0f);
        setText("AD");
        setTypeface(null, 1);
        setTextColor(-1);
        setGravity(17);
        setBackground(gradientDrawable);
        getPaint().setFakeBoldText(true);
        setLetterSpacing(0.05f);
    }
}
