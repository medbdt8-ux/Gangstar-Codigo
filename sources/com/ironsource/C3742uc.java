package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3742uc implements InterfaceC3692rd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f39584a;

    /* JADX INFO: renamed from: com.ironsource.uc$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f39585a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final String f39586b = "IronSource";

        private a() {
        }
    }

    public C3742uc(@NotNull String networkInstanceId) {
        Intrinsics.checkNotNullParameter(networkInstanceId, "networkInstanceId");
        this.f39584a = networkInstanceId;
    }

    @Override // com.ironsource.InterfaceC3692rd
    @NotNull
    public String value() {
        if (this.f39584a.length() == 0) {
            return "";
        }
        if (Intrinsics.areEqual(this.f39584a, "0") || Intrinsics.areEqual(this.f39584a, "IronSource")) {
            return "IronSource";
        }
        return "IronSource_" + this.f39584a;
    }
}
