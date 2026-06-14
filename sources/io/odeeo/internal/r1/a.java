package io.odeeo.internal.r1;

import io.odeeo.internal.d1.b;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface a {

    /* JADX INFO: renamed from: io.odeeo.internal.r1.a$a, reason: collision with other inner class name */
    public static final class C1009a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final b f74799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.w1.a f74800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final AtomicReference<io.odeeo.internal.d1.a> f74801c;

        public C1009a(@NotNull b omSdkFactory, @NotNull io.odeeo.internal.w1.a logger) {
            Intrinsics.checkNotNullParameter(omSdkFactory, "omSdkFactory");
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.f74799a = omSdkFactory;
            this.f74800b = logger;
            this.f74801c = new AtomicReference<>(null);
        }

        @Override // io.odeeo.internal.r1.a
        @Nullable
        public io.odeeo.internal.d1.a createAndStore() {
            try {
                io.odeeo.internal.d1.a andSet = this.f74801c.getAndSet(null);
                if (andSet != null) {
                    andSet.stopSession();
                }
                io.odeeo.internal.d1.a aVarCreate = this.f74799a.create();
                this.f74801c.set(aVarCreate);
                this.f74800b.d("Created and stored new OM SDK instance");
                return aVarCreate;
            } catch (Exception e10) {
                this.f74800b.e("Failed to create OM SDK instance", e10);
                return null;
            }
        }

        @Override // io.odeeo.internal.r1.a
        @Nullable
        public io.odeeo.internal.d1.a get() {
            return this.f74801c.get();
        }

        @Override // io.odeeo.internal.r1.a
        public void stopAndClear() {
            io.odeeo.internal.d1.a andSet = this.f74801c.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.stopSession();
                    this.f74800b.d("Stopped and cleared OM SDK instance");
                } catch (Exception e10) {
                    this.f74800b.e("Error stopping OM SDK instance", e10);
                }
            }
        }
    }

    @Nullable
    io.odeeo.internal.d1.a createAndStore();

    @Nullable
    io.odeeo.internal.d1.a get();

    void stopAndClear();
}
