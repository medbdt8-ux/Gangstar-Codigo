package coil.compose;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.BitmapPainterKt;
import androidx.compose.ui.graphics.painter.ColorPainter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import coil.ImageLoader;
import coil.compose.AsyncImagePainter;
import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.SuccessResult;
import coil.request.d;
import coil.size.Precision;
import coil.target.Target;
import com.google.accompanist.drawablepainter.DrawablePainter;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.s;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Stable
public final class AsyncImagePainter extends Painter implements RememberObserver {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f5359q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final l f5360r = new l() { // from class: coil.compose.AsyncImagePainter$Companion$DefaultTransform$1
        @Override // oc.l
        @NotNull
        public final AsyncImagePainter.State invoke(@NotNull AsyncImagePainter.State state) {
            return state;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f5361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f5362b = StateFlowKt.MutableStateFlow(Size.m1652boximpl(Size.Companion.m1673getZeroNHjbRc()));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableState f5363c = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MutableState f5364e = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), null, 2, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MutableState f5365f = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private State f5366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Painter f5367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f5368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l f5369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ContentScale f5370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f5372m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final MutableState f5373n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MutableState f5374o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MutableState f5375p;

    public static abstract class State {

        @StabilityInferred(parameters = 0)
        public static final class Error extends State {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Painter f5377a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ErrorResult f5378b;

            public Error(@Nullable Painter painter, @NotNull ErrorResult errorResult) {
                super(null);
                this.f5377a = painter;
                this.f5378b = errorResult;
            }

            public static /* synthetic */ Error copy$default(Error error, Painter painter, ErrorResult errorResult, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    painter = error.getPainter();
                }
                if ((i10 & 2) != 0) {
                    errorResult = error.f5378b;
                }
                return error.copy(painter, errorResult);
            }

            @Nullable
            public final Painter component1() {
                return getPainter();
            }

            @NotNull
            public final ErrorResult component2() {
                return this.f5378b;
            }

            @NotNull
            public final Error copy(@Nullable Painter painter, @NotNull ErrorResult errorResult) {
                return new Error(painter, errorResult);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Error)) {
                    return false;
                }
                Error error = (Error) obj;
                return Intrinsics.areEqual(getPainter(), error.getPainter()) && Intrinsics.areEqual(this.f5378b, error.f5378b);
            }

            @Override // coil.compose.AsyncImagePainter.State
            @Nullable
            public Painter getPainter() {
                return this.f5377a;
            }

            @NotNull
            public final ErrorResult getResult() {
                return this.f5378b;
            }

            public int hashCode() {
                return ((getPainter() == null ? 0 : getPainter().hashCode()) * 31) + this.f5378b.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(painter=" + getPainter() + ", result=" + this.f5378b + ')';
            }
        }

        @StabilityInferred(parameters = 0)
        public static final class Loading extends State {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Painter f5379a;

            public Loading(@Nullable Painter painter) {
                super(null);
                this.f5379a = painter;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, Painter painter, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    painter = loading.getPainter();
                }
                return loading.copy(painter);
            }

            @Nullable
            public final Painter component1() {
                return getPainter();
            }

            @NotNull
            public final Loading copy(@Nullable Painter painter) {
                return new Loading(painter);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Loading) && Intrinsics.areEqual(getPainter(), ((Loading) obj).getPainter());
            }

            @Override // coil.compose.AsyncImagePainter.State
            @Nullable
            public Painter getPainter() {
                return this.f5379a;
            }

            public int hashCode() {
                if (getPainter() == null) {
                    return 0;
                }
                return getPainter().hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(painter=" + getPainter() + ')';
            }
        }

        @StabilityInferred(parameters = 0)
        public static final class Success extends State {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Painter f5380a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final SuccessResult f5381b;

            public Success(@NotNull Painter painter, @NotNull SuccessResult successResult) {
                super(null);
                this.f5380a = painter;
                this.f5381b = successResult;
            }

            public static /* synthetic */ Success copy$default(Success success, Painter painter, SuccessResult successResult, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    painter = success.getPainter();
                }
                if ((i10 & 2) != 0) {
                    successResult = success.f5381b;
                }
                return success.copy(painter, successResult);
            }

            @NotNull
            public final Painter component1() {
                return getPainter();
            }

            @NotNull
            public final SuccessResult component2() {
                return this.f5381b;
            }

            @NotNull
            public final Success copy(@NotNull Painter painter, @NotNull SuccessResult successResult) {
                return new Success(painter, successResult);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Success)) {
                    return false;
                }
                Success success = (Success) obj;
                return Intrinsics.areEqual(getPainter(), success.getPainter()) && Intrinsics.areEqual(this.f5381b, success.f5381b);
            }

            @Override // coil.compose.AsyncImagePainter.State
            @NotNull
            public Painter getPainter() {
                return this.f5380a;
            }

            @NotNull
            public final SuccessResult getResult() {
                return this.f5381b;
            }

            public int hashCode() {
                return (getPainter().hashCode() * 31) + this.f5381b.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(painter=" + getPainter() + ", result=" + this.f5381b + ')';
            }
        }

        public static final class a extends State {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f5382a = new a();

            private a() {
                super(null);
            }

            @Override // coil.compose.AsyncImagePainter.State
            @Nullable
            public Painter getPainter() {
                return null;
            }
        }

        public /* synthetic */ State(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Nullable
        public abstract Painter getPainter();

        private State() {
        }
    }

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final l getDefaultTransform() {
            return AsyncImagePainter.f5360r;
        }

        private a() {
        }
    }

    public static final class b implements Target {
        public b() {
        }

        @Override // coil.target.Target
        public void onError(@Nullable Drawable drawable) {
        }

        @Override // coil.target.Target
        public void onStart(@Nullable Drawable drawable) {
            AsyncImagePainter.this.o(new State.Loading(drawable != null ? AsyncImagePainter.this.l(drawable) : null));
        }

        @Override // coil.target.Target
        public void onSuccess(@NotNull Drawable drawable) {
        }
    }

    /* JADX INFO: renamed from: coil.compose.AsyncImagePainter$onRemembered$1, reason: invalid class name */
    @c(c = "coil.compose.AsyncImagePainter$onRemembered$1", f = "AsyncImagePainter.kt", i = {}, l = {246}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        int label;

        /* JADX INFO: renamed from: coil.compose.AsyncImagePainter$onRemembered$1$2, reason: invalid class name */
        @c(c = "coil.compose.AsyncImagePainter$onRemembered$1$2", f = "AsyncImagePainter.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements p {
            Object L$0;
            int label;
            final /* synthetic */ AsyncImagePainter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(AsyncImagePainter asyncImagePainter, jc.c cVar) {
                super(2, cVar);
                this.this$0 = asyncImagePainter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                return new AnonymousClass2(this.this$0, cVar);
            }

            @Override // oc.p
            @Nullable
            public final Object invoke(@NotNull ImageRequest imageRequest, @Nullable jc.c<? super State> cVar) {
                return ((AnonymousClass2) create(imageRequest, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                AsyncImagePainter asyncImagePainter;
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AsyncImagePainter asyncImagePainter2 = this.this$0;
                    ImageLoader imageLoader = asyncImagePainter2.getImageLoader();
                    AsyncImagePainter asyncImagePainter3 = this.this$0;
                    ImageRequest imageRequestN = asyncImagePainter3.n(asyncImagePainter3.getRequest());
                    this.L$0 = asyncImagePainter2;
                    this.label = 1;
                    Object objExecute = imageLoader.execute(imageRequestN, this);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    asyncImagePainter = asyncImagePainter2;
                    obj = objExecute;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    asyncImagePainter = (AsyncImagePainter) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return asyncImagePainter.m((d) obj);
            }
        }

        /* JADX INFO: renamed from: coil.compose.AsyncImagePainter$onRemembered$1$a */
        /* synthetic */ class a implements f, kotlin.jvm.internal.m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AsyncImagePainter f5384a;

            a(AsyncImagePainter asyncImagePainter) {
                this.f5384a = asyncImagePainter;
            }

            @Nullable
            public final Object emit(@NotNull State state, @NotNull jc.c<? super kotlin.m> cVar) {
                Object objA = AnonymousClass1.a(this.f5384a, state, cVar);
                return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : kotlin.m.f77947a;
            }

            public final boolean equals(@Nullable Object obj) {
                if ((obj instanceof f) && (obj instanceof kotlin.jvm.internal.m)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((kotlin.jvm.internal.m) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.m
            @NotNull
            public final kotlin.d getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.f5384a, AsyncImagePainter.class, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override // kotlinx.coroutines.flow.f
            public /* bridge */ /* synthetic */ Object emit(Object obj, jc.c cVar) {
                return emit((State) obj, (jc.c<? super kotlin.m>) cVar);
            }
        }

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object a(AsyncImagePainter asyncImagePainter, State state, jc.c cVar) {
            asyncImagePainter.o(state);
            return kotlin.m.f77947a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return AsyncImagePainter.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final AsyncImagePainter asyncImagePainter = AsyncImagePainter.this;
                e eVarMapLatest = FlowKt.mapLatest(SnapshotStateKt.snapshotFlow(new oc.a() { // from class: coil.compose.AsyncImagePainter.onRemembered.1.1
                    {
                        super(0);
                    }

                    @Override // oc.a
                    @NotNull
                    public final ImageRequest invoke() {
                        return asyncImagePainter.getRequest();
                    }
                }), new AnonymousClass2(AsyncImagePainter.this, null));
                a aVar = new a(AsyncImagePainter.this);
                this.label = 1;
                if (eVarMapLatest.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public AsyncImagePainter(@NotNull ImageRequest imageRequest, @NotNull ImageLoader imageLoader) {
        State.a aVar = State.a.f5382a;
        this.f5366g = aVar;
        this.f5368i = f5360r;
        this.f5370k = ContentScale.Companion.getFit();
        this.f5371l = DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I();
        this.f5373n = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(aVar, null, 2, null);
        this.f5374o = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(imageRequest, null, 2, null);
        this.f5375p = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(imageLoader, null, 2, null);
    }

    private final void a() {
        s sVar = this.f5361a;
        if (sVar != null) {
            CoroutineScopeKt.cancel$default(sVar, null, 1, null);
        }
        this.f5361a = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final float b() {
        return ((Number) this.f5364e.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorFilter c() {
        return (ColorFilter) this.f5365f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Painter d() {
        return (Painter) this.f5363c.getValue();
    }

    private final coil.compose.a e(State state, State state2) {
        d result;
        if (!(state2 instanceof State.Success)) {
            if (state2 instanceof State.Error) {
                result = ((State.Error) state2).getResult();
            }
            return null;
        }
        result = ((State.Success) state2).getResult();
        m.c cVarCreate = result.getRequest().getTransitionFactory().create(AsyncImagePainterKt.f5388a, result);
        if (cVarCreate instanceof m.a) {
            m.a aVar = (m.a) cVarCreate;
            return new coil.compose.a(state instanceof State.Loading ? state.getPainter() : null, state2.getPainter(), this.f5370k, aVar.getDurationMillis(), ((result instanceof SuccessResult) && ((SuccessResult) result).isPlaceholderCached()) ? false : true, aVar.getPreferExactIntrinsicSize());
        }
        return null;
    }

    private final void f(float f10) {
        this.f5364e.setValue(Float.valueOf(f10));
    }

    private final void g(ColorFilter colorFilter) {
        this.f5365f.setValue(colorFilter);
    }

    private final void h(Painter painter) {
        this.f5363c.setValue(painter);
    }

    private final void i(State state) {
        this.f5373n.setValue(state);
    }

    private final void j(Painter painter) {
        this.f5367h = painter;
        h(painter);
    }

    private final void k(State state) {
        this.f5366g = state;
        i(state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Painter l(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return BitmapPainterKt.m2397BitmapPainterQZhYCtY$default(AndroidImageBitmap_androidKt.asImageBitmap(((BitmapDrawable) drawable).getBitmap()), 0L, 0L, this.f5371l, 6, null);
        }
        return drawable instanceof ColorDrawable ? new ColorPainter(ColorKt.Color(((ColorDrawable) drawable).getColor()), null) : new DrawablePainter(drawable.mutate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final State m(d dVar) {
        if (dVar instanceof SuccessResult) {
            SuccessResult successResult = (SuccessResult) dVar;
            return new State.Success(l(successResult.getDrawable()), successResult);
        }
        if (!(dVar instanceof ErrorResult)) {
            throw new NoWhenBranchMatchedException();
        }
        Drawable drawable = dVar.getDrawable();
        return new State.Error(drawable != null ? l(drawable) : null, (ErrorResult) dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageRequest n(ImageRequest imageRequest) {
        ImageRequest.Builder builderTarget = ImageRequest.newBuilder$default(imageRequest, null, 1, null).target(new b());
        if (imageRequest.getDefined().getSizeResolver() == null) {
            builderTarget.size(new coil.size.e() { // from class: coil.compose.AsyncImagePainter$updateRequest$2$1
                @Override // coil.size.e
                @Nullable
                public final Object size(@NotNull jc.c<? super coil.size.Size> cVar) {
                    final m mVar = this.f5385a.f5362b;
                    return FlowKt.first(new e() { // from class: coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1

                        /* JADX INFO: renamed from: coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2, reason: invalid class name */
                        public static final class AnonymousClass2 implements f {

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            final /* synthetic */ f f5387a;

                            /* JADX INFO: renamed from: coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                            @c(c = "coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2", f = "AsyncImagePainter.kt", i = {}, l = {Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE}, m = "emit", n = {}, s = {})
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(jc.c cVar) {
                                    super(cVar);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                @Nullable
                                public final Object invokeSuspend(@NotNull Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(f fVar) {
                                this.f5387a = fVar;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.f
                            @org.jetbrains.annotations.Nullable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r7, @org.jetbrains.annotations.NotNull jc.c r8) {
                                /*
                                    r6 = this;
                                    boolean r0 = r8 instanceof coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L13
                                    r0 = r8
                                    coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 r0 = (coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                                    int r1 = r0.label
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r3 = r1 & r2
                                    if (r3 == 0) goto L13
                                    int r1 = r1 - r2
                                    r0.label = r1
                                    goto L18
                                L13:
                                    coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 r0 = new coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1
                                    r0.<init>(r8)
                                L18:
                                    java.lang.Object r8 = r0.result
                                    java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                                    int r2 = r0.label
                                    r3 = 1
                                    if (r2 == 0) goto L31
                                    if (r2 != r3) goto L29
                                    kotlin.ResultKt.throwOnFailure(r8)
                                    goto L4b
                                L29:
                                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                                    r7.<init>(r8)
                                    throw r7
                                L31:
                                    kotlin.ResultKt.throwOnFailure(r8)
                                    kotlinx.coroutines.flow.f r8 = r6.f5387a
                                    androidx.compose.ui.geometry.Size r7 = (androidx.compose.ui.geometry.Size) r7
                                    long r4 = r7.m1669unboximpl()
                                    coil.size.Size r7 = coil.compose.AsyncImagePainterKt.m4404access$toSizeOrNulluvyYCjk(r4)
                                    if (r7 == 0) goto L4b
                                    r0.label = r3
                                    java.lang.Object r7 = r8.emit(r7, r0)
                                    if (r7 != r1) goto L4b
                                    return r1
                                L4b:
                                    kotlin.m r7 = kotlin.m.f77947a
                                    return r7
                                */
                                throw new UnsupportedOperationException("Method not decompiled: coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, jc.c):java.lang.Object");
                            }
                        }

                        @Override // kotlinx.coroutines.flow.e
                        @Nullable
                        public Object collect(@NotNull f fVar, @NotNull jc.c cVar2) {
                            Object objCollect = mVar.collect(new AnonymousClass2(fVar), cVar2);
                            return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
                        }
                    }, cVar);
                }
            });
        }
        if (imageRequest.getDefined().getScale() == null) {
            builderTarget.scale(UtilsKt.toScale(this.f5370k));
        }
        if (imageRequest.getDefined().getPrecision() != Precision.EXACT) {
            builderTarget.precision(Precision.INEXACT);
        }
        return builderTarget.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(State state) {
        State state2 = this.f5366g;
        State state3 = (State) this.f5368i.invoke(state);
        k(state3);
        Painter painterE = e(state2, state3);
        if (painterE == null) {
            painterE = state3.getPainter();
        }
        j(painterE);
        if (this.f5361a != null && state2.getPainter() != state3.getPainter()) {
            Object painter = state2.getPainter();
            RememberObserver rememberObserver = painter instanceof RememberObserver ? (RememberObserver) painter : null;
            if (rememberObserver != null) {
                rememberObserver.onForgotten();
            }
            Object painter2 = state3.getPainter();
            RememberObserver rememberObserver2 = painter2 instanceof RememberObserver ? (RememberObserver) painter2 : null;
            if (rememberObserver2 != null) {
                rememberObserver2.onRemembered();
            }
        }
        l lVar = this.f5369j;
        if (lVar != null) {
            lVar.invoke(state3);
        }
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyAlpha(float f10) {
        f(f10);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyColorFilter(ColorFilter colorFilter) {
        g(colorFilter);
        return true;
    }

    @NotNull
    public final ContentScale getContentScale$coil_compose_base_release() {
        return this.f5370k;
    }

    /* JADX INFO: renamed from: getFilterQuality-f-v9h1I$coil_compose_base_release, reason: not valid java name */
    public final int m4402getFilterQualityfv9h1I$coil_compose_base_release() {
        return this.f5371l;
    }

    @NotNull
    public final ImageLoader getImageLoader() {
        return (ImageLoader) this.f5375p.getValue();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo2394getIntrinsicSizeNHjbRc() {
        Painter painterD = d();
        return painterD != null ? painterD.mo2394getIntrinsicSizeNHjbRc() : Size.Companion.m1672getUnspecifiedNHjbRc();
    }

    @Nullable
    public final l getOnState$coil_compose_base_release() {
        return this.f5369j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageRequest getRequest() {
        return (ImageRequest) this.f5374o.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final State getState() {
        return (State) this.f5373n.getValue();
    }

    @NotNull
    public final l getTransform$coil_compose_base_release() {
        return this.f5368i;
    }

    public final boolean isPreview$coil_compose_base_release() {
        return this.f5372m;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
        a();
        Object obj = this.f5367h;
        RememberObserver rememberObserver = obj instanceof RememberObserver ? (RememberObserver) obj : null;
        if (rememberObserver != null) {
            rememberObserver.onAbandoned();
        }
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected void onDraw(DrawScope drawScope) {
        this.f5362b.setValue(Size.m1652boximpl(drawScope.mo2325getSizeNHjbRc()));
        Painter painterD = d();
        if (painterD != null) {
            painterD.m2400drawx_KDEd0(drawScope, drawScope.mo2325getSizeNHjbRc(), b(), c());
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
        a();
        Object obj = this.f5367h;
        RememberObserver rememberObserver = obj instanceof RememberObserver ? (RememberObserver) obj : null;
        if (rememberObserver != null) {
            rememberObserver.onForgotten();
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
        if (this.f5361a != null) {
            return;
        }
        s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.f5361a = sVarCoroutineScope;
        Object obj = this.f5367h;
        RememberObserver rememberObserver = obj instanceof RememberObserver ? (RememberObserver) obj : null;
        if (rememberObserver != null) {
            rememberObserver.onRemembered();
        }
        if (!this.f5372m) {
            BuildersKt__Builders_commonKt.launch$default(sVarCoroutineScope, null, null, new AnonymousClass1(null), 3, null);
        } else {
            Drawable placeholder = ImageRequest.newBuilder$default(getRequest(), null, 1, null).defaults(getImageLoader().getDefaults()).build().getPlaceholder();
            o(new State.Loading(placeholder != null ? l(placeholder) : null));
        }
    }

    public final void setContentScale$coil_compose_base_release(@NotNull ContentScale contentScale) {
        this.f5370k = contentScale;
    }

    /* JADX INFO: renamed from: setFilterQuality-vDHp3xo$coil_compose_base_release, reason: not valid java name */
    public final void m4403setFilterQualityvDHp3xo$coil_compose_base_release(int i10) {
        this.f5371l = i10;
    }

    public final void setImageLoader$coil_compose_base_release(@NotNull ImageLoader imageLoader) {
        this.f5375p.setValue(imageLoader);
    }

    public final void setOnState$coil_compose_base_release(@Nullable l lVar) {
        this.f5369j = lVar;
    }

    public final void setPreview$coil_compose_base_release(boolean z10) {
        this.f5372m = z10;
    }

    public final void setRequest$coil_compose_base_release(@NotNull ImageRequest imageRequest) {
        this.f5374o.setValue(imageRequest);
    }

    public final void setTransform$coil_compose_base_release(@NotNull l lVar) {
        this.f5368i = lVar;
    }
}
