package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f52303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f52304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f52305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f52306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0 f52307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f52308f;

    public d(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3, @NotNull i0 buttonTracker, @NotNull l vastTracker) {
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(buttonTracker, "buttonTracker");
        Intrinsics.checkNotNullParameter(vastTracker, "vastTracker");
        this.f52303a = customUserEventBuilderService;
        this.f52304b = list;
        this.f52305c = list2;
        this.f52306d = list3;
        this.f52307e = buttonTracker;
        this.f52308f = vastTracker;
    }

    public final void a(@NotNull a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.f52307e.a(button);
    }

    public final void b() {
        List list = this.f52306d;
        if (list != null) {
            l.a.a(this.f52308f, list, null, null, null, 14, null);
            this.f52306d = null;
        }
    }

    public final void a(@NotNull a.AbstractC0733a.c.EnumC0735a buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.f52307e.a(buttonType);
    }

    public final void a(@NotNull a.AbstractC0733a.f position) {
        Intrinsics.checkNotNullParameter(position, "position");
        List list = this.f52304b;
        if (list != null) {
            l.a.a(this.f52308f, list, null, null, null, this.f52307e.p(), this.f52303a, position, 14, null);
            this.f52304b = null;
        }
    }

    public /* synthetic */ d(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, List list, List list2, List list3, i0 i0Var, l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this(aVar, list, list2, list3, (i10 & 16) != 0 ? j.a() : i0Var, (i10 & 32) != 0 ? n.b() : lVar);
    }

    public final void a() {
        List list = this.f52305c;
        if (list != null) {
            l.a.a(this.f52308f, list, null, null, null, 14, null);
            this.f52305c = null;
        }
    }
}
