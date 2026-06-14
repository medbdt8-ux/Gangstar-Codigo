package io.didomi.sdk;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ij {

    public static final class a extends ij {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final b f66109e = new b(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f66110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final CharSequence f66111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final EnumC0901a f66112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f66113d;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: io.didomi.sdk.ij$a$a, reason: collision with other inner class name */
        public static final class EnumC0901a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final EnumC0901a f66114a = new EnumC0901a("Iab", 0);

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final EnumC0901a f66115b = new EnumC0901a("PrivacyPolicy", 1);

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final EnumC0901a f66116c = new EnumC0901a("LegIntClaim", 2);

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final EnumC0901a f66117d = new EnumC0901a("EssentialPurpose", 3);

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final EnumC0901a f66118e = new EnumC0901a("AdditionalDataProcessing", 4);

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ EnumC0901a[] f66119f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private static final /* synthetic */ kc.a f66120g;

            static {
                EnumC0901a[] enumC0901aArrA = a();
                f66119f = enumC0901aArrA;
                f66120g = EnumEntriesKt.enumEntries(enumC0901aArrA);
            }

            private EnumC0901a(String str, int i10) {
            }

            private static final /* synthetic */ EnumC0901a[] a() {
                return new EnumC0901a[]{f66114a, f66115b, f66116c, f66117d, f66118e};
            }

            public static EnumC0901a valueOf(String str) {
                return (EnumC0901a) Enum.valueOf(EnumC0901a.class, str);
            }

            public static EnumC0901a[] values() {
                return (EnumC0901a[]) f66119f.clone();
            }
        }

        public static final class b {
            public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
                this();
            }

            private b() {
            }
        }

        public /* synthetic */ a(io.didomi.sdk.a aVar, CharSequence charSequence, EnumC0901a enumC0901a, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, charSequence, enumC0901a, (i11 & 8) != 0 ? 4 : i10);
        }

        @Override // io.didomi.sdk.ij
        public long a() {
            return (this.f66112c.ordinal() * 10) + 4 + this.f66111b.hashCode();
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66113d;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f66110a;
        }

        @NotNull
        public final EnumC0901a d() {
            return this.f66112c;
        }

        @NotNull
        public final CharSequence e() {
            return this.f66111b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f66110a, aVar.f66110a) && Intrinsics.areEqual(this.f66111b, aVar.f66111b) && this.f66112c == aVar.f66112c && this.f66113d == aVar.f66113d;
        }

        public int hashCode() {
            return (((((this.f66110a.hashCode() * 31) + this.f66111b.hashCode()) * 31) + this.f66112c.hashCode()) * 31) + Integer.hashCode(this.f66113d);
        }

        @NotNull
        public String toString() {
            io.didomi.sdk.a aVar = this.f66110a;
            CharSequence charSequence = this.f66111b;
            return "ArrowLink(accessibility=" + aVar + ", text=" + ((Object) charSequence) + ", actionType=" + this.f66112c + ", typeId=" + this.f66113d + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull io.didomi.sdk.a accessibility, @NotNull CharSequence text, @NotNull EnumC0901a actionType, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            this.f66110a = accessibility;
            this.f66111b = text;
            this.f66112c = actionType;
            this.f66113d = i10;
        }
    }

    public static final class b extends ij {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final a f66121f = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f66122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f66123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f66124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final String f66125d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f66126e;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ b(io.didomi.sdk.a aVar, boolean z10, String str, String str2, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, z10, str, str2, (i11 & 16) != 0 ? 6 : i10);
        }

        @Override // io.didomi.sdk.ij
        public long a() {
            return this.f66124c.hashCode() + 6;
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66126e;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f66122a;
        }

        @NotNull
        public final String d() {
            return this.f66125d;
        }

        @NotNull
        public final String e() {
            return this.f66124c;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f66122a, bVar.f66122a) && this.f66123b == bVar.f66123b && Intrinsics.areEqual(this.f66124c, bVar.f66124c) && Intrinsics.areEqual(this.f66125d, bVar.f66125d) && this.f66126e == bVar.f66126e;
        }

        public int hashCode() {
            return (((((((this.f66122a.hashCode() * 31) + Boolean.hashCode(this.f66123b)) * 31) + this.f66124c.hashCode()) * 31) + this.f66125d.hashCode()) * 31) + Integer.hashCode(this.f66126e);
        }

        @NotNull
        public String toString() {
            return "Consent(accessibility=" + this.f66122a + ", isChecked=" + this.f66123b + ", text=" + this.f66124c + ", status=" + this.f66125d + ", typeId=" + this.f66126e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull io.didomi.sdk.a accessibility, boolean z10, @NotNull String text, @NotNull String status, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(status, "status");
            this.f66122a = accessibility;
            this.f66123b = z10;
            this.f66124c = text;
            this.f66125d = status;
            this.f66126e = i10;
        }
    }

    public static final class c extends ij {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f66127c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f66129b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f66128a = text;
            this.f66129b = i10;
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66129b;
        }

        @NotNull
        public final String c() {
            return this.f66128a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f66128a, cVar.f66128a) && this.f66129b == cVar.f66129b;
        }

        public int hashCode() {
            return (this.f66128a.hashCode() * 31) + Integer.hashCode(this.f66129b);
        }

        @NotNull
        public String toString() {
            return "Cookie(text=" + this.f66128a + ", typeId=" + this.f66129b + ")";
        }

        public /* synthetic */ c(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 8 : i10);
        }
    }

    public static final class d extends ij {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final a f66130e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f66131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f66132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f66133c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f66134d;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ d(io.didomi.sdk.a aVar, String str, String str2, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, str, str2, (i11 & 8) != 0 ? 11 : i10);
        }

        @Override // io.didomi.sdk.ij
        public long a() {
            return this.f66132b.hashCode() + 11 + (this.f66133c.hashCode() * 10);
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66134d;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f66131a;
        }

        @NotNull
        public final String d() {
            return this.f66133c;
        }

        @NotNull
        public final String e() {
            return this.f66132b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f66131a, dVar.f66131a) && Intrinsics.areEqual(this.f66132b, dVar.f66132b) && Intrinsics.areEqual(this.f66133c, dVar.f66133c) && this.f66134d == dVar.f66134d;
        }

        public int hashCode() {
            return (((((this.f66131a.hashCode() * 31) + this.f66132b.hashCode()) * 31) + this.f66133c.hashCode()) * 31) + Integer.hashCode(this.f66134d);
        }

        @NotNull
        public String toString() {
            return "DataCategory(accessibility=" + this.f66131a + ", text=" + this.f66132b + ", elementId=" + this.f66133c + ", typeId=" + this.f66134d + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull io.didomi.sdk.a accessibility, @NotNull String text, @NotNull String elementId, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(elementId, "elementId");
            this.f66131a = accessibility;
            this.f66132b = text;
            this.f66133c = elementId;
            this.f66134d = i10;
        }
    }

    public static final class e extends ij {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final a f66135e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f66136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f66137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f66138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f66139d;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ e(io.didomi.sdk.a aVar, String str, int i10, int i11, int i12, kotlin.jvm.internal.l lVar) {
            this(aVar, str, i10, (i12 & 8) != 0 ? 10 : i11);
        }

        @Override // io.didomi.sdk.ij
        public long a() {
            return this.f66137b.hashCode() + 10;
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66139d;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f66136a;
        }

        public final int d() {
            return this.f66138c;
        }

        @NotNull
        public final String e() {
            return this.f66137b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f66136a, eVar.f66136a) && Intrinsics.areEqual(this.f66137b, eVar.f66137b) && this.f66138c == eVar.f66138c && this.f66139d == eVar.f66139d;
        }

        public int hashCode() {
            return (((((this.f66136a.hashCode() * 31) + this.f66137b.hashCode()) * 31) + Integer.hashCode(this.f66138c)) * 31) + Integer.hashCode(this.f66139d);
        }

        @NotNull
        public String toString() {
            return "DeviceStorageDisclosure(accessibility=" + this.f66136a + ", text=" + this.f66137b + ", index=" + this.f66138c + ", typeId=" + this.f66139d + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull io.didomi.sdk.a accessibility, @NotNull String text, int i10, int i11) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(text, "text");
            this.f66136a = accessibility;
            this.f66137b = text;
            this.f66138c = i10;
            this.f66139d = i11;
        }
    }

    public static final class f extends ij {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final a f66140d = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f66141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f66142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f66143c;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z10, @NotNull String text, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f66141a = z10;
            this.f66142b = text;
            this.f66143c = i10;
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66143c;
        }

        public final boolean c() {
            return this.f66141a;
        }

        @NotNull
        public final String d() {
            return this.f66142b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f66141a == fVar.f66141a && Intrinsics.areEqual(this.f66142b, fVar.f66142b) && this.f66143c == fVar.f66143c;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.f66141a) * 31) + this.f66142b.hashCode()) * 31) + Integer.hashCode(this.f66143c);
        }

        @NotNull
        public String toString() {
            return "DeviceStorageDisclosureTitle(hasDivider=" + this.f66141a + ", text=" + this.f66142b + ", typeId=" + this.f66143c + ")";
        }

        public /* synthetic */ f(boolean z10, String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(z10, str, (i11 & 4) != 0 ? 9 : i10);
        }
    }

    public static final class g extends ij {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f66144c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f66146b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull String label, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(label, "label");
            this.f66145a = label;
            this.f66146b = i10;
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66146b;
        }

        @NotNull
        public final String c() {
            return this.f66145a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.areEqual(this.f66145a, gVar.f66145a) && this.f66146b == gVar.f66146b;
        }

        public int hashCode() {
            return (this.f66145a.hashCode() * 31) + Integer.hashCode(this.f66146b);
        }

        @NotNull
        public String toString() {
            return "Disclaimer(label=" + this.f66145a + ", typeId=" + this.f66146b + ")";
        }

        public /* synthetic */ g(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 3 : i10);
        }
    }

    public static final class h extends ij {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f66147b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f66148a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public h(int i10) {
            super(null);
            this.f66148a = i10;
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66148a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && this.f66148a == ((h) obj).f66148a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f66148a);
        }

        @NotNull
        public String toString() {
            return "Footer(typeId=" + this.f66148a + ")";
        }

        public /* synthetic */ h(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 12 : i10);
        }
    }

    public static final class i extends ij {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f66149b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f66150a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public i(int i10) {
            super(null);
            this.f66150a = i10;
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66150a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && this.f66150a == ((i) obj).f66150a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f66150a);
        }

        @NotNull
        public String toString() {
            return "Header(typeId=" + this.f66150a + ")";
        }

        public /* synthetic */ i(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 1 : i10);
        }
    }

    public static final class j extends ij {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final a f66151f = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f66152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f66153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f66154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final String f66155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f66156e;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ j(io.didomi.sdk.a aVar, boolean z10, String str, String str2, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(aVar, z10, str, str2, (i11 & 16) != 0 ? 7 : i10);
        }

        @Override // io.didomi.sdk.ij
        public long a() {
            return this.f66154c.hashCode() + 7;
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66156e;
        }

        @NotNull
        public final io.didomi.sdk.a c() {
            return this.f66152a;
        }

        @NotNull
        public final String d() {
            return this.f66155d;
        }

        @NotNull
        public final String e() {
            return this.f66154c;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Intrinsics.areEqual(this.f66152a, jVar.f66152a) && this.f66153b == jVar.f66153b && Intrinsics.areEqual(this.f66154c, jVar.f66154c) && Intrinsics.areEqual(this.f66155d, jVar.f66155d) && this.f66156e == jVar.f66156e;
        }

        public int hashCode() {
            return (((((((this.f66152a.hashCode() * 31) + Boolean.hashCode(this.f66153b)) * 31) + this.f66154c.hashCode()) * 31) + this.f66155d.hashCode()) * 31) + Integer.hashCode(this.f66156e);
        }

        @NotNull
        public String toString() {
            return "LegitimateInterest(accessibility=" + this.f66152a + ", isChecked=" + this.f66153b + ", text=" + this.f66154c + ", status=" + this.f66155d + ", typeId=" + this.f66156e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(@NotNull io.didomi.sdk.a accessibility, boolean z10, @NotNull String text, @NotNull String status, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(status, "status");
            this.f66152a = accessibility;
            this.f66153b = z10;
            this.f66154c = text;
            this.f66155d = status;
            this.f66156e = i10;
        }
    }

    public static final class k extends ij {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f66157c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f66159b;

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
            this.f66158a = text;
            this.f66159b = i10;
        }

        @Override // io.didomi.sdk.ij
        public long a() {
            return this.f66158a.hashCode() + 5;
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66159b;
        }

        @NotNull
        public final String c() {
            return this.f66158a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Intrinsics.areEqual(this.f66158a, kVar.f66158a) && this.f66159b == kVar.f66159b;
        }

        public int hashCode() {
            return (this.f66158a.hashCode() * 31) + Integer.hashCode(this.f66159b);
        }

        @NotNull
        public String toString() {
            return "SectionTitle(text=" + this.f66158a + ", typeId=" + this.f66159b + ")";
        }

        public /* synthetic */ k(String str, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, (i11 & 2) != 0 ? 5 : i10);
        }
    }

    public static final class l extends ij {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final a f66160d = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f66162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f66163c;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(@NotNull String title, boolean z10, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.f66161a = title;
            this.f66162b = z10;
            this.f66163c = i10;
        }

        @Override // io.didomi.sdk.ij
        public int b() {
            return this.f66163c;
        }

        @NotNull
        public final String c() {
            return this.f66161a;
        }

        public final boolean d() {
            return this.f66162b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return Intrinsics.areEqual(this.f66161a, lVar.f66161a) && this.f66162b == lVar.f66162b && this.f66163c == lVar.f66163c;
        }

        public int hashCode() {
            return (((this.f66161a.hashCode() * 31) + Boolean.hashCode(this.f66162b)) * 31) + Integer.hashCode(this.f66163c);
        }

        @NotNull
        public String toString() {
            return "Title(title=" + this.f66161a + ", isIAB=" + this.f66162b + ", typeId=" + this.f66163c + ")";
        }

        public /* synthetic */ l(String str, boolean z10, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, z10, (i11 & 4) != 0 ? 2 : i10);
        }
    }

    public /* synthetic */ ij(kotlin.jvm.internal.l lVar) {
        this();
    }

    public long a() {
        return b();
    }

    public abstract int b();

    private ij() {
    }
}
