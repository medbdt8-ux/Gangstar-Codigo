package coil.size;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import coil.size.ViewSizeResolver;
import coil.size.a;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.m;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface ViewSizeResolver extends e {

    public static final class DefaultImpls {

        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f5816a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewSizeResolver f5817b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver f5818c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ CancellableContinuation f5819e;

            a(ViewSizeResolver viewSizeResolver, ViewTreeObserver viewTreeObserver, CancellableContinuation cancellableContinuation) {
                this.f5817b = viewSizeResolver;
                this.f5818c = viewTreeObserver;
                this.f5819e = cancellableContinuation;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                Size sizeC = DefaultImpls.c(this.f5817b);
                if (sizeC != null) {
                    DefaultImpls.e(this.f5817b, this.f5818c, this);
                    if (!this.f5816a) {
                        this.f5816a = true;
                        this.f5819e.resumeWith(Result.m8231constructorimpl(sizeC));
                    }
                }
                return true;
            }
        }

        private static coil.size.a a(ViewSizeResolver viewSizeResolver, int i10, int i11, int i12) {
            if (i10 == -2) {
                return a.b.f5821a;
            }
            int i13 = i10 - i12;
            if (i13 > 0) {
                return Dimensions.Dimension(i13);
            }
            int i14 = i11 - i12;
            if (i14 > 0) {
                return Dimensions.Dimension(i14);
            }
            return null;
        }

        private static coil.size.a b(ViewSizeResolver viewSizeResolver) {
            ViewGroup.LayoutParams layoutParams = viewSizeResolver.getView().getLayoutParams();
            return a(viewSizeResolver, layoutParams != null ? layoutParams.height : -1, viewSizeResolver.getView().getHeight(), viewSizeResolver.getSubtractPadding() ? viewSizeResolver.getView().getPaddingTop() + viewSizeResolver.getView().getPaddingBottom() : 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Size c(ViewSizeResolver viewSizeResolver) {
            coil.size.a aVarB;
            coil.size.a aVarD = d(viewSizeResolver);
            if (aVarD == null || (aVarB = b(viewSizeResolver)) == null) {
                return null;
            }
            return new Size(aVarD, aVarB);
        }

        private static coil.size.a d(ViewSizeResolver viewSizeResolver) {
            ViewGroup.LayoutParams layoutParams = viewSizeResolver.getView().getLayoutParams();
            return a(viewSizeResolver, layoutParams != null ? layoutParams.width : -1, viewSizeResolver.getView().getWidth(), viewSizeResolver.getSubtractPadding() ? viewSizeResolver.getView().getPaddingLeft() + viewSizeResolver.getView().getPaddingRight() : 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void e(ViewSizeResolver viewSizeResolver, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            } else {
                viewSizeResolver.getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
            }
        }

        public static <T extends View> boolean getSubtractPadding(@NotNull ViewSizeResolver viewSizeResolver) {
            return true;
        }

        @Nullable
        public static <T extends View> Object size(@NotNull final ViewSizeResolver viewSizeResolver, @NotNull jc.c<? super Size> cVar) {
            Size sizeC = c(viewSizeResolver);
            if (sizeC != null) {
                return sizeC;
            }
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
            cancellableContinuationImpl.initCancellability();
            final ViewTreeObserver viewTreeObserver = viewSizeResolver.getView().getViewTreeObserver();
            final a aVar = new a(viewSizeResolver, viewTreeObserver, cancellableContinuationImpl);
            viewTreeObserver.addOnPreDrawListener(aVar);
            cancellableContinuationImpl.invokeOnCancellation(new l() { // from class: coil.size.ViewSizeResolver$size$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return m.f77947a;
                }

                public final void invoke(@Nullable Throwable th) {
                    ViewSizeResolver.DefaultImpls.e(viewSizeResolver, viewTreeObserver, aVar);
                }
            });
            Object result = cancellableContinuationImpl.getResult();
            if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cVar);
            }
            return result;
        }
    }

    boolean getSubtractPadding();

    @NotNull
    View getView();

    @Override // coil.size.e
    @Nullable
    Object size(@NotNull jc.c<? super Size> cVar);
}
