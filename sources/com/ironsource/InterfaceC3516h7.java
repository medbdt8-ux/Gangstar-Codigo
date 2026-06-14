package com.ironsource;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.h7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3516h7 {

    /* JADX INFO: renamed from: com.ironsource.h7$a */
    public interface a extends InterfaceC3516h7 {

        /* JADX INFO: renamed from: com.ironsource.h7$a$a, reason: collision with other inner class name */
        public static final class C0447a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            private final Exception f37284a;

            public C0447a(@NotNull Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.f37284a = exception;
            }

            @NotNull
            public final C0447a a(@NotNull Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                return new C0447a(exception);
            }

            @Override // com.ironsource.InterfaceC3516h7.a
            public boolean b() {
                return true;
            }

            @NotNull
            public final Exception c() {
                return this.f37284a;
            }

            @NotNull
            public final Exception d() {
                return this.f37284a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0447a) && Intrinsics.areEqual(this.f37284a, ((C0447a) obj).f37284a);
            }

            public int hashCode() {
                return this.f37284a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Exception(exception=" + this.f37284a + ")";
            }

            public static /* synthetic */ C0447a a(C0447a c0447a, Exception exc, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    exc = c0447a.f37284a;
                }
                return c0447a.a(exc);
            }

            @Override // com.ironsource.InterfaceC3516h7.a
            @NotNull
            public String a() {
                String message = this.f37284a.getMessage();
                if (message == null) {
                    message = "No message";
                }
                return "Exception - " + message;
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h7$a$b */
        public static final class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f37285a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            private final String f37286b;

            public b(int i10, @Nullable String str) {
                this.f37285a = i10;
                this.f37286b = str;
            }

            @NotNull
            public final b a(int i10, @Nullable String str) {
                return new b(i10, str);
            }

            @Override // com.ironsource.InterfaceC3516h7.a
            public boolean b() {
                return this.f37285a != 400;
            }

            public final int c() {
                return this.f37285a;
            }

            @Nullable
            public final String d() {
                return this.f37286b;
            }

            public final int e() {
                return this.f37285a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.f37285a == bVar.f37285a && Intrinsics.areEqual(this.f37286b, bVar.f37286b);
            }

            @Nullable
            public final String f() {
                return this.f37286b;
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.f37285a) * 31;
                String str = this.f37286b;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "HttpError(errorCode=" + this.f37285a + ", errorMessage=" + this.f37286b + ")";
            }

            public static /* synthetic */ b a(b bVar, int i10, String str, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    i10 = bVar.f37285a;
                }
                if ((i11 & 2) != 0) {
                    str = bVar.f37286b;
                }
                return bVar.a(i10, str);
            }

            @Override // com.ironsource.InterfaceC3516h7.a
            @NotNull
            public String a() {
                int i10 = this.f37285a;
                String str = this.f37286b;
                if (str == null) {
                    str = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
                }
                return "HTTP Error - Code: " + i10 + ", Message: " + str;
            }
        }

        /* JADX INFO: renamed from: com.ironsource.h7$a$c */
        public static final class c implements a {
            @Override // com.ironsource.InterfaceC3516h7.a
            @NotNull
            public String a() {
                return "Parse Error - Unable to parse the response";
            }

            @Override // com.ironsource.InterfaceC3516h7.a
            public boolean b() {
                return true;
            }
        }

        @NotNull
        String a();

        boolean b();
    }

    /* JADX INFO: renamed from: com.ironsource.h7$b */
    public static final class b implements InterfaceC3516h7 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37287a;

        public b(@NotNull String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.f37287a = response;
        }

        @NotNull
        public final b a(@NotNull String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            return new b(response);
        }

        @NotNull
        public final String c() {
            return this.f37287a;
        }

        @NotNull
        public final String d() {
            return this.f37287a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f37287a, ((b) obj).f37287a);
        }

        public int hashCode() {
            return this.f37287a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(response=" + this.f37287a + ")";
        }

        public static /* synthetic */ b a(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f37287a;
            }
            return bVar.a(str);
        }
    }
}
