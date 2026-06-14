package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class of {

    public static final class a extends of {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final C0922a f67083c = new C0922a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f67084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f67085b;

        /* JADX INFO: renamed from: io.didomi.sdk.of$a$a, reason: collision with other inner class name */
        public static final class C0922a {
            public /* synthetic */ C0922a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private C0922a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f67084a = text;
            this.f67085b = i10;
        }

        @Override // io.didomi.sdk.of
        public long a() {
            return this.f67084a.hashCode() + 3;
        }

        @Override // io.didomi.sdk.of
        public int b() {
            return this.f67085b;
        }

        @NotNull
        public final String c() {
            return this.f67084a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f67084a, aVar.f67084a) && this.f67085b == aVar.f67085b;
        }

        public int hashCode() {
            return (this.f67084a.hashCode() * 31) + Integer.hashCode(this.f67085b);
        }

        @NotNull
        public String toString() {
            return "AdditionalDescription(text=" + this.f67084a + ", typeId=" + this.f67085b + ")";
        }

        public /* synthetic */ a(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 3 : i10);
        }
    }

    public static final class b extends of {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f67086b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f67087a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public b(int i10) {
            super(null);
            this.f67087a = i10;
        }

        @Override // io.didomi.sdk.of
        public int b() {
            return this.f67087a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f67087a == ((b) obj).f67087a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f67087a);
        }

        @NotNull
        public String toString() {
            return "Footer(typeId=" + this.f67087a + ")";
        }

        public /* synthetic */ b(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 100 : i10);
        }
    }

    public static final class c extends of {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f67088b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f67089a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public c(int i10) {
            super(null);
            this.f67089a = i10;
        }

        @Override // io.didomi.sdk.of
        public int b() {
            return this.f67089a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f67089a == ((c) obj).f67089a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f67089a);
        }

        @NotNull
        public String toString() {
            return "Header(typeId=" + this.f67089a + ")";
        }

        public /* synthetic */ c(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 0 : i10);
        }
    }

    public static final class d extends of {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f67090c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f67091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f67092b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String label, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(label, "label");
            this.f67091a = label;
            this.f67092b = i10;
        }

        @Override // io.didomi.sdk.of
        public long a() {
            return this.f67091a.hashCode() + 3;
        }

        @Override // io.didomi.sdk.of
        public int b() {
            return this.f67092b;
        }

        @NotNull
        public final String c() {
            return this.f67091a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f67091a, dVar.f67091a) && this.f67092b == dVar.f67092b;
        }

        public int hashCode() {
            return (this.f67091a.hashCode() * 31) + Integer.hashCode(this.f67092b);
        }

        @NotNull
        public String toString() {
            return "Subtitle(label=" + this.f67091a + ", typeId=" + this.f67092b + ")";
        }

        public /* synthetic */ d(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 2 : i10);
        }
    }

    public static final class e extends of {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f67093c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f67094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f67095b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String title, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.f67094a = title;
            this.f67095b = i10;
        }

        @Override // io.didomi.sdk.of
        public int b() {
            return this.f67095b;
        }

        @NotNull
        public final String c() {
            return this.f67094a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f67094a, eVar.f67094a) && this.f67095b == eVar.f67095b;
        }

        public int hashCode() {
            return (this.f67094a.hashCode() * 31) + Integer.hashCode(this.f67095b);
        }

        @NotNull
        public String toString() {
            return "Title(title=" + this.f67094a + ", typeId=" + this.f67095b + ")";
        }

        public /* synthetic */ e(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 1 : i10);
        }
    }

    public static final class f extends of {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final a f67096f = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f67097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f67098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private String f67099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private em f67100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f67101e;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ f(io.didomi.sdk.a aVar, String str, String str2, em emVar, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, str, str2, emVar, (i11 & 16) != 0 ? 4 : i10);
        }

        @Override // io.didomi.sdk.of
        public long a() {
            return this.f67100d.ordinal() + 6 + this.f67099c.hashCode();
        }

        @Override // io.didomi.sdk.of
        public int b() {
            return this.f67101e;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f67097a;
        }

        @NotNull
        public final String d() {
            return this.f67099c;
        }

        @NotNull
        public final String e() {
            return this.f67098b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(this.f67097a, fVar.f67097a) && Intrinsics.areEqual(this.f67098b, fVar.f67098b) && Intrinsics.areEqual(this.f67099c, fVar.f67099c) && this.f67100d == fVar.f67100d && this.f67101e == fVar.f67101e;
        }

        @NotNull
        public final em f() {
            return this.f67100d;
        }

        public int hashCode() {
            return (((((((this.f67097a.hashCode() * 31) + this.f67098b.hashCode()) * 31) + this.f67099c.hashCode()) * 31) + this.f67100d.hashCode()) * 31) + Integer.hashCode(this.f67101e);
        }

        @NotNull
        public String toString() {
            return "VendorsCount(accessibility=" + this.f67097a + ", title=" + this.f67098b + ", text=" + this.f67099c + ", type=" + this.f67100d + ", typeId=" + this.f67101e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull io.didomi.sdk.a accessibility, @NotNull String title, @NotNull String text, @NotNull em type, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(type, "type");
            this.f67097a = accessibility;
            this.f67098b = title;
            this.f67099c = text;
            this.f67100d = type;
            this.f67101e = i10;
        }
    }

    public /* synthetic */ of(kotlin.jvm.internal.l lVar) {
        this();
    }

    public long a() {
        return b();
    }

    public abstract int b();

    private of() {
    }
}
