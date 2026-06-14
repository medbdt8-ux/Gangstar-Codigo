package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f51876a = new a();

        public a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.b$b, reason: collision with other inner class name */
    public static final class C0703b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0703b f51877a = new C0703b();

        public C0703b() {
            super(null);
        }
    }

    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f51878a = new c();

        public c() {
            super(null);
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class d extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c f51879a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.f51879a = error;
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c a() {
            return this.f51879a;
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c b() {
            return this.f51879a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.areEqual(this.f51879a, ((d) obj).f51879a);
        }

        public int hashCode() {
            return this.f51879a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(error=" + this.f51879a + ')';
        }

        @NotNull
        public final d a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new d(error);
        }

        public static /* synthetic */ d a(d dVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                cVar = dVar.f51879a;
            }
            return dVar.a(cVar);
        }
    }

    public /* synthetic */ b(l lVar) {
        this();
    }

    public b() {
    }
}
