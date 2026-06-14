package com.moloco.sdk.internal.services;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    @StabilityInferred(parameters = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f49290a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String id2) {
            super(null);
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f49290a = id2;
        }

        @NotNull
        public final String a() {
            return this.f49290a;
        }

        @NotNull
        public final String b() {
            return this.f49290a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f49290a, ((a) obj).f49290a);
        }

        public int hashCode() {
            return this.f49290a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Available(id=" + this.f49290a + ')';
        }

        @NotNull
        public final a a(@NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return new a(id2);
        }

        public static /* synthetic */ a a(a aVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f49290a;
            }
            return aVar.a(str);
        }
    }

    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f49291a = new b();

        public b() {
            super(null);
        }
    }

    public /* synthetic */ c(kotlin.jvm.internal.l lVar) {
        this();
    }

    public c() {
    }
}
