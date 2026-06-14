package com.fyber.inneractive.sdk.config;

import androidx.exifinterface.media.ExifInterface;
import com.kpadplayer.general.utils.ConstantDef;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes5.dex */
public enum w0 {
    NO_CLICK("0"),
    CTA_BUTTON("1"),
    COMPANION("2"),
    VIDEO(ExifInterface.GPS_MEASUREMENT_3D),
    APP_INFO(ConstantDef.SDK_CONTENT_VERSION),
    STORE_PROMO(CampaignEx.CLICKMODE_ON);

    String value;

    w0(String str) {
        this.value = str;
    }

    public final String a() {
        return this.value;
    }
}
