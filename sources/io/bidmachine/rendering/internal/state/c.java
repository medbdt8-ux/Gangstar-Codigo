package io.bidmachine.rendering.internal.state;

import io.bidmachine.rendering.internal.g;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final g f64367n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final f f64368o;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            c cVar = c.this;
            return new b(cVar, cVar.n());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String parent, g coroutineDispatchers) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        this.f64367n = coroutineDispatchers;
        this.f64368o = kotlin.g.lazy(LazyThreadSafetyMode.f77505b, (oc.a) new a());
    }

    public final g n() {
        return this.f64367n;
    }

    public final b o() {
        return (b) this.f64368o.getValue();
    }
}
