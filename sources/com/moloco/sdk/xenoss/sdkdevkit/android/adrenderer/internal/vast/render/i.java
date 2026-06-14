package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i {

    public static final class a extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f52341a;

        public a(long j10) {
            super(null);
            this.f52341a = j10;
        }

        public final long a() {
            return this.f52341a;
        }
    }

    public static final class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f52342a = new b();

        public b() {
            super(null);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class c extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f52343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f52344b;

        public c(long j10, long j11) {
            super(null);
            this.f52343a = j10;
            this.f52344b = j11;
        }

        public final long a() {
            return this.f52343a;
        }

        public final long b() {
            return this.f52344b;
        }

        public final long c() {
            return this.f52343a;
        }

        public final long d() {
            return this.f52344b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f52343a == cVar.f52343a && this.f52344b == cVar.f52344b;
        }

        public int hashCode() {
            return (Long.hashCode(this.f52343a) * 31) + Long.hashCode(this.f52344b);
        }

        @NotNull
        public String toString() {
            return "Position(currentPositionMillis=" + this.f52343a + ", totalDurationMillis=" + this.f52344b + ')';
        }

        @NotNull
        public final c a(long j10, long j11) {
            return new c(j10, j11);
        }

        public static /* synthetic */ c a(c cVar, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = cVar.f52343a;
            }
            if ((i10 & 2) != 0) {
                j11 = cVar.f52344b;
            }
            return cVar.a(j10, j11);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class d extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f52345a;

        public d(long j10) {
            super(null);
            this.f52345a = j10;
        }

        public final long a() {
            return this.f52345a;
        }

        public final long b() {
            return this.f52345a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f52345a == ((d) obj).f52345a;
        }

        public int hashCode() {
            return Long.hashCode(this.f52345a);
        }

        @NotNull
        public String toString() {
            return "Preparing(totalDurationMillis=" + this.f52345a + ')';
        }

        @NotNull
        public final d a(long j10) {
            return new d(j10);
        }

        public static /* synthetic */ d a(d dVar, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = dVar.f52345a;
            }
            return dVar.a(j10);
        }
    }

    public /* synthetic */ i(kotlin.jvm.internal.l lVar) {
        this();
    }

    public i() {
    }
}
