package com.ironsource;

import com.ironsource.InterfaceC3414b7;
import com.ironsource.Lf;
import com.ironsource.Y6;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.h4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3513h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f37267a = c.f37274a;

    /* JADX INFO: renamed from: com.ironsource.h4$a */
    public static final class a implements InterfaceC3513h4 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final X6 f37268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final Lf f37269c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final AtomicBoolean f37270d;

        /* JADX INFO: renamed from: com.ironsource.h4$a$a, reason: collision with other inner class name */
        public static final class C0446a implements Lf.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f37271a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f37272b;

            C0446a(d dVar, a aVar) {
                this.f37271a = dVar;
                this.f37272b = aVar;
            }

            @Override // com.ironsource.Lf.a
            public void a() {
                this.f37271a.a(new InterfaceC3414b7.a(new Y6.a(this.f37272b.f37268b.b())));
                this.f37272b.f37270d.set(false);
            }
        }

        public a(@NotNull X6 config, @NotNull Lf timer) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(timer, "timer");
            this.f37268b = config;
            this.f37269c = timer;
            this.f37270d = new AtomicBoolean(false);
        }

        @Override // com.ironsource.InterfaceC3513h4
        public synchronized void a(@NotNull d callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (this.f37270d.compareAndSet(false, true)) {
                this.f37269c.a(new C0446a(callback, this));
            }
        }

        @Override // com.ironsource.InterfaceC3513h4
        public synchronized void a() {
            this.f37269c.cancel();
            this.f37270d.set(false);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.h4$b */
    public static final class b implements InterfaceC3513h4 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f37273b = new b();

        private b() {
        }

        @Override // com.ironsource.InterfaceC3513h4
        public void a() {
        }

        @Override // com.ironsource.InterfaceC3513h4
        public void a(@NotNull d callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.h4$d */
    public interface d {
        void a(@NotNull InterfaceC3414b7 interfaceC3414b7);
    }

    @NotNull
    static InterfaceC3513h4 a(@NotNull Z6 z62) {
        return f37267a.a(z62);
    }

    void a();

    void a(@NotNull d dVar);

    /* JADX INFO: renamed from: com.ironsource.h4$c */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ c f37274a = new c();

        private c() {
        }

        @NotNull
        public final InterfaceC3513h4 a(@NotNull Z6 featureFlag) {
            Intrinsics.checkNotNullParameter(featureFlag, "featureFlag");
            if (!featureFlag.b()) {
                return b.f37273b;
            }
            W6 w62 = new W6(featureFlag);
            Lf.b bVar = new Lf.b();
            bVar.b(w62.a());
            bVar.a(w62.a());
            return new a(w62, new Lf.d().a(bVar));
        }

        @NotNull
        public final InterfaceC3513h4 a() {
            return b.f37273b;
        }
    }
}
