package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e0<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f65594c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final T f65595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Throwable f65596b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final e0 a(@NotNull Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            kotlin.jvm.internal.l lVar = null;
            return new e0(lVar, error, lVar);
        }

        private a() {
        }

        @NotNull
        public final e0 a(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return a(new Throwable(message));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final <T> e0<T> a(T t10) {
            return new e0<>(t10, null, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ e0(Object obj, Throwable th, kotlin.jvm.internal.l lVar) {
        this(obj, th);
    }

    @NotNull
    public final Throwable a() throws f0 {
        Throwable th = this.f65596b;
        if (th != null) {
            return th;
        }
        throw new f0("No error, result is " + this.f65595a);
    }

    @NotNull
    public final T b() throws f0 {
        T t10 = this.f65595a;
        if (t10 != null) {
            return t10;
        }
        throw new f0("No result, error is " + this.f65596b);
    }

    public final boolean c() {
        return this.f65595a == null;
    }

    private e0(T t10, Throwable th) {
        this.f65595a = t10;
        this.f65596b = th;
    }
}
