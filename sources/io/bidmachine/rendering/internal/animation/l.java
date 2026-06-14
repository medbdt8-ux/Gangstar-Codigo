package io.bidmachine.rendering.internal.animation;

import android.content.Context;
import android.view.View;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AnimationDirectionType;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.AnimationStyleType;
import io.bidmachine.rendering.model.SideType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import v9.n;

/* JADX INFO: loaded from: classes9.dex */
public final class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdElementParams f63673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f63674b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f63676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f63677c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f63678d;

        static {
            int[] iArr = new int[AnimationEventType.values().length];
            try {
                iArr[AnimationEventType.Appear.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationEventType.Disappear.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f63675a = iArr;
            int[] iArr2 = new int[AnimationStyleType.values().length];
            try {
                iArr2[AnimationStyleType.Fade.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AnimationStyleType.Slide.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f63676b = iArr2;
            int[] iArr3 = new int[SideType.values().length];
            try {
                iArr3[SideType.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[SideType.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[SideType.Top.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[SideType.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f63677c = iArr3;
            int[] iArr4 = new int[AnimationDirectionType.values().length];
            try {
                iArr4[AnimationDirectionType.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[AnimationDirectionType.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[AnimationDirectionType.Top.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[AnimationDirectionType.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            f63678d = iArr4;
        }
    }

    public l(AdElementParams params, boolean z10) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f63673a = params;
        this.f63674b = z10;
    }

    private final f c(View view, n nVar, AnimationStyleType animationStyleType, AnimationDirectionType animationDirectionType) {
        f fVar;
        int i10 = animationStyleType == null ? -1 : a.f63676b[animationStyleType.ordinal()];
        if (i10 == 1) {
            fVar = new f(0.0f, view.getTranslationX(), view.getTranslationY());
        } else {
            if (i10 != 2) {
                return a(view);
            }
            if (animationDirectionType == null || (fVar = b(view, nVar, animationDirectionType)) == null) {
                return a(view);
            }
        }
        return fVar;
    }

    @Override // io.bidmachine.rendering.internal.animation.h
    public f a(View view, AnimationEventType eventType) {
        AnimationDirectionType directionOrDefault;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        n elementLayoutParams = this.f63673a.getElementLayoutParams();
        int i10 = a.f63675a[eventType.ordinal()];
        if (i10 == 1) {
            Float opacity = this.f63673a.getAppearanceParams().getOpacity();
            float fFloatValue = opacity != null ? opacity.floatValue() : 1.0f;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            return new f(fFloatValue, elementLayoutParams.getTranslationXPx(context), elementLayoutParams.getTranslationYPx(context));
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        v9.b bVar = this.f63673a.getAnimationParams().get(eventType);
        AnimationDirectionType animationDirectionTypeInverted = null;
        AnimationStyleType style = bVar != null ? bVar.getStyle() : null;
        if (bVar != null && (directionOrDefault = bVar.getDirectionOrDefault()) != null) {
            animationDirectionTypeInverted = directionOrDefault.inverted();
        }
        return c(view, elementLayoutParams, style, animationDirectionTypeInverted);
    }

    @Override // io.bidmachine.rendering.internal.animation.h
    public f b(View view, AnimationEventType eventType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i10 = a.f63675a[eventType.ordinal()];
        if (i10 == 1) {
            v9.b bVar = this.f63673a.getAnimationParams().get(eventType);
            return c(view, this.f63673a.getElementLayoutParams(), bVar != null ? bVar.getStyle() : null, bVar != null ? bVar.getDirectionOrDefault() : null);
        }
        if (i10 == 2) {
            return a(view);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final f b(View view, n nVar, AnimationDirectionType animationDirectionType) {
        float translationX;
        int i10;
        float translationY;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        float marginLeftPx = nVar.getMarginLeftPx(context);
        float marginRightPx = nVar.getMarginRightPx(context);
        float marginTopPx = nVar.getMarginTopPx(context);
        float marginBottomPx = nVar.getMarginBottomPx(context);
        float widthPx = nVar.getWidthPx(context);
        float heightPx = nVar.getHeightPx(context);
        int[] iArr = a.f63678d;
        int i11 = iArr[animationDirectionType.ordinal()];
        if (i11 == 1) {
            SideType sideTypeA = g.a(nVar);
            int i12 = sideTypeA == null ? -1 : a.f63677c[sideTypeA.ordinal()];
            if (i12 != 1) {
                translationX = i12 != 2 ? view.getTranslationX() : widthPx - marginRightPx;
            } else {
                translationX = (-widthPx) - marginRightPx;
            }
        } else if (i11 != 2) {
            translationX = view.getTranslationX();
        } else {
            SideType sideTypeA2 = g.a(nVar);
            int i13 = sideTypeA2 == null ? -1 : a.f63677c[sideTypeA2.ordinal()];
            if (i13 != 1) {
                translationX = i13 != 2 ? view.getTranslationX() : widthPx - marginLeftPx;
            } else {
                translationX = (-widthPx) - marginLeftPx;
            }
        }
        int i14 = iArr[animationDirectionType.ordinal()];
        if (i14 == 3) {
            SideType sideTypeB = g.b(nVar);
            i10 = sideTypeB != null ? a.f63677c[sideTypeB.ordinal()] : -1;
            translationY = (i10 == 3 || i10 == 4) ? heightPx - marginBottomPx : view.getTranslationY();
        } else if (i14 != 4) {
            translationY = view.getTranslationY();
        } else {
            SideType sideTypeB2 = g.b(nVar);
            i10 = sideTypeB2 != null ? a.f63677c[sideTypeB2.ordinal()] : -1;
            translationY = (i10 == 3 || i10 == 4) ? (-heightPx) - marginTopPx : view.getTranslationY();
        }
        return new f(view.getAlpha(), translationX, translationY);
    }

    private final f a(View view) {
        return new f(this.f63674b ? 0.0f : view.getAlpha(), view.getTranslationX(), view.getTranslationY());
    }
}
