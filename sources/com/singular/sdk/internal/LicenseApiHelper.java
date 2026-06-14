package com.singular.sdk.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
public class LicenseApiHelper {
    public static final String LICENSING_EVENT_NAME = "__LicensingStatus";
    private static final SingularLog logger = SingularLog.getLogger(LicenseApiHelper.class.getSimpleName());

    static abstract class LicenseResultHandler {
        LicenseResultHandler() {
        }

        public abstract void handle(int i10, String str, String str2);
    }

    public static void checkLicense(Context context, LicenseResultHandler licenseResultHandler) {
        try {
            new LicenseChecker(context, licenseResultHandler).checkAccess();
        } catch (Throwable th) {
            logger.error("Error occurred while trying to run license check", th);
        }
    }
}
