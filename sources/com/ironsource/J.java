package com.ironsource;

import com.ironsource.C3646p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<H> f35154b = new CopyOnWriteArrayList();

    public J(int i10) {
        this.f35153a = i10;
    }

    private final boolean b() {
        return this.f35153a == 0;
    }

    private final boolean c() {
        return this.f35153a != -1;
    }

    public final void a(@Nullable H h10) {
        if (b()) {
            return;
        }
        if (a()) {
            kotlin.collections.b0.removeFirstOrNull(this.f35154b);
        }
        if (h10 == null) {
            h10 = new H(C3646p0.a.NotPartOfWaterfall);
        }
        this.f35154b.add(h10);
    }

    @NotNull
    public final String d() {
        List<H> list = this.f35154b;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((H) it.next()).b().ordinal()));
        }
        return kotlin.collections.b0.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    private final boolean a() {
        return c() && this.f35154b.size() >= this.f35153a;
    }
}
