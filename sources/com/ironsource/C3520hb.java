package com.ironsource;

import com.ironsource.InterfaceC3537ib;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.hb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3520hb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3553jb f37301a;

    /* JADX INFO: renamed from: com.ironsource.hb$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private C3520hb f37302a = new C3520hb(null);

        @NotNull
        public final a a(@NotNull String adUnitId) {
            Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
            this.f37302a.a(adUnitId);
            return this;
        }

        @NotNull
        public final a b(@NotNull String placementName) {
            Intrinsics.checkNotNullParameter(placementName, "placementName");
            this.f37302a.b(placementName);
            return this;
        }

        @NotNull
        public final a a(@NotNull InterfaceC3587lb listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f37302a.a(listener);
            return this;
        }

        @NotNull
        public final C3520hb a() {
            return this.f37302a;
        }
    }

    public /* synthetic */ C3520hb(kotlin.jvm.internal.l lVar) {
        this();
    }

    @Nullable
    public final String c() {
        return this.f37301a.i();
    }

    @Nullable
    public final String d() {
        return this.f37301a.j();
    }

    @Nullable
    public final InterfaceC3537ib.a e() {
        return this.f37301a.k();
    }

    @Nullable
    public final AdapterNativeAdViewBinder f() {
        return this.f37301a.l();
    }

    @Nullable
    public final String g() {
        return this.f37301a.m();
    }

    public final void h() {
        this.f37301a.n();
    }

    private C3520hb() {
        this.f37301a = new C3553jb(C3771w7.f39738a.a(), this);
    }

    public final void a() {
        this.f37301a.f();
    }

    @Nullable
    public final String b() {
        return this.f37301a.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        this.f37301a.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        this.f37301a.b(str);
    }

    public final void a(@Nullable InterfaceC3587lb interfaceC3587lb) {
        this.f37301a.a(interfaceC3587lb);
    }
}
