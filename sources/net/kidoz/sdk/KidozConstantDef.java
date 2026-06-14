package net.kidoz.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class KidozConstantDef {

    @NotNull
    public static final String OM_PARTNER_NAME = "kidoznet";

    @NotNull
    public static final String SDK_VERSION = "10.1.2";

    @NotNull
    public static final KidozConstantDef INSTANCE = new KidozConstantDef();

    @NotNull
    private static String EXTENSION_VERSION = "none";

    @NotNull
    private static String EXTENSION_TYPE = "none";

    private KidozConstantDef() {
    }

    @NotNull
    public final String getEXTENSION_TYPE() {
        return EXTENSION_TYPE;
    }

    @NotNull
    public final String getEXTENSION_VERSION() {
        return EXTENSION_VERSION;
    }

    public final void setEXTENSION_TYPE(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        EXTENSION_TYPE = str;
    }

    public final void setEXTENSION_VERSION(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        EXTENSION_VERSION = str;
    }
}
