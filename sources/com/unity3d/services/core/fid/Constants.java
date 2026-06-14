package com.unity3d.services.core.fid;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class Constants {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String FID_CLASS = "com.google.firebase.analytics.FirebaseAnalytics";

    @NotNull
    public static final String GET_APP_INSTANCE_ID = "getAppInstanceId";

    @NotNull
    public static final String GET_INSTANCE = "getInstance";

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final String getClassName() {
            return Constants.FID_CLASS;
        }

        private Companion() {
        }
    }
}
