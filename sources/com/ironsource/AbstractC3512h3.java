package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3512h3 implements InterfaceC3600m7 {

    /* JADX INFO: renamed from: com.ironsource.h3$a */
    public static final class a extends AbstractC3512h3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final b f37253a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull b firstReason) {
            super(null);
            Intrinsics.checkNotNullParameter(firstReason, "firstReason");
            this.f37253a = firstReason;
        }

        @NotNull
        public final a a(@NotNull b firstReason) {
            Intrinsics.checkNotNullParameter(firstReason, "firstReason");
            return new a(firstReason);
        }

        @NotNull
        public final b d() {
            return this.f37253a;
        }

        @NotNull
        public final b e() {
            return this.f37253a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f37253a, ((a) obj).f37253a);
        }

        public int hashCode() {
            return this.f37253a.hashCode();
        }

        @NotNull
        public String toString() {
            return "First(firstReason=" + this.f37253a + ")";
        }

        public static /* synthetic */ a a(a aVar, b bVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bVar = aVar.f37253a;
            }
            return aVar.a(bVar);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.h3$b */
    public static abstract class b implements InterfaceC3600m7 {

        /* JADX INFO: renamed from: com.ironsource.h3$b$a */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final a f37254a = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h3$b$b, reason: collision with other inner class name */
        public static final class C0444b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final C0444b f37255a = new C0444b();

            private C0444b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h3$b$c */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final c f37256a = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Override // com.ironsource.InterfaceC3600m7
        @NotNull
        public String a() {
            if (this instanceof a) {
                return "PublisherLoadFail";
            }
            if (this instanceof C0444b) {
                return "PublisherLoadSuccess";
            }
            if (this instanceof c) {
                return "ResumeAutoRefresh";
            }
            throw new NoWhenBranchMatchedException();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.h3$c */
    public static final class c extends AbstractC3512h3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f37257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final d f37258b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j10, @NotNull d recurringReason) {
            super(null);
            Intrinsics.checkNotNullParameter(recurringReason, "recurringReason");
            this.f37257a = j10;
            this.f37258b = recurringReason;
        }

        @NotNull
        public final c a(long j10, @NotNull d recurringReason) {
            Intrinsics.checkNotNullParameter(recurringReason, "recurringReason");
            return new c(j10, recurringReason);
        }

        public final long d() {
            return this.f37257a;
        }

        @NotNull
        public final d e() {
            return this.f37258b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f37257a == cVar.f37257a && Intrinsics.areEqual(this.f37258b, cVar.f37258b);
        }

        @NotNull
        public final d f() {
            return this.f37258b;
        }

        public final long g() {
            return this.f37257a;
        }

        public int hashCode() {
            return (Long.hashCode(this.f37257a) * 31) + this.f37258b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Recurring(reloadDuration=" + this.f37257a + ", recurringReason=" + this.f37258b + ")";
        }

        public static /* synthetic */ c a(c cVar, long j10, d dVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = cVar.f37257a;
            }
            if ((i10 & 2) != 0) {
                dVar = cVar.f37258b;
            }
            return cVar.a(j10, dVar);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.h3$d */
    public static abstract class d implements InterfaceC3600m7 {

        /* JADX INFO: renamed from: com.ironsource.h3$d$a */
        public static final class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final a f37259a = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h3$d$b */
        public static final class b extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final b f37260a = new b();

            private b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h3$d$c */
        public static final class c extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final c f37261a = new c();

            private c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h3$d$d, reason: collision with other inner class name */
        public static final class C0445d extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final C0445d f37262a = new C0445d();

            private C0445d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h3$d$e */
        public static final class e extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final e f37263a = new e();

            private e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h3$d$f */
        public static final class f extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f37264a;

            public f(long j10) {
                super(null);
                this.f37264a = j10;
            }

            @NotNull
            public final f a(long j10) {
                return new f(j10);
            }

            public final long c() {
                return this.f37264a;
            }

            public final long d() {
                return this.f37264a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && this.f37264a == ((f) obj).f37264a;
            }

            public int hashCode() {
                return Long.hashCode(this.f37264a);
            }

            @NotNull
            public String toString() {
                return "ResumeVisibility(notVisibleDuration=" + this.f37264a + ")";
            }

            public static /* synthetic */ f a(f fVar, long j10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = fVar.f37264a;
                }
                return fVar.a(j10);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h3$d$g */
        public static final class g extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final g f37265a = new g();

            private g() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h3$d$h */
        public static final class h extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final h f37266a = new h();

            private h() {
                super(null);
            }
        }

        public /* synthetic */ d(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Override // com.ironsource.InterfaceC3600m7
        @NotNull
        public String a() {
            if (this instanceof f) {
                return "ResumeVisibility";
            }
            if (this instanceof a) {
                return "PublisherLoadFail";
            }
            if (this instanceof b) {
                return "PublisherLoadSuccess";
            }
            if (this instanceof e) {
                return "ResumeAutoRefresh";
            }
            if (this instanceof c) {
                return "ReloadFailAfterTimer";
            }
            if (this instanceof C0445d) {
                return "ReloadSuccessAfterTimer";
            }
            if (this instanceof g) {
                return "TimerAfterReloadFail";
            }
            if (this instanceof h) {
                return "TimerAfterReloadSuccess";
            }
            throw new NoWhenBranchMatchedException();
        }

        public final long b() {
            if (this instanceof f) {
                return ((f) this).d();
            }
            return 0L;
        }

        private d() {
        }
    }

    public /* synthetic */ AbstractC3512h3(kotlin.jvm.internal.l lVar) {
        this();
    }

    @Override // com.ironsource.InterfaceC3600m7
    @NotNull
    public String a() {
        if (this instanceof a) {
            return ((a) this).e().a();
        }
        if (this instanceof c) {
            return ((c) this).f().a();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final long b() {
        if (this instanceof a) {
            return 0L;
        }
        if (this instanceof c) {
            return ((c) this).f().b();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final long c() {
        if (this instanceof a) {
            return 0L;
        }
        if (this instanceof c) {
            return ((c) this).g();
        }
        throw new NoWhenBranchMatchedException();
    }

    private AbstractC3512h3() {
    }
}
