package com.vungle.ads.internal.downloader;

import android.util.Base64;
import androidx.annotation.WorkerThread;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final b INSTANCE = new b();

    private b() {
    }

    private final boolean writePrivacyFileFromString(File file) {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            byte[] bArrDecode = Base64.decode(com.vungle.ads.internal.b.LO_PRIVACY_ICON_STRING, 0);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArrDecode);
                m mVar = m.f77947a;
                CloseableKt.closeFinally(fileOutputStream, null);
                objM8231constructorimpl = Result.m8231constructorimpl(Boolean.TRUE);
            } finally {
            }
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m8236isFailureimpl(objM8231constructorimpl)) {
            objM8231constructorimpl = bool;
        }
        return ((Boolean) objM8231constructorimpl).booleanValue();
    }

    @WorkerThread
    @Nullable
    public final File injectPrivacyIcon(@NotNull File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        File file = new File(dir, com.vungle.ads.internal.b.PRIVACY_ICON_FILE_NAME);
        if (file.exists() || writePrivacyFileFromString(file)) {
            return file;
        }
        return null;
    }
}
