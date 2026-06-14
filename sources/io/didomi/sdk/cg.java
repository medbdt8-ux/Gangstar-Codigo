package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class cg {

    public static final class a extends cg {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final C0895a f65441d = new C0895a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f65442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final CharSequence f65443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f65444c;

        /* JADX INFO: renamed from: io.didomi.sdk.cg$a$a, reason: collision with other inner class name */
        public static final class C0895a {
            public /* synthetic */ C0895a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private C0895a() {
            }
        }

        public /* synthetic */ a(io.didomi.sdk.a aVar, CharSequence charSequence, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, charSequence, (i11 & 4) != 0 ? 4 : i10);
        }

        @Override // io.didomi.sdk.cg
        public long a() {
            return this.f65443b.hashCode() + 4;
        }

        @Override // io.didomi.sdk.cg
        public int b() {
            return this.f65444c;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f65442a;
        }

        @NotNull
        public final CharSequence d() {
            return this.f65443b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f65442a, aVar.f65442a) && Intrinsics.areEqual(this.f65443b, aVar.f65443b) && this.f65444c == aVar.f65444c;
        }

        public int hashCode() {
            return (((this.f65442a.hashCode() * 31) + this.f65443b.hashCode()) * 31) + Integer.hashCode(this.f65444c);
        }

        @NotNull
        public String toString() {
            io.didomi.sdk.a aVar = this.f65442a;
            CharSequence charSequence = this.f65443b;
            return "ArrowLink(accessibility=" + aVar + ", text=" + ((Object) charSequence) + ", typeId=" + this.f65444c + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull io.didomi.sdk.a accessibility, @NotNull CharSequence text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(text, "text");
            this.f65442a = accessibility;
            this.f65443b = text;
            this.f65444c = i10;
        }
    }

    public static final class b extends cg {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f65445c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f65446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f65447b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String label, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(label, "label");
            this.f65446a = label;
            this.f65447b = i10;
        }

        @Override // io.didomi.sdk.cg
        public int b() {
            return this.f65447b;
        }

        @NotNull
        public final String c() {
            return this.f65446a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f65446a, bVar.f65446a) && this.f65447b == bVar.f65447b;
        }

        public int hashCode() {
            return (this.f65446a.hashCode() * 31) + Integer.hashCode(this.f65447b);
        }

        @NotNull
        public String toString() {
            return "Disclaimer(label=" + this.f65446a + ", typeId=" + this.f65447b + ")";
        }

        public /* synthetic */ b(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 3 : i10);
        }
    }

    public static final class c extends cg {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f65448b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f65449a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public c(int i10) {
            super(null);
            this.f65449a = i10;
        }

        @Override // io.didomi.sdk.cg
        public int b() {
            return this.f65449a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f65449a == ((c) obj).f65449a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f65449a);
        }

        @NotNull
        public String toString() {
            return "Footer(typeId=" + this.f65449a + ")";
        }

        public /* synthetic */ c(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 8 : i10);
        }
    }

    public static final class d extends cg {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f65450b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f65451a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public d(int i10) {
            super(null);
            this.f65451a = i10;
        }

        @Override // io.didomi.sdk.cg
        public int b() {
            return this.f65451a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f65451a == ((d) obj).f65451a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f65451a);
        }

        @NotNull
        public String toString() {
            return "Header(typeId=" + this.f65451a + ")";
        }

        public /* synthetic */ d(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 1 : i10);
        }
    }

    public static final class e extends cg {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f65452c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f65453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f65454b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f65453a = text;
            this.f65454b = i10;
        }

        @Override // io.didomi.sdk.cg
        public long a() {
            return this.f65453a.hashCode() + 5;
        }

        @Override // io.didomi.sdk.cg
        public int b() {
            return this.f65454b;
        }

        @NotNull
        public final String c() {
            return this.f65453a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f65453a, eVar.f65453a) && this.f65454b == eVar.f65454b;
        }

        public int hashCode() {
            return (this.f65453a.hashCode() * 31) + Integer.hashCode(this.f65454b);
        }

        @NotNull
        public String toString() {
            return "SectionTitle(text=" + this.f65453a + ", typeId=" + this.f65454b + ")";
        }

        public /* synthetic */ e(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 5 : i10);
        }
    }

    public static final class f extends cg {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public static final a f65455i = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f65456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f65457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f65458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final String f65459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        private final String f65460e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f65461f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        private String f65462g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f65463h;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ f(io.didomi.sdk.a aVar, boolean z10, String str, String str2, String str3, boolean z11, String str4, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, z10, str, str2, str3, z11, (i11 & 64) != 0 ? null : str4, (i11 & 128) != 0 ? 6 : i10);
        }

        public final void a(@Nullable String str) {
            this.f65462g = str;
        }

        @Override // io.didomi.sdk.cg
        public int b() {
            return this.f65463h;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f65456a;
        }

        public final boolean d() {
            return this.f65461f;
        }

        @Nullable
        public final String e() {
            return this.f65462g;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(this.f65456a, fVar.f65456a) && this.f65457b == fVar.f65457b && Intrinsics.areEqual(this.f65458c, fVar.f65458c) && Intrinsics.areEqual(this.f65459d, fVar.f65459d) && Intrinsics.areEqual(this.f65460e, fVar.f65460e) && this.f65461f == fVar.f65461f && Intrinsics.areEqual(this.f65462g, fVar.f65462g) && this.f65463h == fVar.f65463h;
        }

        @NotNull
        public final String f() {
            return this.f65460e;
        }

        @NotNull
        public final String g() {
            return this.f65459d;
        }

        @NotNull
        public final String h() {
            return this.f65458c;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.f65456a.hashCode() * 31) + Boolean.hashCode(this.f65457b)) * 31) + this.f65458c.hashCode()) * 31) + this.f65459d.hashCode()) * 31) + this.f65460e.hashCode()) * 31) + Boolean.hashCode(this.f65461f)) * 31;
            String str = this.f65462g;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f65463h);
        }

        public final boolean i() {
            return this.f65457b;
        }

        @NotNull
        public String toString() {
            return "StatusSwitch(accessibility=" + this.f65456a + ", isChecked=" + this.f65457b + ", title=" + this.f65458c + ", subtitle=" + this.f65459d + ", status=" + this.f65460e + ", forConsent=" + this.f65461f + ", stateToAnnounce=" + this.f65462g + ", typeId=" + this.f65463h + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull io.didomi.sdk.a accessibility, boolean z10, @NotNull String title, @NotNull String subtitle, @NotNull String status, boolean z11, @Nullable String str, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(status, "status");
            this.f65456a = accessibility;
            this.f65457b = z10;
            this.f65458c = title;
            this.f65459d = subtitle;
            this.f65460e = status;
            this.f65461f = z11;
            this.f65462g = str;
            this.f65463h = i10;
        }

        @Override // io.didomi.sdk.cg
        public long a() {
            return this.f65458c.hashCode() + 6 + (this.f65461f ? 31 : 0);
        }
    }

    public static final class g extends cg {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f65464c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f65465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f65466b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull String title, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.f65465a = title;
            this.f65466b = i10;
        }

        @Override // io.didomi.sdk.cg
        public int b() {
            return this.f65466b;
        }

        @NotNull
        public final String c() {
            return this.f65465a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.areEqual(this.f65465a, gVar.f65465a) && this.f65466b == gVar.f65466b;
        }

        public int hashCode() {
            return (this.f65465a.hashCode() * 31) + Integer.hashCode(this.f65466b);
        }

        @NotNull
        public String toString() {
            return "Title(title=" + this.f65465a + ", typeId=" + this.f65466b + ")";
        }

        public /* synthetic */ g(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 2 : i10);
        }
    }

    public /* synthetic */ cg(kotlin.jvm.internal.l lVar) {
        this();
    }

    public long a() {
        return b();
    }

    public abstract int b();

    private cg() {
    }
}
