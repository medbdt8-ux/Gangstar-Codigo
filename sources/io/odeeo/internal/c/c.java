package io.odeeo.internal.c;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c<V, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f70420a = new a(null);

    public static final class a {
        public a() {
        }

        @NotNull
        public final <V> c<V, Exception> of(@NotNull oc.a function) {
            Intrinsics.checkNotNullParameter(function, "function");
            try {
                return new b(function.invoke());
            } catch (Exception e10) {
                return new io.odeeo.internal.c.a(e10);
            }
        }

        public /* synthetic */ a(l lVar) {
            this();
        }
    }

    public c() {
    }

    @Nullable
    public abstract V component1();

    @Nullable
    public abstract E component2();

    public /* synthetic */ c(l lVar) {
        this();
    }
}
