package com.ironsource;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class V1 implements W1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3585l9 f35873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final com.ironsource.mediationsdk.d f35874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final C3426c2 f35875c;

    public V1(@NotNull C3585l9 instanceInfo, @NotNull com.ironsource.mediationsdk.d auctionDataUtils, @Nullable C3426c2 c3426c2) {
        Intrinsics.checkNotNullParameter(instanceInfo, "instanceInfo");
        Intrinsics.checkNotNullParameter(auctionDataUtils, "auctionDataUtils");
        this.f35873a = instanceInfo;
        this.f35874b = auctionDataUtils;
        this.f35875c = c3426c2;
    }

    @Override // com.ironsource.W1
    public void a(@NotNull String methodName) {
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        C3426c2 c3426c2 = this.f35875c;
        if (c3426c2 == null || (listEmptyList = c3426c2.b()) == null) {
            listEmptyList = kotlin.collections.b0.emptyList();
        }
        a(listEmptyList, methodName);
    }

    @Override // com.ironsource.W1
    public void b(@NotNull String methodName) {
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        C3426c2 c3426c2 = this.f35875c;
        if (c3426c2 == null || (listEmptyList = c3426c2.a()) == null) {
            listEmptyList = kotlin.collections.b0.emptyList();
        }
        a(listEmptyList, methodName);
    }

    @Override // com.ironsource.W1
    public void c(@NotNull String methodName) {
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        C3426c2 c3426c2 = this.f35875c;
        if (c3426c2 == null || (listEmptyList = c3426c2.c()) == null) {
            listEmptyList = kotlin.collections.b0.emptyList();
        }
        a(listEmptyList, methodName);
    }

    private final void a(List<String> list, String str) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f35874b.a(str, this.f35873a.e(), com.ironsource.mediationsdk.d.b().a(it.next(), this.f35873a.e(), this.f35873a.f(), this.f35873a.d(), "", "", "", ""));
        }
    }
}
