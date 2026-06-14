package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.j4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3546j4 {

    /* JADX INFO: renamed from: com.ironsource.j4$a */
    public static final class a implements InterfaceC3546j4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f37439a;

        public a(boolean z10) {
            this.f37439a = z10;
        }

        @Override // com.ironsource.InterfaceC3546j4
        public void a() {
            C3789x8.a(Xd.f36104x, new C3704s8().a(D5.f34592y, Boolean.valueOf(this.f37439a)).a());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.j4$b */
    public static final class b implements InterfaceC3546j4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f37440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f37441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final InterfaceC3667q4 f37442c;

        public b(boolean z10, long j10, @NotNull InterfaceC3667q4 currentTimeProvider) {
            Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
            this.f37440a = z10;
            this.f37441b = j10;
            this.f37442c = currentTimeProvider;
        }

        @Override // com.ironsource.InterfaceC3546j4
        public void a() {
            C3704s8 c3704s8A = new C3704s8().a(D5.f34592y, Boolean.valueOf(this.f37440a));
            if (this.f37441b > 0) {
                c3704s8A.a(D5.B, Long.valueOf(this.f37442c.a() - this.f37441b));
            }
            C3789x8.a(Xd.f36103w, c3704s8A.a());
        }

        @NotNull
        public final InterfaceC3667q4 b() {
            return this.f37442c;
        }
    }

    void a();
}
