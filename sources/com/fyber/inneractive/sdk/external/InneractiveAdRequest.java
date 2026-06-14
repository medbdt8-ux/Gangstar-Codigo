package com.fyber.inneractive.sdk.external;

import com.fyber.inneractive.sdk.config.s0;
import com.fyber.inneractive.sdk.flow.v0;

/* JADX INFO: loaded from: classes5.dex */
public class InneractiveAdRequest extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s0 f15513d;

    public InneractiveAdRequest(String str) {
        this.f15512c = str;
    }

    @Deprecated
    public boolean getMuteVideo() {
        return InneractiveAdManager.getMuteVideo();
    }

    public s0 getSelectedUnitConfig() {
        return this.f15513d;
    }

    public String getSpotId() {
        return this.f15512c;
    }

    @Deprecated
    public InneractiveUserConfig getUserParams() {
        return InneractiveAdManager.getUserParams();
    }

    @Deprecated
    public void setMuteVideo(boolean z10) {
        InneractiveAdManager.setMuteVideo(z10);
    }

    public void setSelectedUnitConfig(s0 s0Var) {
        this.f15513d = s0Var;
    }

    @Deprecated
    public void setUserParams(InneractiveUserConfig inneractiveUserConfig) {
        InneractiveAdManager.setUserParams(inneractiveUserConfig);
    }
}
