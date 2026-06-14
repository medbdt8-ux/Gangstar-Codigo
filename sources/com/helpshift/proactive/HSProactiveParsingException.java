package com.helpshift.proactive;

import q4.z;

/* JADX INFO: loaded from: classes7.dex */
public class HSProactiveParsingException extends RuntimeException {
    public final String analyticsId;
    public final long deliveryTime;
    public final String notificationId;

    public HSProactiveParsingException(String str, Throwable th) {
        super(str, th);
        this.analyticsId = "";
        this.notificationId = "";
        this.deliveryTime = 0L;
    }

    public HSProactiveParsingException(String str, String str2, String str3, long j10, Throwable th) {
        super(str, th);
        this.analyticsId = str3;
        this.notificationId = str2;
        this.deliveryTime = j10;
    }

    public HSProactiveParsingException(String str, z zVar, Throwable th) {
        super(str, th);
        if (zVar == null) {
            this.analyticsId = "";
            this.notificationId = "";
            this.deliveryTime = 0L;
        } else {
            this.analyticsId = zVar.f81818b;
            this.notificationId = zVar.f81817a;
            this.deliveryTime = zVar.f81830n;
        }
    }
}
