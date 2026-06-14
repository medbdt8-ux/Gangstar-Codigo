package com.ironsource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class pg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<AbstractC3814z> f38678a;

    /* JADX WARN: Multi-variable type inference failed */
    public pg(@NotNull List<? extends AbstractC3814z> instances) {
        Intrinsics.checkNotNullParameter(instances, "instances");
        this.f38678a = instances;
    }

    @NotNull
    public final List<AbstractC3814z> a() {
        return this.f38678a;
    }

    @NotNull
    public final List<AbstractC3814z> b() {
        return this.f38678a;
    }

    public final int c() {
        return this.f38678a.size();
    }

    @NotNull
    public final String d() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC3814z abstractC3814z : this.f38678a) {
            arrayList.add(a(abstractC3814z.h(), abstractC3814z.r()));
        }
        return kotlin.collections.b0.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pg) && Intrinsics.areEqual(this.f38678a, ((pg) obj).f38678a);
    }

    public int hashCode() {
        return this.f38678a.hashCode();
    }

    @NotNull
    public String toString() {
        return "WaterfallInstances(instances=" + this.f38678a + ")";
    }

    @NotNull
    public final pg a(@NotNull List<? extends AbstractC3814z> instances) {
        Intrinsics.checkNotNullParameter(instances, "instances");
        return new pg(instances);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ pg a(pg pgVar, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = pgVar.f38678a;
        }
        return pgVar.a(list);
    }

    private final String a(C3595m2 c3595m2, int i10) {
        kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
        String str = String.format("%s%s", Arrays.copyOf(new Object[]{Integer.valueOf(i10), c3595m2.c()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }
}
