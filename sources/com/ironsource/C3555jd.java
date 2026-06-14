package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.jd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3555jd implements C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f37457a;

    public C3555jd(@NotNull String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        this.f37457a = placementName;
    }

    @Override // com.ironsource.C0
    @NotNull
    public Map<String, Object> a(@Nullable A0 a02) {
        HashMap map = new HashMap();
        map.put("placement", this.f37457a);
        return map;
    }
}
