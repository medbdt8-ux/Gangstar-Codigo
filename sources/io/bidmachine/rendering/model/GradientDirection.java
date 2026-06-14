package io.bidmachine.rendering.model;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import io.bidmachine.rendering.internal.i;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum GradientDirection implements j {
    LeftRight("right"),
    TopBottom("bottom"),
    RightLeft("left"),
    BottomTop(ViewHierarchyConstants.DIMENSION_TOP_KEY);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64613b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64619a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final GradientDirection get(@Nullable String str) {
            return (GradientDirection) UtilsKt.find(GradientDirection.values(), str);
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GradientDirection.values().length];
            try {
                iArr[GradientDirection.LeftRight.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GradientDirection.TopBottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GradientDirection.RightLeft.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GradientDirection.BottomTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    GradientDirection(String str) {
        this.f64619a = str;
    }

    @Nullable
    public static final GradientDirection get(@Nullable String str) {
        return f64613b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64619a;
    }

    @NotNull
    public final i.c toDrawableGradientOrientation() {
        int i10 = b.$EnumSwitchMapping$0[ordinal()];
        if (i10 == 1) {
            return i.c.LEFT_RIGHT;
        }
        if (i10 == 2) {
            return i.c.TOP_BOTTOM;
        }
        if (i10 == 3) {
            return i.c.RIGHT_LEFT;
        }
        if (i10 == 4) {
            return i.c.BOTTOM_TOP;
        }
        throw new NoWhenBranchMatchedException();
    }
}
