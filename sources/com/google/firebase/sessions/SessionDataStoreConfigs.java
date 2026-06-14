package com.google.firebase.sessions;

import android.util.Base64;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionDataStoreConfigs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SessionDataStoreConfigs f30229a = new SessionDataStoreConfigs();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f30230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f30231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f30232d;

    static {
        String strEncodeToString = Base64.encodeToString(j.encodeToByteArray(ProcessDetailsProvider.f30228a.getProcessName$com_google_firebase_firebase_sessions()), 10);
        f30230b = strEncodeToString;
        f30231c = "firebase_session_" + strEncodeToString + "_data";
        f30232d = "firebase_session_" + strEncodeToString + "_settings";
    }

    private SessionDataStoreConfigs() {
    }

    @NotNull
    public final String getSESSIONS_CONFIG_NAME() {
        return f30231c;
    }

    @NotNull
    public final String getSETTINGS_CONFIG_NAME() {
        return f30232d;
    }
}
