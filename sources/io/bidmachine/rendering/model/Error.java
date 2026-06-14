package io.bidmachine.rendering.model;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class Error {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64553b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64554a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final Error create(@NotNull Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            String message = throwable.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new Error(message);
        }

        private a() {
        }
    }

    public Error(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f64554a = message;
    }

    @NotNull
    public static final Error create(@NotNull Throwable th) {
        return f64553b.create(th);
    }

    @NotNull
    public final String getMessage() {
        return this.f64554a;
    }

    @NotNull
    public String toString() {
        return this.f64554a;
    }
}
