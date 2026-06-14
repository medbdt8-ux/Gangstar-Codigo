package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.n;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f51853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f51854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f51855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f51856d;

    public h(@Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3, @NotNull l vastTracker) {
        Intrinsics.checkNotNullParameter(vastTracker, "vastTracker");
        this.f51853a = list;
        this.f51854b = list2;
        this.f51855c = list3;
        this.f51856d = vastTracker;
    }

    public final void a() {
        List list = this.f51854b;
        if (list != null) {
            l.a.a(this.f51856d, list, null, null, null, 14, null);
            this.f51854b = null;
        }
    }

    public final boolean b() {
        List list = this.f51853a;
        if (list == null) {
            return false;
        }
        l.a.a(this.f51856d, list, null, null, null, 14, null);
        this.f51853a = null;
        return true;
    }

    public static /* synthetic */ void a(h hVar, x xVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            xVar = null;
        }
        hVar.a(xVar);
    }

    public final void a(@Nullable x xVar) {
        List list = this.f51855c;
        if (list != null) {
            l.a.a(this.f51856d, list, xVar, null, null, 12, null);
        }
    }

    public /* synthetic */ h(List list, List list2, List list3, l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this(list, list2, list3, (i10 & 8) != 0 ? n.b() : lVar);
    }
}
