package io.odeeo.internal.l1;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class u {

    public static final class a extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.u1.c f73124a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull io.odeeo.internal.u1.c webView) {
            super(null);
            Intrinsics.checkNotNullParameter(webView, "webView");
            this.f73124a = webView;
        }

        public static /* synthetic */ a copy$default(a aVar, io.odeeo.internal.u1.c cVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                cVar = aVar.f73124a;
            }
            return aVar.copy(cVar);
        }

        @NotNull
        public final io.odeeo.internal.u1.c component1() {
            return this.f73124a;
        }

        @NotNull
        public final a copy(@NotNull io.odeeo.internal.u1.c webView) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            return new a(webView);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f73124a, ((a) obj).f73124a);
        }

        @NotNull
        public final io.odeeo.internal.u1.c getWebView() {
            return this.f73124a;
        }

        public int hashCode() {
            return this.f73124a.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdShown(webView=" + this.f73124a + ')';
        }
    }

    public static final class b extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f73125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final io.odeeo.internal.p1.b f73126b;

        public /* synthetic */ b(String str, io.odeeo.internal.p1.b bVar, int i10, kotlin.jvm.internal.l lVar) {
            this(str, (i10 & 2) != 0 ? null : bVar);
        }

        public static /* synthetic */ b copy$default(b bVar, String str, io.odeeo.internal.p1.b bVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f73125a;
            }
            if ((i10 & 2) != 0) {
                bVar2 = bVar.f73126b;
            }
            return bVar.copy(str, bVar2);
        }

        @Nullable
        public final String component1() {
            return this.f73125a;
        }

        @Nullable
        public final io.odeeo.internal.p1.b component2() {
            return this.f73126b;
        }

        @NotNull
        public final b copy(@Nullable String str, @Nullable io.odeeo.internal.p1.b bVar) {
            return new b(str, bVar);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f73125a, bVar.f73125a) && Intrinsics.areEqual(this.f73126b, bVar.f73126b);
        }

        @Nullable
        public final io.odeeo.internal.p1.b getTrackingData() {
            return this.f73126b;
        }

        @Nullable
        public final String getUrl() {
            return this.f73125a;
        }

        public int hashCode() {
            String str = this.f73125a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            io.odeeo.internal.p1.b bVar = this.f73126b;
            return iHashCode + (bVar != null ? bVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ViewClicked(url=" + ((Object) this.f73125a) + ", trackingData=" + this.f73126b + ')';
        }

        public b(@Nullable String str, @Nullable io.odeeo.internal.p1.b bVar) {
            super(null);
            this.f73125a = str;
            this.f73126b = bVar;
        }
    }

    public static final class c extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.u1.c f73127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73128b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull io.odeeo.internal.u1.c webView, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(webView, "webView");
            this.f73127a = webView;
            this.f73128b = i10;
        }

        public static /* synthetic */ c copy$default(c cVar, io.odeeo.internal.u1.c cVar2, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                cVar2 = cVar.f73127a;
            }
            if ((i11 & 2) != 0) {
                i10 = cVar.f73128b;
            }
            return cVar.copy(cVar2, i10);
        }

        @NotNull
        public final io.odeeo.internal.u1.c component1() {
            return this.f73127a;
        }

        public final int component2() {
            return this.f73128b;
        }

        @NotNull
        public final c copy(@NotNull io.odeeo.internal.u1.c webView, int i10) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            return new c(webView, i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f73127a, cVar.f73127a) && this.f73128b == cVar.f73128b;
        }

        public final int getErrorCode() {
            return this.f73128b;
        }

        @NotNull
        public final io.odeeo.internal.u1.c getWebView() {
            return this.f73127a;
        }

        public int hashCode() {
            return (this.f73127a.hashCode() * 31) + Integer.hashCode(this.f73128b);
        }

        @NotNull
        public String toString() {
            return "ViewError(webView=" + this.f73127a + ", errorCode=" + this.f73128b + ')';
        }
    }

    public u() {
    }

    public /* synthetic */ u(kotlin.jvm.internal.l lVar) {
        this();
    }
}
