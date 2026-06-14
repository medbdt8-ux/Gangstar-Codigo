package io.bidmachine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.openrtb.Response;
import io.bidmachine.ApiRequest;
import io.bidmachine.core.Logger;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.utils.BMError;
import io.bidmachine.z4;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea.b f63517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f63518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f63519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f63520d;

    interface a {
        void onCancel();

        void onFail(@Nullable BMError bMError);

        void onSuccess(@NonNull t tVar);
    }

    static class b implements NetworkRequest.b, NetworkRequest.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f63521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f63522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AdRequestParameters f63523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final NetworkAdUnitManager f63524d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final WeakReference f63525e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AtomicBoolean f63526f = new AtomicBoolean(false);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final AtomicBoolean f63527g = new AtomicBoolean(false);

        class a implements z4.a {
            a() {
            }

            @Override // io.bidmachine.z4.a
            public void onFail(@NonNull BMError bMError) {
                b.this.f63524d.notifyNetworkAuctionResult(null);
                b.this.f63524d.notifyNetworkClearAuction();
                b.this.h(bMError);
            }

            @Override // io.bidmachine.z4.a
            public void onSuccess(@NonNull t tVar) {
                boolean zE = b.this.e();
                tVar.setStatus(zE ? AdResponseStatus.Idle : AdResponseStatus.Busy);
                AdResponseManager.get().o(tVar);
                if (zE) {
                    tVar.F();
                } else {
                    b.this.f63524d.notifyNetworkAuctionResult(tVar.getWinnerNetworkAdUnit());
                    b.this.i(tVar);
                }
            }
        }

        public b(@NonNull String str, @NonNull String str2, @NonNull AdRequestParameters adRequestParameters, @NonNull NetworkAdUnitManager networkAdUnitManager, @NonNull a aVar) {
            this.f63521a = str;
            this.f63522b = str2;
            this.f63523c = adRequestParameters;
            this.f63524d = networkAdUnitManager;
            this.f63525e = new WeakReference(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean e() {
            return this.f63527g.get() || this.f63526f.get() || this.f63525e.get() == null;
        }

        private a f() {
            if (e()) {
                return null;
            }
            this.f63526f.set(true);
            return (a) this.f63525e.get();
        }

        private void g() {
            a aVarF = f();
            if (aVarF != null) {
                aVarF.onCancel();
            }
            clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(BMError bMError) {
            a aVarF = f();
            if (aVarF != null) {
                aVarF.onFail(bMError);
            }
            clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(t tVar) {
            a aVarF = f();
            if (aVarF != null) {
                aVarF.onSuccess(tVar);
            } else {
                tVar.setStatus(AdResponseStatus.Idle);
            }
            clear();
        }

        public void clear() {
            this.f63527g.set(true);
            this.f63525e.clear();
        }

        @Override // io.bidmachine.core.NetworkRequest.c
        public void onCanceled() {
            NetworkRequestManager.get().remove(this.f63521a);
            this.f63524d.notifyNetworkClearAuction();
            g();
        }

        @Override // io.bidmachine.core.NetworkRequest.b
        public void onFail(@Nullable BMError bMError) {
            NetworkRequestManager.get().remove(this.f63521a);
            this.f63524d.notifyNetworkAuctionResult(null);
            this.f63524d.notifyNetworkClearAuction();
            t tVarL = AdResponseManager.get().l(this.f63523c);
            if (tVarL != null) {
                i(tVarL);
            } else {
                h(bMError);
            }
        }

        @Override // io.bidmachine.core.NetworkRequest.b
        public void onSuccess(@Nullable Response response) {
            NetworkRequestManager.get().remove(this.f63521a);
            UrlProvider.setAuctionUrlFromSuccessRequest(this.f63522b);
            z4.a(this.f63523c, this.f63524d, response, new a());
        }
    }

    public r0() {
        this(UUID.randomUUID().toString());
    }

    public void cancel() {
        Logger.d(this.f63517a, "cancel");
        this.f63519c = null;
        b bVar = this.f63520d;
        if (bVar != null) {
            bVar.clear();
            this.f63520d = null;
        }
    }

    public void load(@NonNull AdRequestParameters adRequestParameters, @NonNull NetworkAdUnitManager networkAdUnitManager, @NonNull ApiRequest.Builder<?, Response> builder, @NonNull a aVar) {
        Logger.d(this.f63517a, "load");
        b bVar = this.f63520d;
        if (bVar != null) {
            bVar.clear();
        }
        this.f63519c = aVar;
        b bVar2 = new b(this.f63518b, builder.getUrl(), adRequestParameters, networkAdUnitManager, aVar);
        this.f63520d = bVar2;
        builder.setCallback(bVar2);
        builder.setCancelCallback(this.f63520d);
        NetworkRequestManager.get().add(this.f63518b, builder.request());
    }

    public r0(@NonNull String str) {
        this.f63517a = new ea.b("AdResponseLoader");
        this.f63518b = str;
    }
}
