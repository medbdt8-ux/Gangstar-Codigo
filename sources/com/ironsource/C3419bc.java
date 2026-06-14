package com.ironsource;

import android.text.TextUtils;
import com.ironsource.AbstractC3629o0;
import com.ironsource.D0;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3419bc extends AbstractC3629o0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3419bc(@NotNull C3612n0 adTools, @NotNull C3436cc adUnitData, @NotNull InterfaceC3453dc listener) {
        String str;
        int iB;
        super(adTools, adUnitData, listener, null, 8, null);
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C3454dd c3454ddG = g();
        IronLog.INTERNAL.verbose("placement = " + c3454ddG);
        if (c3454ddG == null || TextUtils.isEmpty(c3454ddG.c())) {
            kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
            str = String.format("can't load native ad - %s", Arrays.copyOf(new Object[]{c3454ddG == null ? "placement is null" : "placement name is empty"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            iB = C3815z0.b(adUnitData.b().a());
        } else {
            str = null;
            iB = 510;
        }
        if (str != null) {
            IronLog.API.error(a(str));
            a(iB, str);
        }
    }

    @Override // com.ironsource.AbstractC3629o0
    @NotNull
    protected C a() {
        return new C() { // from class: com.ironsource.bk
            @Override // com.ironsource.C
            public final AbstractC3814z a(A a10, G g10) {
                return C3419bc.a(this.f36812a, a10, g10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC3814z a(C3419bc this$0, A adInstanceData, G adInstancePayload) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInstanceData, "adInstanceData");
        Intrinsics.checkNotNullParameter(adInstancePayload, "adInstancePayload");
        return new Tb(new V0(this$0.f(), D0.b.PROVIDER), adInstanceData, adInstancePayload, new AbstractC3629o0.a());
    }
}
