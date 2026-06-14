package io.bidmachine.util;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SdkDispatchers {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f64802g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final SdkDispatchers f64803h = new SdkDispatchers(new oc.a() { // from class: io.bidmachine.util.SdkDispatchers$Companion$default$1
        @Override // oc.a
        @NotNull
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getMain();
        }
    }, new oc.a() { // from class: io.bidmachine.util.SdkDispatchers$Companion$default$2
        @Override // oc.a
        @NotNull
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getIO();
        }
    }, new oc.a() { // from class: io.bidmachine.util.SdkDispatchers$Companion$default$3
        @Override // oc.a
        @NotNull
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getDefault();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.a f64804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.a f64805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.a f64806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlin.f f64807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.f f64808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kotlin.f f64809f;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final SdkDispatchers getDefault() {
            return SdkDispatchers.f64803h;
        }

        private a() {
        }
    }

    public SdkDispatchers(@NotNull oc.a mainProvider, @NotNull oc.a ioProvider, @NotNull oc.a defaultProvider) {
        Intrinsics.checkNotNullParameter(mainProvider, "mainProvider");
        Intrinsics.checkNotNullParameter(ioProvider, "ioProvider");
        Intrinsics.checkNotNullParameter(defaultProvider, "defaultProvider");
        this.f64804a = mainProvider;
        this.f64805b = ioProvider;
        this.f64806c = defaultProvider;
        this.f64807d = kotlin.g.lazy(new oc.a() { // from class: io.bidmachine.util.SdkDispatchers$main$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final CoroutineDispatcher invoke() {
                return (CoroutineDispatcher) this.this$0.f64804a.invoke();
            }
        });
        this.f64808e = kotlin.g.lazy(new oc.a() { // from class: io.bidmachine.util.SdkDispatchers$io$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final CoroutineDispatcher invoke() {
                return (CoroutineDispatcher) this.this$0.f64805b.invoke();
            }
        });
        this.f64809f = kotlin.g.lazy(new oc.a() { // from class: io.bidmachine.util.SdkDispatchers$default$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final CoroutineDispatcher invoke() {
                return (CoroutineDispatcher) this.this$0.f64806c.invoke();
            }
        });
    }

    @NotNull
    public final CoroutineDispatcher getDefault() {
        return (CoroutineDispatcher) this.f64809f.getValue();
    }

    @NotNull
    public final CoroutineDispatcher getIo() {
        return (CoroutineDispatcher) this.f64808e.getValue();
    }

    @NotNull
    public final CoroutineDispatcher getMain() {
        return (CoroutineDispatcher) this.f64807d.getValue();
    }
}
