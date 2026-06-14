package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.profileinstaller.ProfileVerifier;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class j {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f52434p = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f52435q = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f52436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f52437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f52438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f52439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f52440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f52441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f52442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f52443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f52444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i0 f52445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l f52446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f52447l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f52448m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f52449n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f52450o;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final j a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.h linearTracking, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService) {
            Intrinsics.checkNotNullParameter(linearTracking, "linearTracking");
            Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
            return new j(customUserEventBuilderService, linearTracking.a(), linearTracking.d(), linearTracking.m(), linearTracking.e(), linearTracking.f(), linearTracking.n(), linearTracking.c(), linearTracking.g(), linearTracking.o(), linearTracking.h(), linearTracking.j(), linearTracking.k(), linearTracking.l(), linearTracking.b(), linearTracking.i(), null, null, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, null);
        }

        public a() {
        }
    }

    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(Long.valueOf(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.a) obj).a()), Long.valueOf(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.a) obj2).a()));
        }
    }

    public static final class c implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(Integer.valueOf(((n) obj).a()), Integer.valueOf(((n) obj2).a()));
        }
    }

    public j(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable List<String> list5, @Nullable List<String> list6, @Nullable List<String> list7, @Nullable List<String> list8, @Nullable List<String> list9, @Nullable List<String> list10, @Nullable List<String> list11, @Nullable List<String> list12, @Nullable List<String> list13, @Nullable List<String> list14, @Nullable List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g> list15, @NotNull i0 buttonTracker, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l vastTracker) {
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(buttonTracker, "buttonTracker");
        Intrinsics.checkNotNullParameter(vastTracker, "vastTracker");
        this.f52436a = customUserEventBuilderService;
        this.f52437b = list;
        this.f52438c = list8;
        this.f52439d = list9;
        this.f52440e = list10;
        this.f52441f = list11;
        this.f52442g = list12;
        this.f52443h = list13;
        this.f52444i = list14;
        this.f52445j = buttonTracker;
        this.f52446k = vastTracker;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(b0.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList3.add(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.a((String) it.next(), 0L));
            }
            arrayList.addAll(arrayList3);
        }
        if (list3 != null) {
            ArrayList arrayList4 = new ArrayList(b0.collectionSizeOrDefault(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.a((String) it2.next(), 0L));
            }
            arrayList.addAll(arrayList4);
        }
        if (list4 != null) {
            ArrayList arrayList5 = new ArrayList(b0.collectionSizeOrDefault(list4, 10));
            Iterator<T> it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList5.add(new n((String) it3.next(), 25));
            }
            arrayList2.addAll(arrayList5);
        }
        if (list5 != null) {
            ArrayList arrayList6 = new ArrayList(b0.collectionSizeOrDefault(list5, 10));
            Iterator<T> it4 = list5.iterator();
            while (it4.hasNext()) {
                arrayList6.add(new n((String) it4.next(), 50));
            }
            arrayList2.addAll(arrayList6);
        }
        if (list6 != null) {
            ArrayList arrayList7 = new ArrayList(b0.collectionSizeOrDefault(list6, 10));
            Iterator<T> it5 = list6.iterator();
            while (it5.hasNext()) {
                arrayList7.add(new n((String) it5.next(), 75));
            }
            arrayList2.addAll(arrayList7);
        }
        if (list7 != null) {
            ArrayList arrayList8 = new ArrayList(b0.collectionSizeOrDefault(list7, 10));
            Iterator<T> it6 = list7.iterator();
            while (it6.hasNext()) {
                arrayList8.add(new n((String) it6.next(), 100));
            }
            arrayList2.addAll(arrayList8);
        }
        if (list15 != null) {
            for (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g gVar : list15) {
                t tVarA = gVar.a();
                if (tVarA instanceof t.b) {
                    arrayList.add(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.a(gVar.b(), ((t.b) gVar.a()).a()));
                } else {
                    if (!(tVarA instanceof t.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    arrayList2.add(new n(gVar.b(), ((t.a) gVar.a()).a()));
                }
            }
        }
        if (arrayList.size() > 1) {
            b0.sortWith(arrayList, new b());
        }
        this.f52447l = arrayList;
        if (arrayList2.size() > 1) {
            b0.sortWith(arrayList2, new c());
        }
        this.f52449n = arrayList2;
    }

    public static /* synthetic */ void a(j jVar, a.AbstractC0733a.f fVar, Integer num, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        jVar.a(fVar, num, str);
    }

    public static /* synthetic */ void b(j jVar, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        jVar.b(num, str);
    }

    public static /* synthetic */ void c(j jVar, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        jVar.c(num, str);
    }

    public static /* synthetic */ void d(j jVar, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        jVar.d(num, str);
    }

    public static /* synthetic */ void e(j jVar, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        jVar.e(num, str);
    }

    public static /* synthetic */ void f(j jVar, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        jVar.f(num, str);
    }

    public static /* synthetic */ void g(j jVar, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        jVar.g(num, str);
    }

    public final void a(@NotNull a.AbstractC0733a.f lastClickPosition, @Nullable Integer num, @Nullable String str) {
        Intrinsics.checkNotNullParameter(lastClickPosition, "lastClickPosition");
        List<String> list = this.f52437b;
        if (list != null) {
            this.f52446k.a(list, null, num, str, this.f52445j.p(), this.f52436a, lastClickPosition);
            this.f52437b = null;
        }
    }

    public final void b(@Nullable Integer num, @Nullable String str) {
        List<String> list = this.f52438c;
        if (list != null) {
            this.f52446k.a(list, null, num, str);
        }
    }

    public final void c(@Nullable Integer num, @Nullable String str) {
        List<String> list = this.f52440e;
        if (list != null) {
            this.f52446k.a(list, null, num, str);
        }
    }

    public final void d(@Nullable Integer num, @Nullable String str) {
        List<String> list = this.f52441f;
        if (list != null) {
            this.f52446k.a(list, null, num, str);
        }
    }

    public final void e(@Nullable Integer num, @Nullable String str) {
        List<String> list = this.f52442g;
        if (list != null) {
            this.f52446k.a(list, null, num, str);
        }
    }

    public final void f(@Nullable Integer num, @Nullable String str) {
        List<String> list = this.f52443h;
        if (list != null) {
            this.f52446k.a(list, null, num, str);
        }
    }

    public final void g(@Nullable Integer num, @Nullable String str) {
        List<String> list = this.f52439d;
        if (list != null) {
            this.f52446k.a(list, null, num, str);
        }
    }

    public static /* synthetic */ void a(j jVar, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        jVar.a(num, str);
    }

    public final void a(@Nullable Integer num, @Nullable String str) {
        List<String> list = this.f52444i;
        if (list != null) {
            this.f52446k.a(list, null, num, str);
            this.f52444i = null;
        }
    }

    public final void a(@NotNull a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.f52445j.a(button);
    }

    public final void a(@NotNull a.AbstractC0733a.c.EnumC0735a buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.f52445j.a(buttonType);
    }

    public static /* synthetic */ void a(j jVar, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = null;
        }
        jVar.a(str, i10, i11);
    }

    public final void a(@Nullable String str, int i10, int i11) {
        double d10 = (((double) i10) / ((double) i11)) * ((double) 100);
        List list = this.f52449n;
        List listSubList = list.subList(this.f52450o, list.size());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSubList) {
            if (((n) obj).a() > d10) {
                break;
            } else {
                arrayList.add(obj);
            }
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l lVar = this.f52446k;
        ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((n) it.next()).b());
        }
        lVar.a(arrayList2, null, Integer.valueOf(i10), str);
        this.f52450o += arrayList.size();
        List list2 = this.f52447l;
        List listSubList2 = list2.subList(this.f52448m, list2.size());
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listSubList2) {
            if (((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.a) obj2).a() > i10) {
                break;
            } else {
                arrayList3.add(obj2);
            }
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l lVar2 = this.f52446k;
        ArrayList arrayList4 = new ArrayList(b0.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.a) it2.next()).b());
        }
        lVar2.a(arrayList4, null, Integer.valueOf(i10), str);
        this.f52448m += arrayList3.size();
    }

    public /* synthetic */ j(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, List list12, List list13, List list14, List list15, i0 i0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this(aVar, list, list2, list3, list4, list5, list6, list7, list8, list9, list10, list11, list12, list13, list14, list15, (i10 & 65536) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.j.a() : i0Var, (i10 & 131072) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.n.b() : lVar);
    }
}
