package com.ironsource;

import android.content.Context;
import com.ironsource.C3710se;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3710se implements Ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3710se f39444a = new C3710se();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final C3761ve f39445b = new C3761ve();

    /* JADX INFO: renamed from: com.ironsource.se$a */
    public static final class a implements InterfaceC3556je {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3556je f39446a;

        a(InterfaceC3556je interfaceC3556je) {
            this.f39446a = interfaceC3556je;
        }

        @Override // com.ironsource.InterfaceC3556je
        public void a(@NotNull final C3455de sdkConfig) {
            Intrinsics.checkNotNullParameter(sdkConfig, "sdkConfig");
            C3761ve c3761ve = C3710se.f39445b;
            final InterfaceC3556je interfaceC3556je = this.f39446a;
            c3761ve.a(new Runnable() { // from class: com.ironsource.am
                @Override // java.lang.Runnable
                public final void run() {
                    C3710se.a.a(sdkConfig, interfaceC3556je);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(C3455de sdkConfig, InterfaceC3556je listener) {
            Intrinsics.checkNotNullParameter(sdkConfig, "$sdkConfig");
            Intrinsics.checkNotNullParameter(listener, "$listener");
            C3710se.f39444a.a(sdkConfig, listener);
        }

        @Override // com.ironsource.InterfaceC3556je
        public void a(@NotNull final C3489fe error) {
            Intrinsics.checkNotNullParameter(error, "error");
            C3761ve c3761ve = C3710se.f39445b;
            final InterfaceC3556je interfaceC3556je = this.f39446a;
            c3761ve.d(new Runnable() { // from class: com.ironsource.bm
                @Override // java.lang.Runnable
                public final void run() {
                    C3710se.a.a(interfaceC3556je, error);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(InterfaceC3556je listener, C3489fe error) {
            Intrinsics.checkNotNullParameter(listener, "$listener");
            Intrinsics.checkNotNullParameter(error, "$error");
            listener.a(error);
        }
    }

    private C3710se() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Context context, C3590le initRequest, InterfaceC3556je listener) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(initRequest, "$initRequest");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        new U9().a(EnumC3573ke.LEVEL_PLAY_INIT);
        f39444a.a(context, initRequest, listener, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Context context, C3590le initRequest, InterfaceC3556je listener) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(initRequest, "$initRequest");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        com.ironsource.mediationsdk.r rVarM = com.ironsource.mediationsdk.r.m();
        String strD = initRequest.d();
        IronSource.a[] aVarArr = (IronSource.a[]) initRequest.e().toArray(new IronSource.a[0]);
        List<IronSource.a> validAdUnitsList = rVarM.a(context, strD, false, (IronSource.a[]) Arrays.copyOf(aVarArr, aVarArr.length));
        Intrinsics.checkNotNullExpressionValue(validAdUnitsList, "validAdUnitsList");
        initRequest.a(validAdUnitsList);
        new U9().a(EnumC3573ke.EXTERNAL_MEDIATION_INIT);
        f39444a.a(context, initRequest, listener, true);
    }

    public final void c(@NotNull final Context context, @NotNull final C3590le initRequest, @NotNull final InterfaceC3556je listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initRequest, "initRequest");
        Intrinsics.checkNotNullParameter(listener, "listener");
        f39445b.c(new Runnable() { // from class: com.ironsource.wl
            @Override // java.lang.Runnable
            public final void run() {
                C3710se.d(context, initRequest, listener);
            }
        });
    }

    @Override // com.ironsource.Ac
    public void onInitFailed(@NotNull final IronSourceError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        f39445b.a(new Runnable() { // from class: com.ironsource.tl
            @Override // java.lang.Runnable
            public final void run() {
                C3710se.a(error);
            }
        });
    }

    public final void a(@NotNull final Context context, @NotNull final C3590le initRequest, @NotNull final InterfaceC3556je listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initRequest, "initRequest");
        Intrinsics.checkNotNullParameter(listener, "listener");
        f39445b.c(new Runnable() { // from class: com.ironsource.zl
            @Override // java.lang.Runnable
            public final void run() {
                C3710se.b(context, initRequest, listener);
            }
        });
    }

    private final void a(Context context, C3590le c3590le, final InterfaceC3556je interfaceC3556je, boolean z10) {
        String strF = c3590le.f();
        if (strF != null && strF.length() > 0) {
            com.ironsource.mediationsdk.r.m().o(c3590le.f());
        } else {
            c3590le = new C3590le(c3590le.d(), com.ironsource.mediationsdk.r.m().o(), kotlin.collections.b0.toMutableList((Collection) c3590le.e()));
        }
        com.ironsource.mediationsdk.r rVarM = com.ironsource.mediationsdk.r.m();
        String strD = c3590le.d();
        IronSource.a[] aVarArr = (IronSource.a[]) c3590le.e().toArray(new IronSource.a[0]);
        final IronSourceError ironSourceErrorA = rVarM.a(context, strD, z10, this, (IronSource.a[]) Arrays.copyOf(aVarArr, aVarArr.length));
        if (ironSourceErrorA != null && ironSourceErrorA.getErrorCode() != 2020) {
            if (ironSourceErrorA.getErrorCode() == 2040) {
                Ee eeH = com.ironsource.mediationsdk.r.m().h();
                if (eeH != null) {
                    a(new C3455de(new C3607me(eeH)), interfaceC3556je);
                    return;
                }
            } else if (ironSourceErrorA.getErrorCode() == 2030) {
                C3693re.f38858a.e();
                return;
            }
            f39445b.d(new Runnable() { // from class: com.ironsource.vl
                @Override // java.lang.Runnable
                public final void run() {
                    C3710se.a(interfaceC3556je, ironSourceErrorA);
                }
            });
            return;
        }
        C3693re.f38858a.a(context, c3590le, new a(interfaceC3556je));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Ee serverResponse) {
        Intrinsics.checkNotNullParameter(serverResponse, "$serverResponse");
        C3693re.f38858a.a(new C3607me(serverResponse));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(InterfaceC3556je listener, IronSourceError error) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullExpressionValue(error, "error");
        listener.a(new C3489fe(error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(final C3455de c3455de, final InterfaceC3556je interfaceC3556je) {
        if (!com.ironsource.mediationsdk.r.m().a(false, c3455de.d())) {
            f39445b.d(new Runnable() { // from class: com.ironsource.xl
                @Override // java.lang.Runnable
                public final void run() {
                    C3710se.a(interfaceC3556je);
                }
            });
        } else {
            f39445b.d(new Runnable() { // from class: com.ironsource.yl
                @Override // java.lang.Runnable
                public final void run() {
                    C3710se.a(interfaceC3556je, c3455de);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(InterfaceC3556je listener) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        listener.a(new C3489fe(IronSourceError.ERROR_LEGACY_INIT_POST_FAILED, "An unknown error has occurred"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(InterfaceC3556je listener, C3455de sdkInitResponse) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullParameter(sdkInitResponse, "$sdkInitResponse");
        listener.a(sdkInitResponse);
    }

    @Override // com.ironsource.Ac
    public void a(@NotNull final Ee serverResponse) {
        Intrinsics.checkNotNullParameter(serverResponse, "serverResponse");
        f39445b.a(new Runnable() { // from class: com.ironsource.ul
            @Override // java.lang.Runnable
            public final void run() {
                C3710se.b(serverResponse);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(IronSourceError error) {
        Intrinsics.checkNotNullParameter(error, "$error");
        C3693re.f38858a.b(new C3489fe(error));
    }
}
