package io.bidmachine.util.network;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public enum Method {
    Get("GET"),
    Post("POST"),
    Head("HEAD");


    @NotNull
    private final String networkName;

    Method(String str) {
        this.networkName = str;
    }

    @NotNull
    public final String getNetworkName() {
        return this.networkName;
    }
}
