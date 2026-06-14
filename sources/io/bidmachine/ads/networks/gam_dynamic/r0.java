package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Struct;

/* JADX INFO: loaded from: classes9.dex */
public interface r0 {
    @Nullable
    Struct getExt(@NonNull Context context);

    @NonNull
    String getNetworkKey();

    @NonNull
    String getNetworkName();
}
