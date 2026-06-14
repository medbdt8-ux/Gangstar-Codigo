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
public interface b {
    @Nullable
    InternalAd createAd(@NonNull r0 r0Var, @NonNull t0 t0Var, @NonNull AdsFormat adsFormat, @NonNull Waterfall.Configuration.AdUnit adUnit, @NonNull d0 d0Var);

    int getMinDeviceApiVersion();

    @Nullable
    Version getVersion() throws Throwable;

    @NonNull
    Version getVersionForWhichCompiled();

    void initialize(@NonNull Context context) throws Throwable;

    boolean isGAMPresent(@NonNull Context context);
}
