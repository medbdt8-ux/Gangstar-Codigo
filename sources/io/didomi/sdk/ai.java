package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ai {

    public static final class a extends ai {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0891a f65214b = new C0891a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f65215a;

        /* JADX INFO: renamed from: io.didomi.sdk.ai$a$a, reason: collision with other inner class name */
        public static final class C0891a {
            public /* synthetic */ C0891a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private C0891a() {
            }
        }

        public a(int i10) {
            super(null);
            this.f65215a = i10;
        }

        @Override // io.didomi.sdk.ai
        public int b() {
            return this.f65215a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f65215a == ((a) obj).f65215a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f65215a);
        }

        @NotNull
        public String toString() {
            return "Footer(typeId=" + this.f65215a + ")";
        }

        public /* synthetic */ a(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 100 : i10);
        }
    }

    public static final class b extends ai {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f65216b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f65217a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public b(int i10) {
            super(null);
            this.f65217a = i10;
        }

        @Override // io.didomi.sdk.ai
        public int b() {
            return this.f65217a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f65217a == ((b) obj).f65217a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f65217a);
        }

        @NotNull
        public String toString() {
            return "Header(typeId=" + this.f65217a + ")";
        }

        public /* synthetic */ b(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 0 : i10);
        }
    }

    public static final class c extends ai {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final a f65218f = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f65219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f65220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f65221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f65222d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f65223e;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ c(String str, String str2, String str3, boolean z10, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? true : z10, (i11 & 16) != 0 ? 2 : i10);
        }

        @Override // io.didomi.sdk.ai
        public long a() {
            return ((long) b()) + ((long) this.f65219a.hashCode()) + ((long) this.f65220b.hashCode());
        }

        @Override // io.didomi.sdk.ai
        public int b() {
            return this.f65223e;
        }

        @Nullable
        public final String c() {
            return this.f65221c;
        }

        @NotNull
        public final String d() {
            return this.f65220b;
        }

        @NotNull
        public final String e() {
            return this.f65219a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f65219a, cVar.f65219a) && Intrinsics.areEqual(this.f65220b, cVar.f65220b) && Intrinsics.areEqual(this.f65221c, cVar.f65221c) && this.f65222d == cVar.f65222d && this.f65223e == cVar.f65223e;
        }

        public final boolean f() {
            return this.f65222d;
        }

        public int hashCode() {
            int iHashCode = ((this.f65219a.hashCode() * 31) + this.f65220b.hashCode()) * 31;
            String str = this.f65221c;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f65222d)) * 31) + Integer.hashCode(this.f65223e);
        }

        @NotNull
        public String toString() {
            return "Item(label=" + this.f65219a + ", description=" + this.f65220b + ", accessibilityDescription=" + this.f65221c + ", showDivider=" + this.f65222d + ", typeId=" + this.f65223e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String label, @NotNull String description, @Nullable String str, boolean z10, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(description, "description");
            this.f65219a = label;
            this.f65220b = description;
            this.f65221c = str;
            this.f65222d = z10;
            this.f65223e = i10;
        }
    }

    public static final class d extends ai {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final a f65224d = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f65225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f65226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f65227c;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String title, @NotNull String subtitle, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.f65225a = title;
            this.f65226b = subtitle;
            this.f65227c = i10;
        }

        @Override // io.didomi.sdk.ai
        public int b() {
            return this.f65227c;
        }

        @NotNull
        public final String c() {
            return this.f65226b;
        }

        @NotNull
        public final String d() {
            return this.f65225a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f65225a, dVar.f65225a) && Intrinsics.areEqual(this.f65226b, dVar.f65226b) && this.f65227c == dVar.f65227c;
        }

        public int hashCode() {
            return (((this.f65225a.hashCode() * 31) + this.f65226b.hashCode()) * 31) + Integer.hashCode(this.f65227c);
        }

        @NotNull
        public String toString() {
            return "Title(title=" + this.f65225a + ", subtitle=" + this.f65226b + ", typeId=" + this.f65227c + ")";
        }

        public /* synthetic */ d(String str, String str2, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, str2, (i11 & 4) != 0 ? 1 : i10);
        }
    }

    public /* synthetic */ ai(kotlin.jvm.internal.l lVar) {
        this();
    }

    public long a() {
        return b();
    }

    public abstract int b();

    private ai() {
    }
}
