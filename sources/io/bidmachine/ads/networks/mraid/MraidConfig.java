package io.bidmachine.ads.networks.mraid;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.NetworkConfig;

/* JADX INFO: loaded from: classes9.dex */
public class MraidConfig extends NetworkConfig {
    public MraidConfig() {
        super(CampaignEx.JSON_KEY_MRAID, null);
    }

    @Override // io.bidmachine.NetworkConfig
    protected NetworkAdapter createNetworkAdapter() {
        return new MraidAdapter();
    }
}
