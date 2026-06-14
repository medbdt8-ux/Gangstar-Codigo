package io.didomi.sdk;

import android.text.Spanned;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.view.mobile.DidomiToggle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class vl {

    public static final class a extends vl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public static final C0929a f68244j = new C0929a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f68245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f68246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final List<String> f68247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final List<String> f68248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private final String f68249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f68250f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        private DidomiToggle.State f68251g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f68252h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f68253i;

        /* JADX INFO: renamed from: io.didomi.sdk.vl$a$a, reason: collision with other inner class name */
        public static final class C0929a {
            public /* synthetic */ C0929a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private C0929a() {
            }
        }

        public /* synthetic */ a(String str, String str2, List list, List list2, String str3, boolean z10, DidomiToggle.State state, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, str2, list, list2, str3, z10, state, (i11 & 128) != 0 ? 1 : i10);
        }

        @Override // io.didomi.sdk.vl
        public boolean b() {
            return this.f68253i;
        }

        @Override // io.didomi.sdk.vl
        public int c() {
            return this.f68252h;
        }

        @NotNull
        public final List<String> d() {
            return this.f68247c;
        }

        @Nullable
        public final String e() {
            return this.f68249e;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f68245a, aVar.f68245a) && Intrinsics.areEqual(this.f68246b, aVar.f68246b) && Intrinsics.areEqual(this.f68247c, aVar.f68247c) && Intrinsics.areEqual(this.f68248d, aVar.f68248d) && Intrinsics.areEqual(this.f68249e, aVar.f68249e) && this.f68250f == aVar.f68250f && this.f68251g == aVar.f68251g && this.f68252h == aVar.f68252h;
        }

        @Nullable
        public final String f() {
            return this.f68246b;
        }

        @NotNull
        public final List<String> g() {
            return this.f68248d;
        }

        public final boolean h() {
            return this.f68250f;
        }

        public int hashCode() {
            int iHashCode = this.f68245a.hashCode() * 31;
            String str = this.f68246b;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f68247c.hashCode()) * 31) + this.f68248d.hashCode()) * 31;
            String str2 = this.f68249e;
            return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.f68250f)) * 31) + this.f68251g.hashCode()) * 31) + Integer.hashCode(this.f68252h);
        }

        @NotNull
        public final DidomiToggle.State i() {
            return this.f68251g;
        }

        @NotNull
        public final String j() {
            return this.f68245a;
        }

        @NotNull
        public String toString() {
            return "Bulk(title=" + this.f68245a + ", accessibilityLabel=" + this.f68246b + ", accessibilityActionDescription=" + this.f68247c + ", accessibilityStateDescription=" + this.f68248d + ", accessibilityAnnounceStateLabel=" + this.f68249e + ", hasMiddleState=" + this.f68250f + ", state=" + this.f68251g + ", typeId=" + this.f68252h + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String title, @Nullable String str, @NotNull List<String> accessibilityActionDescription, @NotNull List<String> accessibilityStateDescription, @Nullable String str2, boolean z10, @NotNull DidomiToggle.State state, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(accessibilityActionDescription, "accessibilityActionDescription");
            Intrinsics.checkNotNullParameter(accessibilityStateDescription, "accessibilityStateDescription");
            Intrinsics.checkNotNullParameter(state, "state");
            this.f68245a = title;
            this.f68246b = str;
            this.f68247c = accessibilityActionDescription;
            this.f68248d = accessibilityStateDescription;
            this.f68249e = str2;
            this.f68250f = z10;
            this.f68251g = state;
            this.f68252h = i10;
            this.f68253i = true;
        }
    }

    public static final class b extends vl {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public static final a f68254g = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f68255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final Spanned f68256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final io.didomi.sdk.a f68257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final String f68258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f68259e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f68260f;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ b(String str, Spanned spanned, io.didomi.sdk.a aVar, String str2, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(str, spanned, aVar, str2, (i11 & 16) != 0 ? 0 : i10);
        }

        @Override // io.didomi.sdk.vl
        public boolean b() {
            return this.f68260f;
        }

        @Override // io.didomi.sdk.vl
        public int c() {
            return this.f68259e;
        }

        @Nullable
        public final Spanned d() {
            return this.f68256b;
        }

        @NotNull
        public final String e() {
            return this.f68255a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f68255a, bVar.f68255a) && Intrinsics.areEqual(this.f68256b, bVar.f68256b) && Intrinsics.areEqual(this.f68257c, bVar.f68257c) && Intrinsics.areEqual(this.f68258d, bVar.f68258d) && this.f68259e == bVar.f68259e;
        }

        @NotNull
        public final io.didomi.sdk.a f() {
            return this.f68257c;
        }

        @NotNull
        public final String g() {
            return this.f68258d;
        }

        public int hashCode() {
            int iHashCode = this.f68255a.hashCode() * 31;
            Spanned spanned = this.f68256b;
            return ((((((iHashCode + (spanned == null ? 0 : spanned.hashCode())) * 31) + this.f68257c.hashCode()) * 31) + this.f68258d.hashCode()) * 31) + Integer.hashCode(this.f68259e);
        }

        @NotNull
        public String toString() {
            String str = this.f68255a;
            Spanned spanned = this.f68256b;
            return "Header(title=" + str + ", description=" + ((Object) spanned) + ", userInfoButtonAccessibility=" + this.f68257c + ", userInfoButtonLabel=" + this.f68258d + ", typeId=" + this.f68259e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String title, @Nullable Spanned spanned, @NotNull io.didomi.sdk.a userInfoButtonAccessibility, @NotNull String userInfoButtonLabel, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(userInfoButtonAccessibility, "userInfoButtonAccessibility");
            Intrinsics.checkNotNullParameter(userInfoButtonLabel, "userInfoButtonLabel");
            this.f68255a = title;
            this.f68256b = spanned;
            this.f68257c = userInfoButtonAccessibility;
            this.f68258d = userInfoButtonLabel;
            this.f68259e = i10;
            this.f68260f = true;
        }
    }

    public static final class c extends d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final a f68261e = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f68262b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f68263c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f68264d;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ c(char c10, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(c10, (i11 & 2) != 0 ? 3 : i10);
        }

        @Override // io.didomi.sdk.vl
        public long a() {
            return ((long) (d() + 3)) + ((long) Character.hashCode(this.f68262b));
        }

        @Override // io.didomi.sdk.vl
        public boolean b() {
            return this.f68264d;
        }

        @Override // io.didomi.sdk.vl
        public int c() {
            return this.f68263c;
        }

        public final char e() {
            return this.f68262b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f68262b == cVar.f68262b && this.f68263c == cVar.f68263c;
        }

        public int hashCode() {
            return (Character.hashCode(this.f68262b) * 31) + Integer.hashCode(this.f68263c);
        }

        @NotNull
        public String toString() {
            return "Index(title=" + this.f68262b + ", typeId=" + this.f68263c + ")";
        }

        public c(char c10, int i10) {
            this.f68262b = c10;
            this.f68263c = i10;
        }
    }

    public static abstract class d extends vl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f68265a;

        public d() {
            super(null);
            this.f68265a = -1;
        }

        public final void a(int i10) {
            this.f68265a = i10;
        }

        public final int d() {
            return this.f68265a;
        }
    }

    public static final class e extends d {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NotNull
        public static final a f68266l = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final InternalVendor f68267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f68268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final List<String> f68269d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        private final List<String> f68270e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f68271f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f68272g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f68273h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        private b f68274i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f68275j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final boolean f68276k;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            private final CharSequence f68277a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            private final String f68278b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @Nullable
            private DidomiToggle.State f68279c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f68280d;

            public b(@NotNull CharSequence title, @NotNull String accessibilityTitle, @Nullable DidomiToggle.State state, boolean z10) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(accessibilityTitle, "accessibilityTitle");
                this.f68277a = title;
                this.f68278b = accessibilityTitle;
                this.f68279c = state;
                this.f68280d = z10;
            }

            @NotNull
            public final String a() {
                return this.f68278b;
            }

            public final boolean b() {
                return this.f68280d;
            }

            @Nullable
            public final DidomiToggle.State c() {
                return this.f68279c;
            }

            @NotNull
            public final CharSequence d() {
                return this.f68277a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f68277a, bVar.f68277a) && Intrinsics.areEqual(this.f68278b, bVar.f68278b) && this.f68279c == bVar.f68279c && this.f68280d == bVar.f68280d;
            }

            public int hashCode() {
                int iHashCode = ((this.f68277a.hashCode() * 31) + this.f68278b.hashCode()) * 31;
                DidomiToggle.State state = this.f68279c;
                return ((iHashCode + (state == null ? 0 : state.hashCode())) * 31) + Boolean.hashCode(this.f68280d);
            }

            @NotNull
            public String toString() {
                CharSequence charSequence = this.f68277a;
                return "DetailedInfo(title=" + ((Object) charSequence) + ", accessibilityTitle=" + this.f68278b + ", state=" + this.f68279c + ", hasMiddleState=" + this.f68280d + ")";
            }
        }

        public /* synthetic */ e(InternalVendor internalVendor, String str, List list, List list2, boolean z10, boolean z11, boolean z12, b bVar, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(internalVendor, str, list, list2, z10, (i11 & 32) != 0 ? false : z11, (i11 & 64) != 0 ? false : z12, (i11 & 128) != 0 ? null : bVar, (i11 & 256) != 0 ? 2 : i10);
        }

        public final void a(@Nullable b bVar) {
            this.f68274i = bVar;
        }

        @Override // io.didomi.sdk.vl
        public boolean b() {
            return this.f68276k;
        }

        @Override // io.didomi.sdk.vl
        public int c() {
            return this.f68275j;
        }

        @Nullable
        public final String e() {
            return this.f68268c;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f68267b, eVar.f68267b) && Intrinsics.areEqual(this.f68268c, eVar.f68268c) && Intrinsics.areEqual(this.f68269d, eVar.f68269d) && Intrinsics.areEqual(this.f68270e, eVar.f68270e) && this.f68271f == eVar.f68271f && this.f68272g == eVar.f68272g && this.f68273h == eVar.f68273h && Intrinsics.areEqual(this.f68274i, eVar.f68274i) && this.f68275j == eVar.f68275j;
        }

        @NotNull
        public final List<String> f() {
            return this.f68269d;
        }

        @NotNull
        public final List<String> g() {
            return this.f68270e;
        }

        public final boolean h() {
            return this.f68273h;
        }

        public int hashCode() {
            int iHashCode = this.f68267b.hashCode() * 31;
            String str = this.f68268c;
            int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f68269d.hashCode()) * 31) + this.f68270e.hashCode()) * 31) + Boolean.hashCode(this.f68271f)) * 31) + Boolean.hashCode(this.f68272g)) * 31) + Boolean.hashCode(this.f68273h)) * 31;
            b bVar = this.f68274i;
            return ((iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31) + Integer.hashCode(this.f68275j);
        }

        @Nullable
        public final b i() {
            return this.f68274i;
        }

        @NotNull
        public final InternalVendor j() {
            return this.f68267b;
        }

        @NotNull
        public String toString() {
            return "Vendor(vendor=" + this.f68267b + ", accessibilityActionDescription=" + this.f68268c + ", accessibilityStateActionDescription=" + this.f68269d + ", accessibilityStateDescription=" + this.f68270e + ", hasBulkAction=" + this.f68271f + ", shouldBeEnabledByDefault=" + this.f68272g + ", canShowDetails=" + this.f68273h + ", detailedInfo=" + this.f68274i + ", typeId=" + this.f68275j + ")";
        }

        public e(@NotNull InternalVendor vendor, @Nullable String str, @NotNull List<String> accessibilityStateActionDescription, @NotNull List<String> accessibilityStateDescription, boolean z10, boolean z11, boolean z12, @Nullable b bVar, int i10) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(accessibilityStateActionDescription, "accessibilityStateActionDescription");
            Intrinsics.checkNotNullParameter(accessibilityStateDescription, "accessibilityStateDescription");
            this.f68267b = vendor;
            this.f68268c = str;
            this.f68269d = accessibilityStateActionDescription;
            this.f68270e = accessibilityStateDescription;
            this.f68271f = z10;
            this.f68272g = z11;
            this.f68273h = z12;
            this.f68274i = bVar;
            this.f68275j = i10;
        }

        @Override // io.didomi.sdk.vl
        public long a() {
            return d() + 2;
        }
    }

    public /* synthetic */ vl(kotlin.jvm.internal.l lVar) {
        this();
    }

    public long a() {
        return c();
    }

    public abstract boolean b();

    public abstract int c();

    private vl() {
    }
}
