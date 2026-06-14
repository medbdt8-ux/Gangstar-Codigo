package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f51912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f51913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f51914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i0 f51915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f51916e;

    public i(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @Nullable List<String> list, @Nullable List<String> list2, @NotNull i0 buttonTracker, @NotNull l vastTracker) {
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(buttonTracker, "buttonTracker");
        Intrinsics.checkNotNullParameter(vastTracker, "vastTracker");
        this.f51912a = customUserEventBuilderService;
        this.f51913b = list;
        this.f51914c = list2;
        this.f51915d = buttonTracker;
        this.f51916e = vastTracker;
    }

    public final void a(@NotNull a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.f51915d.a(button);
    }

    public final void a(@NotNull a.AbstractC0733a.c.EnumC0735a buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.f51915d.a(buttonType);
    }

    public final void a(@NotNull a.AbstractC0733a.f lastClickPosition) {
        Intrinsics.checkNotNullParameter(lastClickPosition, "lastClickPosition");
        List list = this.f51913b;
        if (list != null) {
            l.a.a(this.f51916e, list, null, null, null, this.f51915d.p(), this.f51912a, lastClickPosition, 14, null);
            this.f51913b = null;
        }
    }

    public /* synthetic */ i(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, List list, List list2, i0 i0Var, l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this(aVar, list, list2, (i10 & 8) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.j.a() : i0Var, (i10 & 16) != 0 ? n.b() : lVar);
    }

    public final void a() {
        List list = this.f51914c;
        if (list != null) {
            l.a.a(this.f51916e, list, null, null, null, 14, null);
            this.f51914c = null;
        }
    }
}
