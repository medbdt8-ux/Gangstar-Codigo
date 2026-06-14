package io.bidmachine.rendering.internal.animation;

import android.view.View;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.AnimationDirectionType;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.AnimationStyleType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class m implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdPhaseParams f63679a;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f63681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f63682c;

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
            f63680a = iArr;
            int[] iArr2 = new int[AnimationStyleType.values().length];
            try {
                iArr2[AnimationStyleType.Fade.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AnimationStyleType.Slide.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f63681b = iArr2;
            int[] iArr3 = new int[AnimationDirectionType.values().length];
            try {
                iArr3[AnimationDirectionType.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[AnimationDirectionType.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[AnimationDirectionType.Top.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[AnimationDirectionType.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f63682c = iArr3;
        }
    }

    public m(AdPhaseParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f63679a = params;
    }

    @Override // io.bidmachine.rendering.internal.animation.h
    public f a(View view, AnimationEventType eventType) {
        AnimationDirectionType directionOrDefault;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i10 = a.f63680a[eventType.ordinal()];
        if (i10 == 1) {
            return new f(1.0f, 0.0f, 0.0f);
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        v9.b bVar = this.f63679a.getAnimationParams().get(eventType);
        AnimationDirectionType animationDirectionTypeInverted = null;
        AnimationStyleType style = bVar != null ? bVar.getStyle() : null;
        if (bVar != null && (directionOrDefault = bVar.getDirectionOrDefault()) != null) {
            animationDirectionTypeInverted = directionOrDefault.inverted();
        }
        return b(view, style, animationDirectionTypeInverted);
    }

    @Override // io.bidmachine.rendering.internal.animation.h
    public f b(View view, AnimationEventType eventType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i10 = a.f63680a[eventType.ordinal()];
        if (i10 == 1) {
            v9.b bVar = this.f63679a.getAnimationParams().get(eventType);
            return b(view, bVar != null ? bVar.getStyle() : null, bVar != null ? bVar.getDirectionOrDefault() : null);
        }
        if (i10 == 2) {
            return new f(view);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final f a(View view, AnimationDirectionType animationDirectionType) {
        float measuredWidth = view.getMeasuredWidth();
        int[] iArr = a.f63682c;
        int i10 = iArr[animationDirectionType.ordinal()];
        if (i10 != 1) {
            measuredWidth = i10 != 2 ? view.getTranslationX() : -measuredWidth;
        }
        float measuredHeight = view.getMeasuredHeight();
        int i11 = iArr[animationDirectionType.ordinal()];
        if (i11 != 3) {
            measuredHeight = i11 != 4 ? view.getTranslationY() : -measuredHeight;
        }
        return new f(view.getAlpha(), measuredWidth, measuredHeight);
    }

    private final f b(View view, AnimationStyleType animationStyleType, AnimationDirectionType animationDirectionType) {
        f fVarA;
        int i10 = animationStyleType == null ? -1 : a.f63681b[animationStyleType.ordinal()];
        if (i10 == 1) {
            return new f(0.0f, view.getTranslationX(), view.getTranslationY());
        }
        if (i10 != 2) {
            return new f(view);
        }
        return (animationDirectionType == null || (fVarA = a(view, animationDirectionType)) == null) ? new f(view) : fVarA;
    }
}
