package io.didomi.sdk;

import io.didomi.sdk.models.InternalVendor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class uj {

    public static final class a extends uj {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final C0926a f68076f = new C0926a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f68077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f68078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f68079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f68080d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f68081e;

        /* JADX INFO: renamed from: io.didomi.sdk.uj$a$a, reason: collision with other inner class name */
        public static final class C0926a {
            public /* synthetic */ C0926a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private C0926a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull io.didomi.sdk.a accessibility, @NotNull String title, @NotNull String status, boolean z10, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(status, "status");
            this.f68077a = accessibility;
            this.f68078b = title;
            this.f68079c = status;
            this.f68080d = z10;
            this.f68081e = i10;
        }

        @Override // io.didomi.sdk.uj
        public int b() {
            return this.f68081e;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f68077a;
        }

        @NotNull
        public final String d() {
            return this.f68079c;
        }

        @NotNull
        public final String e() {
            return this.f68078b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f68077a, aVar.f68077a) && Intrinsics.areEqual(this.f68078b, aVar.f68078b) && Intrinsics.areEqual(this.f68079c, aVar.f68079c) && this.f68080d == aVar.f68080d && this.f68081e == aVar.f68081e;
        }

        public final boolean f() {
            return this.f68080d;
        }

        public int hashCode() {
            return (((((((this.f68077a.hashCode() * 31) + this.f68078b.hashCode()) * 31) + this.f68079c.hashCode()) * 31) + Boolean.hashCode(this.f68080d)) * 31) + Integer.hashCode(this.f68081e);
        }

        @NotNull
        public String toString() {
            return "Bulk(accessibility=" + this.f68077a + ", title=" + this.f68078b + ", status=" + this.f68079c + ", isChecked=" + this.f68080d + ", typeId=" + this.f68081e + ")";
        }

        public /* synthetic */ a(io.didomi.sdk.a aVar, String str, String str2, boolean z10, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, str, str2, z10, (i11 & 16) != 0 ? 6 : i10);
        }
    }

    public static final class b extends uj {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f68082c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f68083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f68084b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f68083a = text;
            this.f68084b = i10;
        }

        @Override // io.didomi.sdk.uj
        public int b() {
            return this.f68084b;
        }

        @NotNull
        public final String c() {
            return this.f68083a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f68083a, bVar.f68083a) && this.f68084b == bVar.f68084b;
        }

        public int hashCode() {
            return (this.f68083a.hashCode() * 31) + Integer.hashCode(this.f68084b);
        }

        @NotNull
        public String toString() {
            return "Description(text=" + this.f68083a + ", typeId=" + this.f68084b + ")";
        }

        public /* synthetic */ b(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 3 : i10);
        }
    }

    public static final class c extends uj {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f68085b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f68086a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public c(int i10) {
            super(null);
            this.f68086a = i10;
        }

        @Override // io.didomi.sdk.uj
        public int b() {
            return this.f68086a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f68086a == ((c) obj).f68086a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f68086a);
        }

        @NotNull
        public String toString() {
            return "Footer(typeId=" + this.f68086a + ")";
        }

        public /* synthetic */ c(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 8 : i10);
        }
    }

    public static final class d extends uj {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f68087b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f68088a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public d(int i10) {
            super(null);
            this.f68088a = i10;
        }

        @Override // io.didomi.sdk.uj
        public int b() {
            return this.f68088a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f68088a == ((d) obj).f68088a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f68088a);
        }

        @NotNull
        public String toString() {
            return "Header(typeId=" + this.f68088a + ")";
        }

        public /* synthetic */ d(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 1 : i10);
        }
    }

    public static final class e extends uj {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f68089c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f68090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f68091b;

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
            this.f68090a = text;
            this.f68091b = i10;
        }

        @Override // io.didomi.sdk.uj
        public long a() {
            return this.f68090a.hashCode() + 4;
        }

        @Override // io.didomi.sdk.uj
        public int b() {
            return this.f68091b;
        }

        @NotNull
        public final String c() {
            return this.f68090a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f68090a, eVar.f68090a) && this.f68091b == eVar.f68091b;
        }

        public int hashCode() {
            return (this.f68090a.hashCode() * 31) + Integer.hashCode(this.f68091b);
        }

        @NotNull
        public String toString() {
            return "Section(text=" + this.f68090a + ", typeId=" + this.f68091b + ")";
        }

        public /* synthetic */ e(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 4 : i10);
        }
    }

    public static final class f extends uj {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f68092c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f68093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f68094b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f68093a = text;
            this.f68094b = i10;
        }

        @Override // io.didomi.sdk.uj
        public int b() {
            return this.f68094b;
        }

        @NotNull
        public final String c() {
            return this.f68093a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(this.f68093a, fVar.f68093a) && this.f68094b == fVar.f68094b;
        }

        public int hashCode() {
            return (this.f68093a.hashCode() * 31) + Integer.hashCode(this.f68094b);
        }

        @NotNull
        public String toString() {
            return "Title(text=" + this.f68093a + ", typeId=" + this.f68094b + ")";
        }

        public /* synthetic */ f(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 2 : i10);
        }
    }

    public static final class g extends uj {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final a f68095d = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f68096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f68097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f68098c;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull io.didomi.sdk.a accessibility, @NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(text, "text");
            this.f68096a = accessibility;
            this.f68097b = text;
            this.f68098c = i10;
        }

        @Override // io.didomi.sdk.uj
        public int b() {
            return this.f68098c;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f68096a;
        }

        @NotNull
        public final String d() {
            return this.f68097b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.areEqual(this.f68096a, gVar.f68096a) && Intrinsics.areEqual(this.f68097b, gVar.f68097b) && this.f68098c == gVar.f68098c;
        }

        public int hashCode() {
            return (((this.f68096a.hashCode() * 31) + this.f68097b.hashCode()) * 31) + Integer.hashCode(this.f68098c);
        }

        @NotNull
        public String toString() {
            return "UserInformation(accessibility=" + this.f68096a + ", text=" + this.f68097b + ", typeId=" + this.f68098c + ")";
        }

        public /* synthetic */ g(io.didomi.sdk.a aVar, String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, str, (i11 & 4) != 0 ? 5 : i10);
        }
    }

    public static final class h extends uj {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public static final a f68099i = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f68100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final InternalVendor f68101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f68102c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final String f68103d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        private final String f68104e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f68105f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f68106g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f68107h;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ h(io.didomi.sdk.a aVar, InternalVendor internalVendor, boolean z10, String str, String str2, boolean z11, boolean z12, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, internalVendor, z10, str, str2, z11, z12, (i11 & 128) != 0 ? 7 : i10);
        }

        @Override // io.didomi.sdk.uj
        public long a() {
            return this.f68103d.hashCode() + 7;
        }

        @Override // io.didomi.sdk.uj
        public int b() {
            return this.f68107h;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f68100a;
        }

        public final boolean d() {
            return this.f68102c;
        }

        @NotNull
        public final String e() {
            return this.f68104e;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Intrinsics.areEqual(this.f68100a, hVar.f68100a) && Intrinsics.areEqual(this.f68101b, hVar.f68101b) && this.f68102c == hVar.f68102c && Intrinsics.areEqual(this.f68103d, hVar.f68103d) && Intrinsics.areEqual(this.f68104e, hVar.f68104e) && this.f68105f == hVar.f68105f && this.f68106g == hVar.f68106g && this.f68107h == hVar.f68107h;
        }

        @NotNull
        public final String f() {
            return this.f68103d;
        }

        @NotNull
        public final InternalVendor g() {
            return this.f68101b;
        }

        public final boolean h() {
            return this.f68106g;
        }

        public int hashCode() {
            return (((((((((((((this.f68100a.hashCode() * 31) + this.f68101b.hashCode()) * 31) + Boolean.hashCode(this.f68102c)) * 31) + this.f68103d.hashCode()) * 31) + this.f68104e.hashCode()) * 31) + Boolean.hashCode(this.f68105f)) * 31) + Boolean.hashCode(this.f68106g)) * 31) + Integer.hashCode(this.f68107h);
        }

        @NotNull
        public String toString() {
            return "Vendor(accessibility=" + this.f68100a + ", vendor=" + this.f68101b + ", hasState=" + this.f68102c + ", title=" + this.f68103d + ", status=" + this.f68104e + ", isChecked=" + this.f68105f + ", isIAB=" + this.f68106g + ", typeId=" + this.f68107h + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull io.didomi.sdk.a accessibility, @NotNull InternalVendor vendor, boolean z10, @NotNull String title, @NotNull String status, boolean z11, boolean z12, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(status, "status");
            this.f68100a = accessibility;
            this.f68101b = vendor;
            this.f68102c = z10;
            this.f68103d = title;
            this.f68104e = status;
            this.f68105f = z11;
            this.f68106g = z12;
            this.f68107h = i10;
        }
    }

    public /* synthetic */ uj(kotlin.jvm.internal.l lVar) {
        this();
    }

    public long a() {
        return b();
    }

    public abstract int b();

    private uj() {
    }
}
