package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class G5 implements C0 {
    @NotNull
    public final Map<String, Object> a(@NotNull C3475f0 adProperties) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        String string = adProperties.a().toString();
        Intrinsics.checkNotNullExpressionValue(string, "adProperties.adFormat.toString()");
        map.put(Ya.f36174f, string);
        map.put("adf", Integer.valueOf(C3627nf.c(adProperties.a())));
        String string2 = adProperties.b().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "adProperties.adId.toString()");
        map.put(Ya.f36177i, string2);
        map.put("mediationAdUnitId", adProperties.c());
        map.put("isMultipleAdUnits", 1);
        return map;
    }
}
