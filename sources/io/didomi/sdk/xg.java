package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class xg {

    public static final class a extends xg {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final C0930a f68460c = new C0930a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final CharSequence f68461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f68462b;

        /* JADX INFO: renamed from: io.didomi.sdk.xg$a$a, reason: collision with other inner class name */
        public static final class C0930a {
            public /* synthetic */ C0930a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private C0930a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull CharSequence list, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "list");
            this.f68461a = list;
            this.f68462b = i10;
        }

        @Override // io.didomi.sdk.xg
        public int b() {
            return this.f68462b;
        }

        @NotNull
        public final CharSequence c() {
            return this.f68461a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f68461a, aVar.f68461a) && this.f68462b == aVar.f68462b;
        }

        public int hashCode() {
            return (this.f68461a.hashCode() * 31) + Integer.hashCode(this.f68462b);
        }

        @NotNull
        public String toString() {
            CharSequence charSequence = this.f68461a;
            return "Content(list=" + ((Object) charSequence) + ", typeId=" + this.f68462b + ")";
        }

        public /* synthetic */ a(CharSequence charSequence, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(charSequence, (i11 & 2) != 0 ? 2 : i10);
        }
    }

    public static final class b extends xg {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f68463b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f68464a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public b(int i10) {
            super(null);
            this.f68464a = i10;
        }

        @Override // io.didomi.sdk.xg
        public int b() {
            return this.f68464a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f68464a == ((b) obj).f68464a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f68464a);
        }

        @NotNull
        public String toString() {
            return "Footer(typeId=" + this.f68464a + ")";
        }

        public /* synthetic */ b(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 100 : i10);
        }
    }

    public static final class c extends xg {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f68465b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f68466a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public c(int i10) {
            super(null);
            this.f68466a = i10;
        }

        @Override // io.didomi.sdk.xg
        public int b() {
            return this.f68466a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f68466a == ((c) obj).f68466a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f68466a);
        }

        @NotNull
        public String toString() {
            return "Header(typeId=" + this.f68466a + ")";
        }

        public /* synthetic */ c(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 0 : i10);
        }
    }

    public static final class d extends xg {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final a f68467e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f68468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f68469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f68470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f68471d;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String title, @NotNull String listDescription, @NotNull String vendorsCount, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(listDescription, "listDescription");
            Intrinsics.checkNotNullParameter(vendorsCount, "vendorsCount");
            this.f68468a = title;
            this.f68469b = listDescription;
            this.f68470c = vendorsCount;
            this.f68471d = i10;
        }

        @Override // io.didomi.sdk.xg
        public int b() {
            return this.f68471d;
        }

        @NotNull
        public final String c() {
            return this.f68469b;
        }

        @NotNull
        public final String d() {
            return this.f68468a;
        }

        @NotNull
        public final String e() {
            return this.f68470c;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f68468a, dVar.f68468a) && Intrinsics.areEqual(this.f68469b, dVar.f68469b) && Intrinsics.areEqual(this.f68470c, dVar.f68470c) && this.f68471d == dVar.f68471d;
        }

        public int hashCode() {
            return (((((this.f68468a.hashCode() * 31) + this.f68469b.hashCode()) * 31) + this.f68470c.hashCode()) * 31) + Integer.hashCode(this.f68471d);
        }

        @NotNull
        public String toString() {
            return "Title(title=" + this.f68468a + ", listDescription=" + this.f68469b + ", vendorsCount=" + this.f68470c + ", typeId=" + this.f68471d + ")";
        }

        public /* synthetic */ d(String str, String str2, String str3, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, str2, str3, (i11 & 8) != 0 ? 1 : i10);
        }
    }

    public /* synthetic */ xg(kotlin.jvm.internal.l lVar) {
        this();
    }

    public final long a() {
        return b();
    }

    public abstract int b();

    private xg() {
    }
}
