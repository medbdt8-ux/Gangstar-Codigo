package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f50859a = new LinkedHashMap();

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.f50859a.put(button.d(), button);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0
    @NotNull
    public List<a.AbstractC0733a.c> p() {
        List list = kotlin.collections.o0.toList(this.f50859a);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((a.AbstractC0733a.c) ((Pair) it.next()).getSecond());
        }
        return arrayList;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c.EnumC0735a buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.f50859a.remove(buttonType);
    }
}
