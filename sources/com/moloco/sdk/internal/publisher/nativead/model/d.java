package com.moloco.sdk.internal.publisher.nativead.model;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.publisher.nativead.model.a;
import com.moloco.sdk.internal.publisher.nativead.model.b;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f48807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f48808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f48809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f48810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f48811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f48812f;

    public d(@NotNull Map<Integer, b.a> data, @NotNull Map<Integer, b.C0610b> images, @NotNull Map<Integer, b.c> titles, @NotNull Map<Integer, b.d> videos, @NotNull List<? extends Pair<? extends a.AbstractC0608a, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>> failedAssets) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(videos, "videos");
        Intrinsics.checkNotNullParameter(failedAssets, "failedAssets");
        this.f48807a = data;
        this.f48808b = images;
        this.f48809c = titles;
        this.f48810d = videos;
        this.f48811e = failedAssets;
        this.f48812f = g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.publisher.nativead.model.c
            @Override // oc.a
            public final Object invoke() {
                return d.a(this.f48806a);
            }
        });
    }

    public final Map<Integer, b.a> a() {
        return this.f48807a;
    }

    public final Map<Integer, b.C0610b> b() {
        return this.f48808b;
    }

    public final Map<Integer, b.c> c() {
        return this.f48809c;
    }

    public final Map<Integer, b.d> d() {
        return this.f48810d;
    }

    public final List<Pair<a.AbstractC0608a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>> e() {
        return this.f48811e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f48807a, dVar.f48807a) && Intrinsics.areEqual(this.f48808b, dVar.f48808b) && Intrinsics.areEqual(this.f48809c, dVar.f48809c) && Intrinsics.areEqual(this.f48810d, dVar.f48810d) && Intrinsics.areEqual(this.f48811e, dVar.f48811e);
    }

    public final Map<Integer, b> f() {
        return (Map) this.f48812f.getValue();
    }

    public int hashCode() {
        return (((((((this.f48807a.hashCode() * 31) + this.f48808b.hashCode()) * 31) + this.f48809c.hashCode()) * 31) + this.f48810d.hashCode()) * 31) + this.f48811e.hashCode();
    }

    @NotNull
    public String toString() {
        return "PreparedNativeAssets(data=" + this.f48807a + ", images=" + this.f48808b + ", titles=" + this.f48809c + ", videos=" + this.f48810d + ", failedAssets=" + this.f48811e + ')';
    }

    @NotNull
    public final d a(@NotNull Map<Integer, b.a> data, @NotNull Map<Integer, b.C0610b> images, @NotNull Map<Integer, b.c> titles, @NotNull Map<Integer, b.d> videos, @NotNull List<? extends Pair<? extends a.AbstractC0608a, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>> failedAssets) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(videos, "videos");
        Intrinsics.checkNotNullParameter(failedAssets, "failedAssets");
        return new d(data, images, titles, videos, failedAssets);
    }

    @Nullable
    public final Uri b(int i10) {
        b.C0610b c0610b = (b.C0610b) this.f48808b.get(Integer.valueOf(i10));
        if (c0610b != null) {
            return c0610b.d();
        }
        return null;
    }

    @Nullable
    public final String c(int i10) {
        b.c cVar = (b.c) this.f48809c.get(Integer.valueOf(i10));
        if (cVar != null) {
            return cVar.d();
        }
        return null;
    }

    @Nullable
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a d(int i10) {
        b.d dVar = (b.d) this.f48810d.get(Integer.valueOf(i10));
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ d a(d dVar, Map map, Map map2, Map map3, Map map4, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = dVar.f48807a;
        }
        if ((i10 & 2) != 0) {
            map2 = dVar.f48808b;
        }
        Map map5 = map2;
        if ((i10 & 4) != 0) {
            map3 = dVar.f48809c;
        }
        Map map6 = map3;
        if ((i10 & 8) != 0) {
            map4 = dVar.f48810d;
        }
        Map map7 = map4;
        if ((i10 & 16) != 0) {
            list = dVar.f48811e;
        }
        return dVar.a(map, map5, map6, map7, list);
    }

    public static final Map a(d dVar) {
        return o0.plus(o0.plus(o0.plus(dVar.f48807a, dVar.f48808b), dVar.f48809c), dVar.f48810d);
    }

    @Nullable
    public final String a(int i10) {
        b.a aVar = (b.a) this.f48807a.get(Integer.valueOf(i10));
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }
}
