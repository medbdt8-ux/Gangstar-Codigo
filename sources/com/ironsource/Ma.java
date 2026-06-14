package com.ironsource;

import com.facebook.login.LoginLogger;
import com.ironsource.InterfaceC3604mb;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes7.dex */
public final class Ma {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(InterfaceC3604mb<LevelPlayAdInfo> interfaceC3604mb) {
        if (interfaceC3604mb instanceof InterfaceC3604mb.b) {
            return "success";
        }
        if (interfaceC3604mb instanceof InterfaceC3604mb.a) {
            return LoginLogger.EVENT_EXTRAS_FAILURE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
