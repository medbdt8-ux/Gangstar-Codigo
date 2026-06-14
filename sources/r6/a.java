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
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f82154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Version f82155b;

    public a(int i10, @NonNull Version version) {
        this.f82154a = i10;
        this.f82155b = version;
    }

    @Override // r6.b
    @Nullable
    public abstract /* synthetic */ InternalGAMAd createAd(@NonNull j jVar, @NonNull AdsFormat adsFormat, @NonNull s sVar);

    @Override // r6.b
    public int getMinDeviceApiVersion() {
        return this.f82154a;
    }

    @Override // r6.b
    @Nullable
    public abstract /* synthetic */ Version getVersion() throws Throwable;

    @Override // r6.b
    @NonNull
    public Version getVersionForWhichCompiled() {
        return this.f82155b;
    }

    @Override // r6.b
    public abstract /* synthetic */ void initialize(@NonNull Context context) throws Throwable;

    @Override // r6.b
    public abstract /* synthetic */ boolean isGAMPresent(@NonNull Context context);
}
