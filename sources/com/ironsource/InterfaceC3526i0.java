package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3526i0 {

    /* JADX INFO: renamed from: com.ironsource.i0$a */
    public static final class a implements InterfaceC3526i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final C0448a f37336c = new C0448a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f37337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f37338b;

        /* JADX INFO: renamed from: com.ironsource.i0$a$a, reason: collision with other inner class name */
        public static final class C0448a {
            public /* synthetic */ C0448a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final a a(@Nullable String str) {
                return new a(str);
            }

            private C0448a() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        public final a a(@Nullable String str) {
            return new a(str);
        }

        @Nullable
        public final String b() {
            return this.f37337a;
        }

        @Nullable
        public final String c() {
            return this.f37337a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f37337a, ((a) obj).f37337a);
        }

        public int hashCode() {
            String str = this.f37337a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotReady(reason=" + this.f37337a + ")";
        }

        public a(@Nullable String str) {
            this.f37337a = str;
        }

        public static /* synthetic */ a a(a aVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f37337a;
            }
            return aVar.a(str);
        }

        public /* synthetic */ a(String str, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : str);
        }

        @Override // com.ironsource.InterfaceC3526i0
        public boolean a() {
            return this.f37338b;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.i0$b */
    public static final class b implements InterfaceC3526i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f37339a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final boolean f37340b = true;

        private b() {
        }

        @Override // com.ironsource.InterfaceC3526i0
        public boolean a() {
            return f37340b;
        }
    }

    boolean a();
}
