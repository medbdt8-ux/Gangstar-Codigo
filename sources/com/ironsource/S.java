package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class S implements bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f35700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final InterfaceC3568k9 f35701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f35702c;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35703a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C3769w5.f39730a.r();
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f35704a = new b();

        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C3769w5.f39730a.o();
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f35705a = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C3769w5.f39730a.n();
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f35706a = new d();

        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C3769w5.f39730a.q();
        }
    }

    static final class e extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f35707a = new e();

        e() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C3769w5.f39730a.o();
        }
    }

    static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f35708a = new f();

        f() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C3769w5.f39730a.g();
        }
    }

    public S(@NotNull String adm, @Nullable InterfaceC3568k9 interfaceC3568k9, boolean z10) {
        Intrinsics.checkNotNullParameter(adm, "adm");
        this.f35700a = adm;
        this.f35701b = interfaceC3568k9;
        this.f35702c = z10;
    }

    @Override // com.ironsource.bg
    public void a() throws C3523he {
        a(this.f35702c, a.f35703a);
        a(this.f35701b != null, b.f35704a);
        InterfaceC3568k9 interfaceC3568k9 = this.f35701b;
        if (interfaceC3568k9 != null) {
            if (interfaceC3568k9.f() == EnumC3602m9.NonBidder) {
                a(this.f35700a.length() == 0, c.f35705a);
            }
            if (interfaceC3568k9.f() == EnumC3602m9.Bidder) {
                a(this.f35700a.length() > 0, d.f35706a);
            }
            a(interfaceC3568k9.f() != EnumC3602m9.NotSupported, e.f35707a);
            a(interfaceC3568k9.e().length() > 0, f.f35708a);
        }
    }
}
