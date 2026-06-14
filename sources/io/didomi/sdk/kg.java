package io.didomi.sdk;

import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class kg {

    public static final class a extends kg {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final C0902a f66337c = new C0902a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f66339b;

        /* JADX INFO: renamed from: io.didomi.sdk.kg$a$a, reason: collision with other inner class name */
        public static final class C0902a {
            public /* synthetic */ C0902a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private C0902a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f66338a = text;
            this.f66339b = i10;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66339b;
        }

        @NotNull
        public final String c() {
            return this.f66338a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f66338a, aVar.f66338a) && this.f66339b == aVar.f66339b;
        }

        public int hashCode() {
            return (this.f66338a.hashCode() * 31) + Integer.hashCode(this.f66339b);
        }

        @NotNull
        public String toString() {
            return "AdditionalDataProcessingHeader(text=" + this.f66338a + ", typeId=" + this.f66339b + ")";
        }

        public /* synthetic */ a(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 9 : i10);
        }
    }

    public static final class b extends kg {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final a f66340f = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f66341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f66342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f66343c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final w1 f66344d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f66345e;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ b(io.didomi.sdk.a aVar, String str, int i10, w1 w1Var, int i11, int i12, kotlin.jvm.internal.l lVar) {
            this(aVar, str, i10, w1Var, (i12 & 16) != 0 ? 10 : i11);
        }

        @Override // io.didomi.sdk.kg
        public long a() {
            return this.f66344d.hashCode() + 10;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66345e;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f66341a;
        }

        @NotNull
        public final w1 d() {
            return this.f66344d;
        }

        public final int e() {
            return this.f66343c;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f66341a, bVar.f66341a) && Intrinsics.areEqual(this.f66342b, bVar.f66342b) && this.f66343c == bVar.f66343c && Intrinsics.areEqual(this.f66344d, bVar.f66344d) && this.f66345e == bVar.f66345e;
        }

        @NotNull
        public final String f() {
            return this.f66342b;
        }

        public int hashCode() {
            return (((((((this.f66341a.hashCode() * 31) + this.f66342b.hashCode()) * 31) + Integer.hashCode(this.f66343c)) * 31) + this.f66344d.hashCode()) * 31) + Integer.hashCode(this.f66345e);
        }

        @NotNull
        public String toString() {
            return "AdditionalDataProcessingItem(accessibility=" + this.f66341a + ", text=" + this.f66342b + ", index=" + this.f66343c + ", dataProcessing=" + this.f66344d + ", typeId=" + this.f66345e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull io.didomi.sdk.a accessibility, @NotNull String text, int i10, @NotNull w1 dataProcessing, int i11) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(dataProcessing, "dataProcessing");
            this.f66341a = accessibility;
            this.f66342b = text;
            this.f66343c = i10;
            this.f66344d = dataProcessing;
            this.f66345e = i11;
        }
    }

    public static final class c extends kg {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final a f66346f = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f66347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f66348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f66349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f66350d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f66351e;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ c(io.didomi.sdk.a aVar, String str, String str2, boolean z10, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, str, str2, z10, (i11 & 16) != 0 ? 6 : i10);
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66351e;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f66347a;
        }

        @NotNull
        public final String d() {
            return this.f66349c;
        }

        @NotNull
        public final String e() {
            return this.f66348b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f66347a, cVar.f66347a) && Intrinsics.areEqual(this.f66348b, cVar.f66348b) && Intrinsics.areEqual(this.f66349c, cVar.f66349c) && this.f66350d == cVar.f66350d && this.f66351e == cVar.f66351e;
        }

        public final boolean f() {
            return this.f66350d;
        }

        public int hashCode() {
            return (((((((this.f66347a.hashCode() * 31) + this.f66348b.hashCode()) * 31) + this.f66349c.hashCode()) * 31) + Boolean.hashCode(this.f66350d)) * 31) + Integer.hashCode(this.f66351e);
        }

        @NotNull
        public String toString() {
            return "Bulk(accessibility=" + this.f66347a + ", title=" + this.f66348b + ", status=" + this.f66349c + ", isChecked=" + this.f66350d + ", typeId=" + this.f66351e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull io.didomi.sdk.a accessibility, @NotNull String title, @NotNull String status, boolean z10, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(status, "status");
            this.f66347a = accessibility;
            this.f66348b = title;
            this.f66349c = status;
            this.f66350d = z10;
            this.f66351e = i10;
        }
    }

    public static final class d extends kg {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public static final a f66352h = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f66353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final PurposeCategory f66354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f66355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final String f66356d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f66357e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f66358f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f66359g;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ d(io.didomi.sdk.a aVar, PurposeCategory purposeCategory, String str, String str2, boolean z10, boolean z11, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, purposeCategory, str, str2, z10, z11, (i11 & 64) != 0 ? 7 : i10);
        }

        @Override // io.didomi.sdk.kg
        public long a() {
            return this.f66354b.hashCode() + 7;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66359g;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f66353a;
        }

        @NotNull
        public final PurposeCategory d() {
            return this.f66354b;
        }

        @NotNull
        public final String e() {
            return this.f66356d;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f66353a, dVar.f66353a) && Intrinsics.areEqual(this.f66354b, dVar.f66354b) && Intrinsics.areEqual(this.f66355c, dVar.f66355c) && Intrinsics.areEqual(this.f66356d, dVar.f66356d) && this.f66357e == dVar.f66357e && this.f66358f == dVar.f66358f && this.f66359g == dVar.f66359g;
        }

        @NotNull
        public final String f() {
            return this.f66355c;
        }

        public int hashCode() {
            return (((((((((((this.f66353a.hashCode() * 31) + this.f66354b.hashCode()) * 31) + this.f66355c.hashCode()) * 31) + this.f66356d.hashCode()) * 31) + Boolean.hashCode(this.f66357e)) * 31) + Boolean.hashCode(this.f66358f)) * 31) + Integer.hashCode(this.f66359g);
        }

        @NotNull
        public String toString() {
            return "Category(accessibility=" + this.f66353a + ", category=" + this.f66354b + ", title=" + this.f66355c + ", subtitle=" + this.f66356d + ", isEssential=" + this.f66357e + ", isChecked=" + this.f66358f + ", typeId=" + this.f66359g + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull io.didomi.sdk.a accessibility, @NotNull PurposeCategory category, @NotNull String title, @NotNull String subtitle, boolean z10, boolean z11, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.f66353a = accessibility;
            this.f66354b = category;
            this.f66355c = title;
            this.f66356d = subtitle;
            this.f66357e = z10;
            this.f66358f = z11;
            this.f66359g = i10;
        }
    }

    public static final class e extends kg {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f66360c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f66362b;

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
            this.f66361a = text;
            this.f66362b = i10;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66362b;
        }

        @NotNull
        public final String c() {
            return this.f66361a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f66361a, eVar.f66361a) && this.f66362b == eVar.f66362b;
        }

        public int hashCode() {
            return (this.f66361a.hashCode() * 31) + Integer.hashCode(this.f66362b);
        }

        @NotNull
        public String toString() {
            return "Description(text=" + this.f66361a + ", typeId=" + this.f66362b + ")";
        }

        public /* synthetic */ e(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 3 : i10);
        }
    }

    public static final class f extends kg {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f66363b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f66364a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public f(int i10) {
            super(null);
            this.f66364a = i10;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66364a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && this.f66364a == ((f) obj).f66364a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f66364a);
        }

        @NotNull
        public String toString() {
            return "Divider(typeId=" + this.f66364a + ")";
        }

        public /* synthetic */ f(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 0 : i10);
        }
    }

    public static final class g extends kg {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f66365b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f66366a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public g(int i10) {
            super(null);
            this.f66366a = i10;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66366a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && this.f66366a == ((g) obj).f66366a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f66366a);
        }

        @NotNull
        public String toString() {
            return "Footer(typeId=" + this.f66366a + ")";
        }

        public /* synthetic */ g(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 12 : i10);
        }
    }

    public static final class h extends kg {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f66367b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f66368a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public h(int i10) {
            super(null);
            this.f66368a = i10;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66368a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && this.f66368a == ((h) obj).f66368a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f66368a);
        }

        @NotNull
        public String toString() {
            return "Header(typeId=" + this.f66368a + ")";
        }

        public /* synthetic */ h(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 1 : i10);
        }
    }

    public static final class i extends kg {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public static final a f66369g = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f66370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final InternalPurpose f66371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f66372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final String f66373d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f66374e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f66375f;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ i(io.didomi.sdk.a aVar, InternalPurpose internalPurpose, String str, String str2, boolean z10, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, internalPurpose, str, str2, z10, (i11 & 32) != 0 ? 8 : i10);
        }

        @Override // io.didomi.sdk.kg
        public long a() {
            return this.f66371b.hashCode() + 8;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66375f;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f66370a;
        }

        @NotNull
        public final InternalPurpose d() {
            return this.f66371b;
        }

        @NotNull
        public final String e() {
            return this.f66373d;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Intrinsics.areEqual(this.f66370a, iVar.f66370a) && Intrinsics.areEqual(this.f66371b, iVar.f66371b) && Intrinsics.areEqual(this.f66372c, iVar.f66372c) && Intrinsics.areEqual(this.f66373d, iVar.f66373d) && this.f66374e == iVar.f66374e && this.f66375f == iVar.f66375f;
        }

        @NotNull
        public final String f() {
            return this.f66372c;
        }

        public int hashCode() {
            return (((((((((this.f66370a.hashCode() * 31) + this.f66371b.hashCode()) * 31) + this.f66372c.hashCode()) * 31) + this.f66373d.hashCode()) * 31) + Boolean.hashCode(this.f66374e)) * 31) + Integer.hashCode(this.f66375f);
        }

        @NotNull
        public String toString() {
            return "Purpose(accessibility=" + this.f66370a + ", purpose=" + this.f66371b + ", title=" + this.f66372c + ", subtitle=" + this.f66373d + ", isChecked=" + this.f66374e + ", typeId=" + this.f66375f + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(@NotNull io.didomi.sdk.a accessibility, @NotNull InternalPurpose purpose, @NotNull String title, @NotNull String subtitle, boolean z10, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(purpose, "purpose");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.f66370a = accessibility;
            this.f66371b = purpose;
            this.f66372c = title;
            this.f66373d = subtitle;
            this.f66374e = z10;
            this.f66375f = i10;
        }
    }

    public static final class j extends kg {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final a f66376d = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f66377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f66378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f66379c;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ j(io.didomi.sdk.a aVar, String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, str, (i11 & 4) != 0 ? 11 : i10);
        }

        @Override // io.didomi.sdk.kg
        public long a() {
            return 11L;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66379c;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f66377a;
        }

        @NotNull
        public final String d() {
            return this.f66378b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Intrinsics.areEqual(this.f66377a, jVar.f66377a) && Intrinsics.areEqual(this.f66378b, jVar.f66378b) && this.f66379c == jVar.f66379c;
        }

        public int hashCode() {
            return (((this.f66377a.hashCode() * 31) + this.f66378b.hashCode()) * 31) + Integer.hashCode(this.f66379c);
        }

        @NotNull
        public String toString() {
            return "SdkStorageDisclosureItem(accessibility=" + this.f66377a + ", text=" + this.f66378b + ", typeId=" + this.f66379c + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(@NotNull io.didomi.sdk.a accessibility, @NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(text, "text");
            this.f66377a = accessibility;
            this.f66378b = text;
            this.f66379c = i10;
        }
    }

    public static final class k extends kg {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f66380c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f66382b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(@NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f66381a = text;
            this.f66382b = i10;
        }

        @Override // io.didomi.sdk.kg
        public long a() {
            return this.f66381a.hashCode() + 5;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66382b;
        }

        @NotNull
        public final String c() {
            return this.f66381a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Intrinsics.areEqual(this.f66381a, kVar.f66381a) && this.f66382b == kVar.f66382b;
        }

        public int hashCode() {
            return (this.f66381a.hashCode() * 31) + Integer.hashCode(this.f66382b);
        }

        @NotNull
        public String toString() {
            return "Section(text=" + this.f66381a + ", typeId=" + this.f66382b + ")";
        }

        public /* synthetic */ k(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 5 : i10);
        }
    }

    public static final class l extends kg {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f66383c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f66385b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(@NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f66384a = text;
            this.f66385b = i10;
        }

        @Override // io.didomi.sdk.kg
        public int b() {
            return this.f66385b;
        }

        @NotNull
        public final String c() {
            return this.f66384a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return Intrinsics.areEqual(this.f66384a, lVar.f66384a) && this.f66385b == lVar.f66385b;
        }

        public int hashCode() {
            return (this.f66384a.hashCode() * 31) + Integer.hashCode(this.f66385b);
        }

        @NotNull
        public String toString() {
            return "Title(text=" + this.f66384a + ", typeId=" + this.f66385b + ")";
        }

        public /* synthetic */ l(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 2 : i10);
        }
    }

    public /* synthetic */ kg(kotlin.jvm.internal.l lVar) {
        this();
    }

    public long a() {
        return b();
    }

    public abstract int b();

    private kg() {
    }
}
