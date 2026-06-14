package coil.compose;

import android.os.SystemClock;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.ScaleFactorKt;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends Painter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Painter f5411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Painter f5412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentScale f5413c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f5416g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5419j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MutableState f5417h = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f5418i = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MutableState f5420k = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), null, 2, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final MutableState f5421l = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    public a(@Nullable Painter painter, @Nullable Painter painter2, @NotNull ContentScale contentScale, int i10, boolean z10, boolean z11) {
        this.f5411a = painter;
        this.f5412b = painter2;
        this.f5413c = contentScale;
        this.f5414e = i10;
        this.f5415f = z10;
        this.f5416g = z11;
    }

    private final long a(long j10, long j11) {
        Size.Companion companion = Size.Companion;
        return (j10 == companion.m1672getUnspecifiedNHjbRc() || Size.m1666isEmptyimpl(j10) || j11 == companion.m1672getUnspecifiedNHjbRc() || Size.m1666isEmptyimpl(j11)) ? j11 : ScaleFactorKt.m3403timesUQTWf7w(j10, this.f5413c.mo3318computeScaleFactorH7hwNQA(j10, j11));
    }

    private final long b() {
        Painter painter = this.f5411a;
        long jMo2394getIntrinsicSizeNHjbRc = painter != null ? painter.mo2394getIntrinsicSizeNHjbRc() : Size.Companion.m1673getZeroNHjbRc();
        Painter painter2 = this.f5412b;
        long jMo2394getIntrinsicSizeNHjbRc2 = painter2 != null ? painter2.mo2394getIntrinsicSizeNHjbRc() : Size.Companion.m1673getZeroNHjbRc();
        Size.Companion companion = Size.Companion;
        boolean z10 = jMo2394getIntrinsicSizeNHjbRc != companion.m1672getUnspecifiedNHjbRc();
        boolean z11 = jMo2394getIntrinsicSizeNHjbRc2 != companion.m1672getUnspecifiedNHjbRc();
        if (z10 && z11) {
            return SizeKt.Size(Math.max(Size.m1664getWidthimpl(jMo2394getIntrinsicSizeNHjbRc), Size.m1664getWidthimpl(jMo2394getIntrinsicSizeNHjbRc2)), Math.max(Size.m1661getHeightimpl(jMo2394getIntrinsicSizeNHjbRc), Size.m1661getHeightimpl(jMo2394getIntrinsicSizeNHjbRc2)));
        }
        if (this.f5416g) {
            if (z10) {
                return jMo2394getIntrinsicSizeNHjbRc;
            }
            if (z11) {
                return jMo2394getIntrinsicSizeNHjbRc2;
            }
        }
        return companion.m1672getUnspecifiedNHjbRc();
    }

    private final void c(DrawScope drawScope, Painter painter, float f10) {
        if (painter == null || f10 <= 0.0f) {
            return;
        }
        long jMo2325getSizeNHjbRc = drawScope.mo2325getSizeNHjbRc();
        long jA = a(painter.mo2394getIntrinsicSizeNHjbRc(), jMo2325getSizeNHjbRc);
        if (jMo2325getSizeNHjbRc == Size.Companion.m1672getUnspecifiedNHjbRc() || Size.m1666isEmptyimpl(jMo2325getSizeNHjbRc)) {
            painter.m2400drawx_KDEd0(drawScope, jA, f10, d());
            return;
        }
        float f11 = 2;
        float fM1664getWidthimpl = (Size.m1664getWidthimpl(jMo2325getSizeNHjbRc) - Size.m1664getWidthimpl(jA)) / f11;
        float fM1661getHeightimpl = (Size.m1661getHeightimpl(jMo2325getSizeNHjbRc) - Size.m1661getHeightimpl(jA)) / f11;
        drawScope.getDrawContext().getTransform().inset(fM1664getWidthimpl, fM1661getHeightimpl, fM1664getWidthimpl, fM1661getHeightimpl);
        painter.m2400drawx_KDEd0(drawScope, jA, f10, d());
        float f12 = -fM1664getWidthimpl;
        float f13 = -fM1661getHeightimpl;
        drawScope.getDrawContext().getTransform().inset(f12, f13, f12, f13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorFilter d() {
        return (ColorFilter) this.f5421l.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int e() {
        return ((Number) this.f5417h.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final float f() {
        return ((Number) this.f5420k.getValue()).floatValue();
    }

    private final void g(ColorFilter colorFilter) {
        this.f5421l.setValue(colorFilter);
    }

    private final void h(int i10) {
        this.f5417h.setValue(Integer.valueOf(i10));
    }

    private final void i(float f10) {
        this.f5420k.setValue(Float.valueOf(f10));
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyAlpha(float f10) {
        i(f10);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyColorFilter(ColorFilter colorFilter) {
        g(colorFilter);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo2394getIntrinsicSizeNHjbRc() {
        return b();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected void onDraw(DrawScope drawScope) {
        if (this.f5419j) {
            c(drawScope, this.f5412b, f());
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f5418i == -1) {
            this.f5418i = jUptimeMillis;
        }
        float f10 = (jUptimeMillis - this.f5418i) / this.f5414e;
        float fCoerceIn = m.coerceIn(f10, 0.0f, 1.0f) * f();
        float f11 = this.f5415f ? f() - fCoerceIn : f();
        this.f5419j = f10 >= 1.0f;
        c(drawScope, this.f5411a, f11);
        c(drawScope, this.f5412b, fCoerceIn);
        if (this.f5419j) {
            this.f5411a = null;
        } else {
            h(e() + 1);
        }
    }
}
