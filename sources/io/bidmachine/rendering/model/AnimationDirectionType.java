package io.bidmachine.rendering.model;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum AnimationDirectionType implements j {
    Left("left"),
    Top(ViewHierarchyConstants.DIMENSION_TOP_KEY),
    Right("right"),
    Bottom("bottom");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64492b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64498a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final AnimationDirectionType get(@Nullable String str) {
            return (AnimationDirectionType) UtilsKt.find(AnimationDirectionType.values(), str);
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationDirectionType.values().length];
            try {
                iArr[AnimationDirectionType.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationDirectionType.Top.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimationDirectionType.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AnimationDirectionType.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    AnimationDirectionType(String str) {
        this.f64498a = str;
    }

    @Nullable
    public static final AnimationDirectionType get(@Nullable String str) {
        return f64492b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64498a;
    }

    @NotNull
    public final AnimationDirectionType inverted() {
        int i10 = b.$EnumSwitchMapping$0[ordinal()];
        if (i10 == 1) {
            return Right;
        }
        if (i10 == 2) {
            return Bottom;
        }
        if (i10 == 3) {
            return Left;
        }
        if (i10 == 4) {
            return Top;
        }
        throw new NoWhenBranchMatchedException();
    }
}
