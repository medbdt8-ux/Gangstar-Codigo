package com.ironsource;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3812ye implements InterfaceC3795xe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final K8 f39906a;

    /* JADX INFO: renamed from: com.ironsource.ye$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f39907a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final String f39908b = "sessionNumber";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final String f39909c = "firstSessionTimestamp";

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3812ye() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.ironsource.InterfaceC3829ze
    public void a(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f39906a.a(context, a.f39908b, i10);
    }

    @Override // com.ironsource.InterfaceC3829ze
    public int b(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.f39906a.b(context, a.f39908b, i10);
    }

    public C3812ye(@NotNull K8 sdkSharedPref) {
        Intrinsics.checkNotNullParameter(sdkSharedPref, "sdkSharedPref");
        this.f39906a = sdkSharedPref;
    }

    @Override // com.ironsource.InterfaceC3506ge
    public long a(@NotNull Context context, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.f39906a.b(context, "firstSessionTimestamp", j10);
    }

    @Override // com.ironsource.InterfaceC3506ge
    public void b(@NotNull Context context, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f39906a.a(context, "firstSessionTimestamp", j10);
    }

    public /* synthetic */ C3812ye(K8 k82, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? new Ae() : k82);
    }
}
