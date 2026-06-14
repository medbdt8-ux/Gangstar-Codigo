package r6;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.ads.networks.gam.j;
import io.bidmachine.ads.networks.gam.s;
import io.bidmachine.utils.version.Version;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    @Nullable
    InternalGAMAd createAd(@NonNull j jVar, @NonNull AdsFormat adsFormat, @NonNull s sVar);

    int getMinDeviceApiVersion();

    @Nullable
    Version getVersion() throws Throwable;

    @NonNull
    Version getVersionForWhichCompiled();

    void initialize(@NonNull Context context) throws Throwable;

    boolean isGAMPresent(@NonNull Context context);
}
