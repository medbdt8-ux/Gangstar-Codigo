package com.moloco.sdk.internal.ilrd;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {

    @StabilityInferred(parameters = 1)
    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48134a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f48134a = reason;
        }

        @NotNull
        public final String a() {
            return this.f48134a;
        }

        @NotNull
        public final String b() {
            return this.f48134a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f48134a, ((a) obj).f48134a);
        }

        public int hashCode() {
            return this.f48134a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(reason=" + this.f48134a + ')';
        }

        @NotNull
        public final a a(@NotNull String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new a(reason);
        }

        public static /* synthetic */ a a(a aVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f48134a;
            }
            return aVar.a(str);
        }
    }

    public static final class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f48135a = new b();

        public b() {
            super(null);
        }
    }

    public static final class c extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f48136a = new c();

        public c() {
            super(null);
        }
    }

    public /* synthetic */ g(l lVar) {
        this();
    }

    public g() {
    }
}
