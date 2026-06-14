package io.odeeo.internal.u1;

import com.facebook.internal.AnalyticsEvents;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f75382b;

    public static final class a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75383c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f75384d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, @NotNull String errorMessage) {
            super(i10, errorMessage, null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.f75383c = i10;
            this.f75384d = errorMessage;
        }

        public static /* synthetic */ a copy$default(a aVar, int i10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = aVar.f75383c;
            }
            if ((i11 & 2) != 0) {
                str = aVar.f75384d;
            }
            return aVar.copy(i10, str);
        }

        public final int component1() {
            return this.f75383c;
        }

        @NotNull
        public final String component2() {
            return this.f75384d;
        }

        @NotNull
        public final a copy(int i10, @NotNull String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new a(i10, errorMessage);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f75383c == aVar.f75383c && Intrinsics.areEqual(this.f75384d, aVar.f75384d);
        }

        public final int getErrorCode() {
            return this.f75383c;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.f75384d;
        }

        public int hashCode() {
            return (Integer.hashCode(this.f75383c) * 31) + this.f75384d.hashCode();
        }

        @NotNull
        public String toString() {
            return "Custom(errorCode=" + this.f75383c + ", errorMessage=" + this.f75384d + ')';
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75385c;

        public b() {
            this(0, 1, null);
        }

        public static /* synthetic */ b copy$default(b bVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = bVar.f75385c;
            }
            return bVar.copy(i10);
        }

        public final int component1() {
            return this.f75385c;
        }

        @NotNull
        public final b copy(int i10) {
            return new b(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f75385c == ((b) obj).f75385c;
        }

        public final int getErrorCode() {
            return this.f75385c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f75385c);
        }

        @NotNull
        public String toString() {
            return "LoadAfterRelease(errorCode=" + this.f75385c + ')';
        }

        public b(int i10) {
            super(i10, "Load called after released", null);
            this.f75385c = i10;
        }

        public /* synthetic */ b(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? AdUnit.ERROR_LOAD_AFTER_RELEASE : i10);
        }
    }

    public static final class c extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75386c;

        public c() {
            this(0, 1, null);
        }

        public static /* synthetic */ c copy$default(c cVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = cVar.f75386c;
            }
            return cVar.copy(i10);
        }

        public final int component1() {
            return this.f75386c;
        }

        @NotNull
        public final c copy(int i10) {
            return new c(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f75386c == ((c) obj).f75386c;
        }

        public final int getErrorCode() {
            return this.f75386c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f75386c);
        }

        @NotNull
        public String toString() {
            return "NetworkNotAvailable(errorCode=" + this.f75386c + ')';
        }

        public c(int i10) {
            super(i10, "Network not available", null);
            this.f75386c = i10;
        }

        public /* synthetic */ c(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? 8054 : i10);
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.u1.d$d, reason: collision with other inner class name */
    public static final class C1018d extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75387c;

        public C1018d() {
            this(0, 1, null);
        }

        public static /* synthetic */ C1018d copy$default(C1018d c1018d, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = c1018d.f75387c;
            }
            return c1018d.copy(i10);
        }

        public final int component1() {
            return this.f75387c;
        }

        @NotNull
        public final C1018d copy(int i10) {
            return new C1018d(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1018d) && this.f75387c == ((C1018d) obj).f75387c;
        }

        public final int getErrorCode() {
            return this.f75387c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f75387c);
        }

        @NotNull
        public String toString() {
            return "NoAds(errorCode=" + this.f75387c + ')';
        }

        public C1018d(int i10) {
            super(i10, "No ads", null);
            this.f75387c = i10;
        }

        public /* synthetic */ C1018d(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? AdUnit.ERROR_STOPPED_MANUALLY : i10);
        }
    }

    public static final class e extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75388c;

        public e() {
            this(0, 1, null);
        }

        public static /* synthetic */ e copy$default(e eVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = eVar.f75388c;
            }
            return eVar.copy(i10);
        }

        public final int component1() {
            return this.f75388c;
        }

        @NotNull
        public final e copy(int i10) {
            return new e(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && this.f75388c == ((e) obj).f75388c;
        }

        public final int getErrorCode() {
            return this.f75388c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f75388c);
        }

        @NotNull
        public String toString() {
            return "NoError(errorCode=" + this.f75388c + ')';
        }

        public e(int i10) {
            super(i10, "Unknown error", null);
            this.f75388c = i10;
        }

        public /* synthetic */ e(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? 0 : i10);
        }
    }

    public static final class f extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75389c;

        public f() {
            this(0, 1, null);
        }

        public static /* synthetic */ f copy$default(f fVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = fVar.f75389c;
            }
            return fVar.copy(i10);
        }

        public final int component1() {
            return this.f75389c;
        }

        @NotNull
        public final f copy(int i10) {
            return new f(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && this.f75389c == ((f) obj).f75389c;
        }

        public final int getErrorCode() {
            return this.f75389c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f75389c);
        }

        @NotNull
        public String toString() {
            return "NoInventory(errorCode=" + this.f75389c + ')';
        }

        public f(int i10) {
            super(i10, "No ad inventory", null);
            this.f75389c = i10;
        }

        public /* synthetic */ f(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? 8004 : i10);
        }
    }

    public static final class g extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75390c;

        public g() {
            this(0, 1, null);
        }

        public static /* synthetic */ g copy$default(g gVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = gVar.f75390c;
            }
            return gVar.copy(i10);
        }

        public final int component1() {
            return this.f75390c;
        }

        @NotNull
        public final g copy(int i10) {
            return new g(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && this.f75390c == ((g) obj).f75390c;
        }

        public final int getErrorCode() {
            return this.f75390c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f75390c);
        }

        @NotNull
        public String toString() {
            return "NoSuitableAdSize(errorCode=" + this.f75390c + ')';
        }

        public g(int i10) {
            super(i10, "No suitable ad size", null);
            this.f75390c = i10;
        }

        public /* synthetic */ g(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? AdUnit.ERROR_PAUSE_EXPIRED : i10);
        }
    }

    public static final class h extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75391c;

        public h() {
            this(0, 1, null);
        }

        public static /* synthetic */ h copy$default(h hVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = hVar.f75391c;
            }
            return hVar.copy(i10);
        }

        public final int component1() {
            return this.f75391c;
        }

        @NotNull
        public final h copy(int i10) {
            return new h(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && this.f75391c == ((h) obj).f75391c;
        }

        public final int getErrorCode() {
            return this.f75391c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f75391c);
        }

        @NotNull
        public String toString() {
            return "Timeout(errorCode=" + this.f75391c + ')';
        }

        public h(int i10) {
            super(i10, AndroidInitializeBoldSDK.MSG_TIMEOUT, null);
            this.f75391c = i10;
        }

        public /* synthetic */ h(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? 8013 : i10);
        }
    }

    public static final class i extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75392c;

        public i() {
            this(0, 1, null);
        }

        public static /* synthetic */ i copy$default(i iVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = iVar.f75392c;
            }
            return iVar.copy(i10);
        }

        public final int component1() {
            return this.f75392c;
        }

        @NotNull
        public final i copy(int i10) {
            return new i(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && this.f75392c == ((i) obj).f75392c;
        }

        public final int getErrorCode() {
            return this.f75392c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f75392c);
        }

        @NotNull
        public String toString() {
            return "Unknown(errorCode=" + this.f75392c + ')';
        }

        public i(int i10) {
            super(i10, AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, null);
            this.f75392c = i10;
        }

        public /* synthetic */ i(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? 8003 : i10);
        }
    }

    public static final class j extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75393c;

        public j() {
            this(0, 1, null);
        }

        public static /* synthetic */ j copy$default(j jVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = jVar.f75393c;
            }
            return jVar.copy(i10);
        }

        public final int component1() {
            return this.f75393c;
        }

        @NotNull
        public final j copy(int i10) {
            return new j(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && this.f75393c == ((j) obj).f75393c;
        }

        public final int getErrorCode() {
            return this.f75393c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f75393c);
        }

        @NotNull
        public String toString() {
            return "UnknownHost(errorCode=" + this.f75393c + ')';
        }

        public j(int i10) {
            super(i10, "Unknown host", null);
            this.f75393c = i10;
        }

        public /* synthetic */ j(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? 8001 : i10);
        }
    }

    public static final class k extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75394c;

        public k() {
            this(0, 1, null);
        }

        public static /* synthetic */ k copy$default(k kVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = kVar.f75394c;
            }
            return kVar.copy(i10);
        }

        public final int component1() {
            return this.f75394c;
        }

        @NotNull
        public final k copy(int i10) {
            return new k(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && this.f75394c == ((k) obj).f75394c;
        }

        public final int getErrorCode() {
            return this.f75394c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f75394c);
        }

        @NotNull
        public String toString() {
            return "ViewSizeNotSet(errorCode=" + this.f75394c + ')';
        }

        public k(int i10) {
            super(i10, "Ad size not set", null);
            this.f75394c = i10;
        }

        public /* synthetic */ k(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? AdUnit.ERROR_STOPPED_CLOSEBTN : i10);
        }
    }

    public /* synthetic */ d(int i10, String str, l lVar) {
        this(i10, str);
    }

    public final int getCode() {
        return this.f75381a;
    }

    @NotNull
    public final String getMessage() {
        return this.f75382b;
    }

    public d(int i10, String str) {
        this.f75381a = i10;
        this.f75382b = str;
    }
}
