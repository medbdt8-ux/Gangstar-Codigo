package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Struct;

/* JADX INFO: loaded from: classes9.dex */
public abstract class s0 implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f55732b;

    public s0(@NonNull String str, @NonNull String str2) {
        this.f55731a = str;
        this.f55732b = str2;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.r0
    @Nullable
    public abstract /* synthetic */ Struct getExt(@NonNull Context context);

    @Override // io.bidmachine.ads.networks.gam_dynamic.r0
    @NonNull
    public String getNetworkKey() {
        return this.f55731a;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.r0
    @NonNull
    public String getNetworkName() {
        return this.f55732b;
    }
}
