package io.odeeo.internal.d1;

import io.odeeo.internal.d1.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface b {

    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.w1.a f71535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.k2.g f71536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final g f71537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final e f71538d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final i f71539e;

        public a(@NotNull io.odeeo.internal.w1.a logger, @NotNull io.odeeo.internal.k2.g dispatcherProvider, @NotNull g resourceProvider, @NotNull e omidJsProvider, @NotNull i verificationResourceProvider) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
            Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
            Intrinsics.checkNotNullParameter(omidJsProvider, "omidJsProvider");
            Intrinsics.checkNotNullParameter(verificationResourceProvider, "verificationResourceProvider");
            this.f71535a = logger;
            this.f71536b = dispatcherProvider;
            this.f71537c = resourceProvider;
            this.f71538d = omidJsProvider;
            this.f71539e = verificationResourceProvider;
        }

        @Override // io.odeeo.internal.d1.b
        @NotNull
        public io.odeeo.internal.d1.a create() {
            return new a.C0951a(this.f71535a, this.f71537c, this.f71538d, this.f71539e, null, null, null, null, this.f71536b, null, 752, null);
        }
    }

    @NotNull
    io.odeeo.internal.d1.a create();
}
