package com.ironsource;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.ironsource.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3493g1 implements Ze<JSONArray> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<C3476f1> f37183a = new ArrayList();

    /* JADX INFO: renamed from: com.ironsource.g1$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37184a;

        static {
            int[] iArr = new int[Ye.values().length];
            try {
                iArr[Ye.FullHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ye.CurrentlyLoadedAds.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f37184a = iArr;
        }
    }

    @Override // com.ironsource.InterfaceC3465e7
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONArray a(@NotNull Ye mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i10 = a.f37184a[mode.ordinal()];
        if (i10 == 1) {
            List<C3476f1> listB = b();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listB, 10));
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(((C3476f1) it.next()).d());
            }
            return new JSONArray((Collection) arrayList);
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        List<C3476f1> listA = a();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listA, 10));
        Iterator<T> it2 = listA.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C3476f1) it2.next()).c());
        }
        return new JSONArray((Collection) arrayList2);
    }

    public final void a(@NotNull C3476f1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f37183a.add(event);
    }

    private final List<C3476f1> a() {
        List<C3476f1> list = this.f37183a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C3476f1 c3476f1 = (C3476f1) obj;
            if (c3476f1.e() != We.LoadSuccess && c3476f1.e() != We.LoadRequest) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C3476f1) it.next()).a());
        }
        Set set = kotlin.collections.b0.toSet(arrayList2);
        List<C3476f1> list2 = this.f37183a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            C3476f1 c3476f12 = (C3476f1) obj2;
            if (c3476f12.e() == We.LoadSuccess && !set.contains(c3476f12.a())) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    private final List<C3476f1> b() {
        List<C3476f1> list = this.f37183a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C3476f1) obj).e() != We.LoadRequest) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
