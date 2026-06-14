package com.kpadplayer.sdk.omid;

import com.kpadplayer.general.utils.KPLogger;

/* JADX INFO: loaded from: classes7.dex */
public class OMSessionAdapterNoopImpl implements OMSessionAdapter {
    public static final String TAG = "OMSessionAdapterNoopImpl";

    @Override // com.kpadplayer.sdk.omid.OMSessionAdapter
    public void finish() {
        KPLogger.d(TAG, "OMSDK implementation: OMSessionAdapter.finish(), ignored. Session init failed.");
    }

    @Override // com.kpadplayer.sdk.omid.OMSessionAdapter
    public void start() {
        KPLogger.d(TAG, "OMSDK implementation: OMSessionAdapter.start(), ignored. Session init failed.");
    }
}
