package coil.compose;

import android.content.Context;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ReadOnlyComposable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSizeKt;
import coil.compose.AsyncImagePainter;
import coil.request.ImageRequest;
import coil.request.NullRequestDataException;
import coil.size.Scale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class UtilsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f5410a = Constraints.Companion.m4029fixedJhjzzOo(0, 0);

    /* JADX INFO: renamed from: constrainHeight-K40F9xA, reason: not valid java name */
    public static final float m4429constrainHeightK40F9xA(long j10, float f10) {
        return m.coerceIn(f10, Constraints.m4022getMinHeightimpl(j10), Constraints.m4020getMaxHeightimpl(j10));
    }

    /* JADX INFO: renamed from: constrainWidth-K40F9xA, reason: not valid java name */
    public static final float m4430constrainWidthK40F9xA(long j10, float f10) {
        return m.coerceIn(f10, Constraints.m4023getMinWidthimpl(j10), Constraints.m4021getMaxWidthimpl(j10));
    }

    public static final long getZeroConstraints() {
        return f5410a;
    }

    @Stable
    @Nullable
    public static final l onStateOf(@Nullable final l lVar, @Nullable final l lVar2, @Nullable final l lVar3) {
        if (lVar == null && lVar2 == null && lVar3 == null) {
            return null;
        }
        return new l() { // from class: coil.compose.UtilsKt.onStateOf.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AsyncImagePainter.State) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull AsyncImagePainter.State state) {
                if (state instanceof AsyncImagePainter.State.Loading) {
                    l lVar4 = lVar;
                    if (lVar4 != null) {
                        lVar4.invoke(state);
                        return;
                    }
                    return;
                }
                if (state instanceof AsyncImagePainter.State.Success) {
                    l lVar5 = lVar2;
                    if (lVar5 != null) {
                        lVar5.invoke(state);
                        return;
                    }
                    return;
                }
                if (!(state instanceof AsyncImagePainter.State.Error)) {
                    boolean z10 = state instanceof AsyncImagePainter.State.a;
                    return;
                }
                l lVar6 = lVar3;
                if (lVar6 != null) {
                    lVar6.invoke(state);
                }
            }
        };
    }

    @Composable
    @ReadOnlyComposable
    @NotNull
    public static final ImageRequest requestOf(@Nullable Object obj, @Nullable Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1151830858, i10, -1, "coil.compose.requestOf (Utils.kt:21)");
        }
        return obj instanceof ImageRequest ? (ImageRequest) obj : new ImageRequest.Builder((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())).data(obj).build();
    }

    public static final float takeOrElse(float f10, @NotNull oc.a aVar) {
        return (Float.isInfinite(f10) || Float.isNaN(f10)) ? ((Number) aVar.invoke()).floatValue() : f10;
    }

    /* JADX INFO: renamed from: toIntSize-uvyYCjk, reason: not valid java name */
    public static final long m4431toIntSizeuvyYCjk(long j10) {
        return IntSizeKt.IntSize(kotlin.math.b.roundToInt(Size.m1664getWidthimpl(j10)), kotlin.math.b.roundToInt(Size.m1661getHeightimpl(j10)));
    }

    @Stable
    @NotNull
    public static final Scale toScale(@NotNull ContentScale contentScale) {
        ContentScale.Companion companion = ContentScale.Companion;
        return Intrinsics.areEqual(contentScale, companion.getFit()) ? true : Intrinsics.areEqual(contentScale, companion.getInside()) ? Scale.FIT : Scale.FILL;
    }

    @Stable
    @NotNull
    public static final l transformOf(@Nullable final Painter painter, @Nullable final Painter painter2, @Nullable final Painter painter3) {
        return (painter == null && painter2 == null && painter3 == null) ? AsyncImagePainter.f5359q.getDefaultTransform() : new l() { // from class: coil.compose.UtilsKt.transformOf.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            @NotNull
            public final AsyncImagePainter.State invoke(@NotNull AsyncImagePainter.State state) {
                if (state instanceof AsyncImagePainter.State.Loading) {
                    Painter painter4 = painter;
                    AsyncImagePainter.State.Loading loading = (AsyncImagePainter.State.Loading) state;
                    return painter4 != null ? loading.copy(painter4) : loading;
                }
                if (!(state instanceof AsyncImagePainter.State.Error)) {
                    return state;
                }
                AsyncImagePainter.State.Error error = (AsyncImagePainter.State.Error) state;
                if (error.getResult().getThrowable() instanceof NullRequestDataException) {
                    Painter painter5 = painter3;
                    return painter5 != null ? AsyncImagePainter.State.Error.copy$default(error, painter5, null, 2, null) : error;
                }
                Painter painter6 = painter2;
                return painter6 != null ? AsyncImagePainter.State.Error.copy$default(error, painter6, null, 2, null) : error;
            }
        };
    }
}
