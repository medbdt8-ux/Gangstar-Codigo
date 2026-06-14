package io.didomi.sdk;

import androidx.lifecycle.ViewModel;
import com.ironsource.C3411b4;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class kc extends ViewModel {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final a f66317h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f66318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final wl f66319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final h9 f66320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final p9 f66321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public em f66322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f66323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected List<InternalVendor> f66324g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66325a;

        static {
            int[] iArr = new int[em.values().length];
            try {
                iArr[em.f65650b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[em.f65649a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[em.f65651c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[em.f65652d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f66325a = iArr;
        }
    }

    public kc(@NotNull n0 configurationRepository, @NotNull wl vendorRepository, @NotNull h9 languagesHelper, @NotNull p9 logoProvider) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        this.f66318a = configurationRepository;
        this.f66319b = vendorRepository;
        this.f66320c = languagesHelper;
        this.f66321d = logoProvider;
    }

    public final void a(@NotNull em emVar) {
        Intrinsics.checkNotNullParameter(emVar, "<set-?>");
        this.f66322e = emVar;
    }

    @Nullable
    public final String b() {
        List<InternalVendor> listL = l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL) {
            if (((InternalVendor) obj).isIabVendor()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        if (size <= 0) {
            return null;
        }
        return h9.a(this.f66320c, size == 1 ? "single_iab_partner_count" : "iab_partners_count", null, kotlin.collections.o0.mapOf(TuplesKt.to("{nb}", String.valueOf(size))), null, 10, null);
    }

    @NotNull
    protected final h9 c() {
        return this.f66320c;
    }

    @NotNull
    public final p9 d() {
        return this.f66321d;
    }

    @Nullable
    public final String e() {
        List<InternalVendor> listL = l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL) {
            if (!((InternalVendor) obj).isIabVendor()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        if (size <= 0) {
            return null;
        }
        return h9.a(this.f66320c, size == 1 ? "single_non_iab_partner_count" : "non_iab_partners_count", null, kotlin.collections.o0.mapOf(TuplesKt.to("{nb}", String.valueOf(size))), null, 10, null);
    }

    @NotNull
    public final em f() {
        em emVar = this.f66322e;
        if (emVar != null) {
            return emVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedInfoType");
        return null;
    }

    @NotNull
    public final String g() {
        String str = this.f66323f;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedItemName");
        return null;
    }

    @NotNull
    public final String h() {
        int i10 = b.f66325a[f().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return g();
        }
        if (i10 == 3) {
            String str = String.format("%s > %s", Arrays.copyOf(new Object[]{g(), h9.a(this.f66320c, C3411b4.j.f36697b0, (ie) null, (Map) null, 6, (Object) null)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String str2 = String.format("%s > %s", Arrays.copyOf(new Object[]{g(), h9.a(this.f66320c, "legitimate_interest", (ie) null, (Map) null, 6, (Object) null)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @NotNull
    public final String i() {
        int i10 = b.f66325a[f().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return g();
        }
        if (i10 == 3) {
            String str = String.format("%s, %s", Arrays.copyOf(new Object[]{g(), h9.a(this.f66320c, C3411b4.j.f36697b0, (ie) null, (Map) null, 6, (Object) null)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String str2 = String.format("%s, %s", Arrays.copyOf(new Object[]{g(), h9.a(this.f66320c, "legitimate_interest", (ie) null, (Map) null, 6, (Object) null)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @NotNull
    public final String j() {
        return ta.f67811a.a(this.f66318a, this.f66320c);
    }

    @NotNull
    public final List<fc> k() {
        List<InternalVendor> listL = l();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listL, 10));
        for (InternalVendor internalVendor : listL) {
            arrayList.add(new fc(internalVendor.getId().hashCode(), he.k(internalVendor.getName()), internalVendor.isIabVendor()));
        }
        return arrayList;
    }

    @NotNull
    protected final List<InternalVendor> l() {
        List<InternalVendor> list = this.f66324g;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException(Didomi.VIEW_VENDORS);
        return null;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f66323f = str;
    }

    protected final void a(@NotNull List<InternalVendor> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f66324g = list;
    }

    @NotNull
    public final io.didomi.sdk.a a() {
        String strA;
        String strA2 = h9.a(this.f66320c, "close", null, null, null, 14, null);
        int i10 = b.f66325a[f().ordinal()];
        if (i10 == 1) {
            strA = h9.a(this.f66320c, "go_back_to_category_configuration_view", null, kotlin.collections.o0.mapOf(TuplesKt.to("{categoryName}", g())), null, 10, null);
        } else if (i10 != 2) {
            strA = h9.a(this.f66320c, "go_back_to_purpose_configuration_view", null, kotlin.collections.o0.mapOf(TuplesKt.to("{targetName}", g())), null, 10, null);
        } else {
            strA = h9.a(this.f66320c, "go_back_to_purposes_list", null, null, null, 14, null);
        }
        return new io.didomi.sdk.a(strA2, strA, null, false, null, 0, null, null, 252, null);
    }

    public final void a(@NotNull PurposeCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        a(em.f65650b);
        a(h9.a(this.f66320c, category.getName(), null, 2, null));
        a(y8.c(xl.a(this.f66319b, category)));
    }

    public final void a(@NotNull InternalPurpose purpose, @NotNull em vendorsInfoType) {
        List<InternalVendor> listC;
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(vendorsInfoType, "vendorsInfoType");
        a(vendorsInfoType);
        a(purpose.getName());
        int i10 = b.f66325a[vendorsInfoType.ordinal()];
        if (i10 == 2) {
            listC = xl.c(this.f66319b, purpose);
        } else if (i10 == 3) {
            listC = xl.a(this.f66319b, purpose);
        } else if (i10 != 4) {
            listC = kotlin.collections.b0.emptyList();
        } else {
            listC = xl.b(this.f66319b, purpose);
        }
        a(y8.c(listC));
    }
}
