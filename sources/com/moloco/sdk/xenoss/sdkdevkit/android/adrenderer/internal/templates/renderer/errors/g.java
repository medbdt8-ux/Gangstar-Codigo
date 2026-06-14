package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.f;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.k;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.m;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public abstract class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f50660f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final kotlin.f f50661g = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.i
        @Override // oc.a
        public final Object invoke() {
            return g.b();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f50664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f50665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f50666e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public static /* synthetic */ void b() {
        }

        @NotNull
        public final Map<String, g> a() {
            return (Map) g.f50661g.getValue();
        }

        public a() {
        }

        @NotNull
        public final g a(@NotNull String description) {
            Intrinsics.checkNotNullParameter(description, "description");
            g gVar = a().get(description);
            return gVar == null ? b.f50667h : gVar;
        }
    }

    public static final class b extends g {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f50667h = new b();

        public b() {
            super(Integer.MIN_VALUE, "UNKNOWN", false, true, false, 16, null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -2068672870;
        }

        @NotNull
        public String toString() {
            return "UndocumentedTemplateError";
        }
    }

    public /* synthetic */ g(int i10, String str, boolean z10, boolean z11, boolean z12, kotlin.jvm.internal.l lVar) {
        this(i10, str, z10, z11, z12);
    }

    public static final Map b() {
        List listListOf = b0.listOf((Object[]) new g[]{a.C0670a.f50641i, m.c.f50686j, m.a.f50684j, m.b.f50685j, m.d.f50687j, m.e.f50688j, m.f.f50689j, m.g.f50690j, c.C0672c.f50651i, c.b.f50650i, c.a.f50649i, d.a.f50653i, b.a.f50643i, b.c.f50645i, b.d.f50646i, b.C0671b.f50644i, b.e.f50647i, j.a.f50669i, j.b.f50670i, e.a.f50655i, k.a.f50672i, f.a.f50657i, f.b.f50658i, f.c.f50659i});
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(((g) obj).c(), obj);
        }
        return linkedHashMap;
    }

    @NotNull
    public String c() {
        return this.f50663b;
    }

    public final int d() {
        return this.f50662a;
    }

    public boolean e() {
        return this.f50666e;
    }

    public boolean f() {
        return this.f50664c;
    }

    public boolean g() {
        return this.f50665d;
    }

    public g(int i10, String str, boolean z10, boolean z11, boolean z12) {
        this.f50662a = i10;
        this.f50663b = str;
        this.f50664c = z10;
        this.f50665d = z11;
        this.f50666e = z12;
    }

    public /* synthetic */ g(int i10, String str, boolean z10, boolean z11, boolean z12, int i11, kotlin.jvm.internal.l lVar) {
        this(i10, str, z10, z11, (i11 & 16) != 0 ? false : z12, null);
    }
}
