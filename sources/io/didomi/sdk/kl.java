package io.didomi.sdk;

import com.google.android.material.internal.ViewUtils;
import io.didomi.sdk.user.sync.model.ResponseConsents;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class kl {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final a f66407l = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Set<String> f66408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Set<String> f66409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Set<String> f66410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final Set<String> f66411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final Set<String> f66412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final Set<String> f66413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final Set<String> f66414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final Set<String> f66415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f66416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private final String f66417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final String f66418k;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final kl a(@Nullable ResponseConsents responseConsents, @Nullable String str) {
            if (responseConsents == null) {
                return new kl(null, null, null, null, null, null, null, null, false, null, null, 2047, null);
            }
            Set<String> setE = pd.e(responseConsents);
            if (setE == null) {
                setE = kotlin.collections.s0.emptySet();
            }
            Set<String> set = setE;
            Set<String> setA = pd.a(responseConsents);
            if (setA == null) {
                setA = kotlin.collections.s0.emptySet();
            }
            Set<String> set2 = setA;
            Set<String> setG = pd.g(responseConsents);
            if (setG == null) {
                setG = kotlin.collections.s0.emptySet();
            }
            Set<String> set3 = setG;
            Set<String> setC = pd.c(responseConsents);
            if (setC == null) {
                setC = kotlin.collections.s0.emptySet();
            }
            Set<String> set4 = setC;
            Set<String> setF = pd.f(responseConsents);
            if (setF == null) {
                setF = kotlin.collections.s0.emptySet();
            }
            Set<String> set5 = setF;
            Set<String> setB = pd.b(responseConsents);
            if (setB == null) {
                setB = kotlin.collections.s0.emptySet();
            }
            Set<String> set6 = setB;
            Set<String> setH = pd.h(responseConsents);
            if (setH == null) {
                setH = kotlin.collections.s0.emptySet();
            }
            Set<String> set7 = setH;
            Set<String> setD = pd.d(responseConsents);
            if (setD == null) {
                setD = kotlin.collections.s0.emptySet();
            }
            return new kl(set, set2, set3, set4, set5, set6, set7, setD, false, null, str, ViewUtils.EDGE_TO_EDGE_FLAGS, null);
        }

        private a() {
        }
    }

    public kl(@Nullable Set<String> set, @Nullable Set<String> set2, @Nullable Set<String> set3, @Nullable Set<String> set4, @Nullable Set<String> set5, @Nullable Set<String> set6, @Nullable Set<String> set7, @Nullable Set<String> set8, boolean z10, @Nullable String str, @Nullable String str2) {
        this.f66408a = set;
        this.f66409b = set2;
        this.f66410c = set3;
        this.f66411d = set4;
        this.f66412e = set5;
        this.f66413f = set6;
        this.f66414g = set7;
        this.f66415h = set8;
        this.f66416i = z10;
        this.f66417j = str;
        this.f66418k = str2;
    }

    @Nullable
    public final Set<String> a() {
        return this.f66409b;
    }

    @Nullable
    public final Set<String> b() {
        return this.f66413f;
    }

    @Nullable
    public final Set<String> c() {
        return this.f66411d;
    }

    @Nullable
    public final Set<String> d() {
        return this.f66415h;
    }

    @Nullable
    public final Set<String> e() {
        return this.f66408a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl)) {
            return false;
        }
        kl klVar = (kl) obj;
        return Intrinsics.areEqual(this.f66408a, klVar.f66408a) && Intrinsics.areEqual(this.f66409b, klVar.f66409b) && Intrinsics.areEqual(this.f66410c, klVar.f66410c) && Intrinsics.areEqual(this.f66411d, klVar.f66411d) && Intrinsics.areEqual(this.f66412e, klVar.f66412e) && Intrinsics.areEqual(this.f66413f, klVar.f66413f) && Intrinsics.areEqual(this.f66414g, klVar.f66414g) && Intrinsics.areEqual(this.f66415h, klVar.f66415h) && this.f66416i == klVar.f66416i && Intrinsics.areEqual(this.f66417j, klVar.f66417j) && Intrinsics.areEqual(this.f66418k, klVar.f66418k);
    }

    @Nullable
    public final Set<String> f() {
        return this.f66412e;
    }

    @Nullable
    public final Set<String> g() {
        return this.f66410c;
    }

    @Nullable
    public final Set<String> h() {
        return this.f66414g;
    }

    public int hashCode() {
        Set<String> set = this.f66408a;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Set<String> set2 = this.f66409b;
        int iHashCode2 = (iHashCode + (set2 == null ? 0 : set2.hashCode())) * 31;
        Set<String> set3 = this.f66410c;
        int iHashCode3 = (iHashCode2 + (set3 == null ? 0 : set3.hashCode())) * 31;
        Set<String> set4 = this.f66411d;
        int iHashCode4 = (iHashCode3 + (set4 == null ? 0 : set4.hashCode())) * 31;
        Set<String> set5 = this.f66412e;
        int iHashCode5 = (iHashCode4 + (set5 == null ? 0 : set5.hashCode())) * 31;
        Set<String> set6 = this.f66413f;
        int iHashCode6 = (iHashCode5 + (set6 == null ? 0 : set6.hashCode())) * 31;
        Set<String> set7 = this.f66414g;
        int iHashCode7 = (iHashCode6 + (set7 == null ? 0 : set7.hashCode())) * 31;
        Set<String> set8 = this.f66415h;
        int iHashCode8 = (((iHashCode7 + (set8 == null ? 0 : set8.hashCode())) * 31) + Boolean.hashCode(this.f66416i)) * 31;
        String str = this.f66417j;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66418k;
        return iHashCode9 + (str2 != null ? str2.hashCode() : 0);
    }

    @Nullable
    public final String i() {
        return this.f66417j;
    }

    public final boolean j() {
        return this.f66416i;
    }

    @Nullable
    public final String k() {
        return this.f66418k;
    }

    @NotNull
    public String toString() {
        return "UserStatusParameters(enabledConsentPurposeIds=" + this.f66408a + ", disabledConsentPurposeIds=" + this.f66409b + ", enabledLIPurposeIds=" + this.f66410c + ", disabledLIPurposeIds=" + this.f66411d + ", enabledConsentVendorIds=" + this.f66412e + ", disabledConsentVendorIds=" + this.f66413f + ", enabledLIVendorIds=" + this.f66414g + ", disabledLIVendorIds=" + this.f66415h + ", sendAPIEvent=" + this.f66416i + ", eventAction=" + this.f66417j + ", tcfCs=" + this.f66418k + ")";
    }

    public /* synthetic */ kl(Set set, Set set2, Set set3, Set set4, Set set5, Set set6, Set set7, Set set8, boolean z10, String str, String str2, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? kotlin.collections.s0.emptySet() : set, (i10 & 2) != 0 ? kotlin.collections.s0.emptySet() : set2, (i10 & 4) != 0 ? kotlin.collections.s0.emptySet() : set3, (i10 & 8) != 0 ? kotlin.collections.s0.emptySet() : set4, (i10 & 16) != 0 ? kotlin.collections.s0.emptySet() : set5, (i10 & 32) != 0 ? kotlin.collections.s0.emptySet() : set6, (i10 & 64) != 0 ? kotlin.collections.s0.emptySet() : set7, (i10 & 128) != 0 ? kotlin.collections.s0.emptySet() : set8, (i10 & 256) != 0 ? false : z10, (i10 & 512) != 0 ? null : str, (i10 & 1024) == 0 ? str2 : null);
    }
}
