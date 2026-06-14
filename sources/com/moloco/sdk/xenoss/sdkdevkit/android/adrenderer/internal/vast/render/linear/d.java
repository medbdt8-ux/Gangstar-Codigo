package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {

    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f52381a = new a();

        public a() {
            super(null);
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f52382a = new b();

        public b() {
            super(null);
        }
    }

    public static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f52383a = new c();

        public c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.d$d, reason: collision with other inner class name */
    @StabilityInferred(parameters = 1)
    public static final class C0721d extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l f52384a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0721d(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.f52384a = error;
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l a() {
            return this.f52384a;
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l b() {
            return this.f52384a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0721d) && this.f52384a == ((C0721d) obj).f52384a;
        }

        public int hashCode() {
            return this.f52384a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(error=" + this.f52384a + ')';
        }

        @NotNull
        public final C0721d a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new C0721d(error);
        }

        public static /* synthetic */ C0721d a(C0721d c0721d, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l lVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                lVar = c0721d.f52384a;
            }
            return c0721d.a(lVar);
        }
    }

    public static final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f52385a = new e();

        public e() {
            super(null);
        }
    }

    public /* synthetic */ d(kotlin.jvm.internal.l lVar) {
        this();
    }

    public d() {
    }
}
