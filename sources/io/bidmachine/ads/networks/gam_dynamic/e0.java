package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.Nullable;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: loaded from: classes9.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Waterfall.Result.EstimatedPrice f55675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f55676b;

    public e0(@Nullable Waterfall.Result.EstimatedPrice estimatedPrice, @Nullable String str) {
        this.f55675a = estimatedPrice;
        this.f55676b = str;
    }

    @Nullable
    public String getAdResponse() {
        return this.f55676b;
    }

    @Nullable
    public Waterfall.Result.EstimatedPrice getPrice() {
        return this.f55675a;
    }
}
