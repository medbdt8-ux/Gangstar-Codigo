package io.odeeo.internal.v1;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a extends Throwable {

    /* JADX INFO: renamed from: io.odeeo.internal.v1.a$a, reason: collision with other inner class name */
    public static final class C1025a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Throwable f75543a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1025a(@NotNull Throwable errorCause) {
            super(errorCause, null);
            Intrinsics.checkNotNullParameter(errorCause, "errorCause");
            this.f75543a = errorCause;
        }

        public static /* synthetic */ C1025a copy$default(C1025a c1025a, Throwable th, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th = c1025a.f75543a;
            }
            return c1025a.copy(th);
        }

        @NotNull
        public final Throwable component1() {
            return this.f75543a;
        }

        @NotNull
        public final C1025a copy(@NotNull Throwable errorCause) {
            Intrinsics.checkNotNullParameter(errorCause, "errorCause");
            return new C1025a(errorCause);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1025a) && Intrinsics.areEqual(this.f75543a, ((C1025a) obj).f75543a);
        }

        @NotNull
        public final Throwable getErrorCause() {
            return this.f75543a;
        }

        public int hashCode() {
            return this.f75543a.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "NetworkError(errorCause=" + this.f75543a + ')';
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final ResponseBody f75545b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(int i10, @Nullable ResponseBody responseBody) {
            super(null, 1, 0 == true ? 1 : 0);
            this.f75544a = i10;
            this.f75545b = responseBody;
        }

        public static /* synthetic */ b copy$default(b bVar, int i10, ResponseBody responseBody, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = bVar.f75544a;
            }
            if ((i11 & 2) != 0) {
                responseBody = bVar.f75545b;
            }
            return bVar.copy(i10, responseBody);
        }

        public final int component1() {
            return this.f75544a;
        }

        @Nullable
        public final ResponseBody component2() {
            return this.f75545b;
        }

        @NotNull
        public final b copy(int i10, @Nullable ResponseBody responseBody) {
            return new b(i10, responseBody);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f75544a == bVar.f75544a && Intrinsics.areEqual(this.f75545b, bVar.f75545b);
        }

        public final int getCode() {
            return this.f75544a;
        }

        @Nullable
        public final ResponseBody getErrorBody() {
            return this.f75545b;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.f75544a) * 31;
            ResponseBody responseBody = this.f75545b;
            return iHashCode + (responseBody == null ? 0 : responseBody.hashCode());
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "ServerError(code=" + this.f75544a + ", errorBody=" + this.f75545b + ')';
        }
    }

    public static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Throwable f75546a;

        /* JADX WARN: Multi-variable type inference failed */
        public c() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ c copy$default(c cVar, Throwable th, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th = cVar.f75546a;
            }
            return cVar.copy(th);
        }

        @Nullable
        public final Throwable component1() {
            return this.f75546a;
        }

        @NotNull
        public final c copy(@Nullable Throwable th) {
            return new c(th);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f75546a, ((c) obj).f75546a);
        }

        @Nullable
        public final Throwable getErrorCause() {
            return this.f75546a;
        }

        public int hashCode() {
            Throwable th = this.f75546a;
            if (th == null) {
                return 0;
            }
            return th.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "UnknownError(errorCause=" + this.f75546a + ')';
        }

        public c(@Nullable Throwable th) {
            super(th, null);
            this.f75546a = th;
        }

        public /* synthetic */ c(Throwable th, int i10, l lVar) {
            this((i10 & 1) != 0 ? null : th);
        }
    }

    public /* synthetic */ a(Throwable th, l lVar) {
        this(th);
    }

    public a(Throwable th) {
        super(th);
    }

    public /* synthetic */ a(Throwable th, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : th, null);
    }
}
