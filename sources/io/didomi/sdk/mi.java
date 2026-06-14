package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class mi {

    public static final class a extends mi {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final C0903a f66632d = new C0903a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f66634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f66635c;

        /* JADX INFO: renamed from: io.didomi.sdk.mi$a$a, reason: collision with other inner class name */
        public static final class C0903a {
            public /* synthetic */ C0903a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private C0903a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String title, @Nullable String str, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.f66633a = title;
            this.f66634b = str;
            this.f66635c = i10;
        }

        @Override // io.didomi.sdk.mi
        public long a() {
            return super.a() + ((long) this.f66633a.hashCode());
        }

        @Override // io.didomi.sdk.mi
        public int b() {
            return this.f66635c;
        }

        @Nullable
        public final String c() {
            return this.f66634b;
        }

        @NotNull
        public final String d() {
            return this.f66633a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f66633a, aVar.f66633a) && Intrinsics.areEqual(this.f66634b, aVar.f66634b) && this.f66635c == aVar.f66635c;
        }

        public int hashCode() {
            int iHashCode = this.f66633a.hashCode() * 31;
            String str = this.f66634b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f66635c);
        }

        @NotNull
        public String toString() {
            return "Description(title=" + this.f66633a + ", description=" + this.f66634b + ", typeId=" + this.f66635c + ")";
        }

        public /* synthetic */ a(String str, String str2, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? 3 : i10);
        }
    }

    public static final class b extends mi {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f66636b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f66637a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public b(int i10) {
            super(null);
            this.f66637a = i10;
        }

        @Override // io.didomi.sdk.mi
        public int b() {
            return this.f66637a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f66637a == ((b) obj).f66637a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f66637a);
        }

        @NotNull
        public String toString() {
            return "Footer(typeId=" + this.f66637a + ")";
        }

        public /* synthetic */ b(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 4 : i10);
        }
    }

    public static final class c extends mi {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f66638b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f66639a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public c(int i10) {
            super(null);
            this.f66639a = i10;
        }

        @Override // io.didomi.sdk.mi
        public int b() {
            return this.f66639a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f66639a == ((c) obj).f66639a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f66639a);
        }

        @NotNull
        public String toString() {
            return "Header(typeId=" + this.f66639a + ")";
        }

        public /* synthetic */ c(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 1 : i10);
        }
    }

    public static final class d extends mi {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final a f66640e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f66642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f66643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f66644d;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String title, @NotNull String subtitle, boolean z10, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.f66641a = title;
            this.f66642b = subtitle;
            this.f66643c = z10;
            this.f66644d = i10;
        }

        @Override // io.didomi.sdk.mi
        public int b() {
            return this.f66644d;
        }

        @NotNull
        public final String c() {
            return this.f66642b;
        }

        @NotNull
        public final String d() {
            return this.f66641a;
        }

        public final boolean e() {
            return this.f66643c;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f66641a, dVar.f66641a) && Intrinsics.areEqual(this.f66642b, dVar.f66642b) && this.f66643c == dVar.f66643c && this.f66644d == dVar.f66644d;
        }

        public int hashCode() {
            return (((((this.f66641a.hashCode() * 31) + this.f66642b.hashCode()) * 31) + Boolean.hashCode(this.f66643c)) * 31) + Integer.hashCode(this.f66644d);
        }

        @NotNull
        public String toString() {
            return "Title(title=" + this.f66641a + ", subtitle=" + this.f66642b + ", isIAB=" + this.f66643c + ", typeId=" + this.f66644d + ")";
        }

        public /* synthetic */ d(String str, String str2, boolean z10, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, str2, z10, (i11 & 8) != 0 ? 2 : i10);
        }
    }

    public /* synthetic */ mi(kotlin.jvm.internal.l lVar) {
        this();
    }

    public long a() {
        return b();
    }

    public abstract int b();

    private mi() {
    }
}
