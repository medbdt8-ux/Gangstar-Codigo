package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.qe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3677qe {

    /* JADX INFO: renamed from: com.ironsource.qe$a */
    public static final class a implements InterfaceC3677qe {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final C3489fe f38759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f38760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f38761c;

        public a(@NotNull C3489fe error, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.f38759a = error;
            this.f38760b = str;
            this.f38761c = str2;
        }

        @NotNull
        public final C3489fe a() {
            return this.f38759a;
        }

        @Nullable
        public final String b() {
            return this.f38760b;
        }

        @Nullable
        public final String c() {
            return this.f38761c;
        }

        @NotNull
        public final C3489fe d() {
            return this.f38759a;
        }

        @Nullable
        public final String e() {
            return this.f38761c;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f38759a, aVar.f38759a) && Intrinsics.areEqual(this.f38760b, aVar.f38760b) && Intrinsics.areEqual(this.f38761c, aVar.f38761c);
        }

        @Nullable
        public final String f() {
            return this.f38760b;
        }

        public int hashCode() {
            int iHashCode = this.f38759a.hashCode() * 31;
            String str = this.f38760b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f38761c;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Failure(error=" + this.f38759a + ", url=" + this.f38760b + ", json=" + this.f38761c + ")";
        }

        public /* synthetic */ a(C3489fe c3489fe, String str, String str2, int i10, kotlin.jvm.internal.l lVar) {
            this(c3489fe, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
        }

        @NotNull
        public final a a(@NotNull C3489fe error, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new a(error, str, str2);
        }

        public static /* synthetic */ a a(a aVar, C3489fe c3489fe, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                c3489fe = aVar.f38759a;
            }
            if ((i10 & 2) != 0) {
                str = aVar.f38760b;
            }
            if ((i10 & 4) != 0) {
                str2 = aVar.f38761c;
            }
            return aVar.a(c3489fe, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.qe$b */
    public static final class b implements InterfaceC3677qe {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final C3607me f38762a;

        public b(@NotNull C3607me sdkInitResponse) {
            Intrinsics.checkNotNullParameter(sdkInitResponse, "sdkInitResponse");
            this.f38762a = sdkInitResponse;
        }

        @NotNull
        public final C3607me a() {
            return this.f38762a;
        }

        @NotNull
        public final C3607me b() {
            return this.f38762a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f38762a, ((b) obj).f38762a);
        }

        public int hashCode() {
            return this.f38762a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(sdkInitResponse=" + this.f38762a + ")";
        }

        @NotNull
        public final b a(@NotNull C3607me sdkInitResponse) {
            Intrinsics.checkNotNullParameter(sdkInitResponse, "sdkInitResponse");
            return new b(sdkInitResponse);
        }

        public static /* synthetic */ b a(b bVar, C3607me c3607me, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                c3607me = bVar.f38762a;
            }
            return bVar.a(c3607me);
        }
    }
}
