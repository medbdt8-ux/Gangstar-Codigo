package com.ironsource;

import android.text.TextUtils;
import com.ironsource.AbstractC3629o0;
import com.ironsource.D0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronLog;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class K2 extends AbstractC3629o0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final WeakReference<N2> f35207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final a f35208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final L2 f35209l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K2(@NotNull C3612n0 tools, @NotNull L2 adUnitData, @NotNull N2 listener) {
        String str;
        int iB;
        super(tools, adUnitData, listener, null, 8, null);
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f35207j = new WeakReference<>(listener);
        this.f35208k = new a();
        this.f35209l = adUnitData;
        C3454dd c3454ddG = g();
        IronLog.INTERNAL.verbose("placement = " + c3454ddG);
        if (c3454ddG == null || TextUtils.isEmpty(c3454ddG.c())) {
            kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
            str = String.format("can't load banner - %s", Arrays.copyOf(new Object[]{c3454ddG == null ? "placement is null" : "placement name is empty"}, 1));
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
    public C3663q0 b() {
        return new R2(this.f35209l.b(), a(l()));
    }

    private final class a extends AbstractC3629o0.a implements InterfaceC3800y2 {
        public a() {
            super();
        }

        @Override // com.ironsource.InterfaceC3800y2
        public void a(@NotNull C3766w2 instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            IronLog.INTERNAL.verbose(K2.this.a(instance.q()));
            N2 n22 = (N2) K2.this.f35207j.get();
            if (n22 != null) {
                n22.g();
            }
        }

        @Override // com.ironsource.AbstractC3629o0.a, com.ironsource.D
        public void b(@NotNull AbstractC3814z instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            super.b(instance);
            InterfaceC3781x0 interfaceC3781x0I = K2.this.i();
            if (interfaceC3781x0I != null) {
                interfaceC3781x0I.a(instance.e());
            }
        }

        @Override // com.ironsource.InterfaceC3800y2
        public void c(@NotNull C3766w2 instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            IronLog.INTERNAL.verbose(K2.this.a(instance.q()));
            N2 n22 = (N2) K2.this.f35207j.get();
            if (n22 != null) {
                n22.h();
            }
        }

        @Override // com.ironsource.InterfaceC3800y2
        public void b(@NotNull C3766w2 instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            IronLog.INTERNAL.verbose(K2.this.a(instance.q()));
            N2 n22 = (N2) K2.this.f35207j.get();
            if (n22 != null) {
                n22.j();
            }
        }
    }

    private final ISBannerSize l() {
        return f().a(this.f35209l.b().h());
    }

    public final void a(@Nullable eg egVar, @NotNull InterfaceC3781x0 displayListener) {
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        if (egVar != null) {
            a(new A2(egVar), displayListener);
        }
    }

    @Override // com.ironsource.AbstractC3629o0
    @NotNull
    protected C a() {
        return new C() { // from class: com.ironsource.hi
            @Override // com.ironsource.C
            public final AbstractC3814z a(A a10, G g10) {
                return K2.a(this.f37326a, a10, g10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC3814z a(K2 this$0, A instanceData, G adInstancePayload) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(instanceData, "instanceData");
        Intrinsics.checkNotNullParameter(adInstancePayload, "adInstancePayload");
        return new C3766w2(new V0(this$0.f(), D0.b.PROVIDER), instanceData, adInstancePayload, this$0.f35208k);
    }

    private final ISBannerSize a(ISBannerSize iSBannerSize) {
        if (!iSBannerSize.isSmart()) {
            return iSBannerSize;
        }
        if (AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext())) {
            return com.ironsource.mediationsdk.l.a();
        }
        return ISBannerSize.BANNER;
    }
}
