package io.bidmachine.ads.networks.gam_dynamic;

import android.app.Activity;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.ContextProvider;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.utils.BMError;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
abstract class l extends aa.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final o f55715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected k0 f55716b;

    protected l(o oVar) {
        this.f55715a = oVar;
    }

    protected abstract l0 a();

    @Override // aa.b
    @Nullable
    public Map<String, Object> getCustomParams() {
        k0 k0Var = this.f55716b;
        if (k0Var != null) {
            return k0Var.getCustomParamsMap();
        }
        return null;
    }

    @Override // aa.b
    @CallSuper
    public void onDestroy() {
        k0 k0Var = this.f55716b;
        if (k0Var != null) {
            k0Var.destroy();
            this.f55716b = null;
        }
    }

    @Override // aa.b
    public void onShown() {
        super.onShown();
        k0 k0Var = this.f55716b;
        if (k0Var != null) {
            k0Var.onAdShown();
        }
    }

    @Override // aa.h
    public void show(@NonNull ContextProvider contextProvider, @NonNull aa.i iVar, @Nullable RendererConfiguration rendererConfiguration) throws Throwable {
        Activity activity = contextProvider.getActivity();
        if (activity == null) {
            iVar.onAdShowFailed(BMError.internal("Activity is null"));
            return;
        }
        k0 k0Var = this.f55716b;
        if (k0Var == null) {
            iVar.onAdShowFailed(BMError.internal("Fullscreen object is null"));
            return;
        }
        if (k0Var.k()) {
            iVar.onAdShowFailed(BMError.internal("Fullscreen object is expired"));
            return;
        }
        if (!this.f55716b.l()) {
            iVar.onAdShowFailed(BMError.internal("Fullscreen object not loaded"));
            return;
        }
        l0 l0VarA = a();
        if (l0VarA == null) {
            iVar.onAdShowFailed(BMError.internal("Fullscreen listener is null"));
        } else {
            this.f55716b.show(activity, l0VarA);
        }
    }
}
