package com.audiomob.sdk.services.openmeasurement.util;

import android.content.Context;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class JsSdkFactory {

    @NotNull
    private static final String FILE_NAME = "omsdk/omsdk-v1.js";

    @NotNull
    public static final JsSdkFactory INSTANCE = new JsSdkFactory();

    private JsSdkFactory() {
    }

    @NotNull
    public final String getJsSdk(@NotNull Context context, @NotNull IAMDebug amDebug) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        try {
            InputStream inputStreamOpen = context.getAssets().open(FILE_NAME);
            try {
                byte[] bArr = new byte[inputStreamOpen.available()];
                int i10 = inputStreamOpen.read(bArr);
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                String str = new String(bArr, 0, i10, UTF_8);
                CloseableKt.closeFinally(inputStreamOpen, null);
                return str;
            } finally {
            }
        } catch (IOException e10) {
            amDebug.log("Audiomob OpenMeasurement, Failed to load OM SDK JS.");
            throw e10;
        }
    }
}
