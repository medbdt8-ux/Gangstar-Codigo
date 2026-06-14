package v6;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.InternalAd;
import io.bidmachine.ads.networks.gam_dynamic.d0;
import io.bidmachine.ads.networks.gam_dynamic.r0;
import io.bidmachine.ads.networks.gam_dynamic.t0;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.version.Version;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f82861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Version f82862b;

    public a(int i10, @NonNull Version version) {
        this.f82861a = i10;
        this.f82862b = version;
    }

    @Override // v6.b
    @Nullable
    public abstract /* synthetic */ InternalAd createAd(@NonNull r0 r0Var, @NonNull t0 t0Var, @NonNull AdsFormat adsFormat, @NonNull Waterfall.Configuration.AdUnit adUnit, @NonNull d0 d0Var);

    @Override // v6.b
    public int getMinDeviceApiVersion() {
        return this.f82861a;
    }

    @Override // v6.b
    @Nullable
    public abstract /* synthetic */ Version getVersion() throws Throwable;

    @Override // v6.b
    @NonNull
    public Version getVersionForWhichCompiled() {
        return this.f82862b;
    }

    @Override // v6.b
    public abstract /* synthetic */ void initialize(@NonNull Context context) throws Throwable;

    @Override // v6.b
    public abstract /* synthetic */ boolean isGAMPresent(@NonNull Context context);
}
