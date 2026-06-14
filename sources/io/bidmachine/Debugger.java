package io.bidmachine;

import android.content.Context;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.util.Utils;
import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class Debugger {

    @NotNull
    private static final String DIR_NAME = "features";

    @NotNull
    private static final String FILE_NAME = "DebugParameters.json";

    @NotNull
    private static final String PARAMETER_CONSENT = "consent";

    @NotNull
    private static final String PARAMETER_COPPA = "coppa";

    @NotNull
    private static final String PARAMETER_ENDPOINT = "endpoint";

    @NotNull
    private static final String PARAMETER_GDPR_STRING = "GDPRString";

    @NotNull
    private static final String PARAMETER_LOGGING_ENABLED = "loggingEnabled";

    @NotNull
    private static final String PARAMETER_SUBJECT_TO_GDPR = "subjectToGDPR";

    @NotNull
    private static final String PARAMETER_TEST_MODE = "testMode";

    @NotNull
    private static final String PARAMETER_US_PRIVACY_STRING = "usPrivacyString";

    @NotNull
    private static final String TAG = "Debugger";

    @NotNull
    public static final Debugger INSTANCE = new Debugger();

    @NotNull
    private static final AtomicBoolean LOGGING_LOCK = new AtomicBoolean(false);

    @NotNull
    private static final AtomicBoolean TEST_MODE_LOCK = new AtomicBoolean(false);

    private Debugger() {
    }

    private final void applyAndLockIfExists(AtomicBoolean atomicBoolean, JSONObject jSONObject, String str, oc.l lVar) {
        if (jSONObject.has(str)) {
            lVar.invoke(Boolean.valueOf(jSONObject.optBoolean(str)));
            atomicBoolean.set(true);
        }
    }

    public static final boolean isLoggingLock() {
        return LOGGING_LOCK.get();
    }

    public static /* synthetic */ void isLoggingLock$annotations() {
    }

    public static final boolean isTestModeLock() {
        return TEST_MODE_LOCK.get();
    }

    public static /* synthetic */ void isTestModeLock$annotations() {
    }

    public static final void setup(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File externalDirDirty = FileUtilsKt.getExternalDirDirty(context);
            if (externalDirDirty == null) {
                return;
            }
            File file = new File(externalDirDirty, "features/DebugParameters.json");
            if (file.exists()) {
                Log.d(TAG, "Debug file found");
                INSTANCE.setupFromJson$bidmachine_android_sdk_bh_3_5_0(FileUtilsKt.readSafely(file));
            }
        } catch (Throwable th) {
            Log.w(TAG, th);
        }
    }

    @VisibleForTesting
    public final void setupFromJson$bidmachine_android_sdk_bh_3_5_0(@Nullable String str) {
        if (str == null || kotlin.text.j.isBlank(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        AtomicBoolean atomicBoolean = LOGGING_LOCK;
        if (jSONObject.has(PARAMETER_LOGGING_ENABLED)) {
            BidMachine.setLoggingEnabled(jSONObject.optBoolean(PARAMETER_LOGGING_ENABLED));
            atomicBoolean.set(true);
        }
        AtomicBoolean atomicBoolean2 = TEST_MODE_LOCK;
        if (jSONObject.has(PARAMETER_TEST_MODE)) {
            BidMachine.setTestMode(jSONObject.optBoolean(PARAMETER_TEST_MODE));
            atomicBoolean2.set(true);
        }
        if (jSONObject.has("endpoint")) {
            String strOptString = jSONObject.optString("endpoint");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(PARAMETER_ENDPOINT)");
            String string = kotlin.text.j.trim(strOptString).toString();
            if (string.length() > 0 && Utils.isHttpUrl(string)) {
                BidMachine.setEndpoint(string);
            }
        }
        if (jSONObject.has(PARAMETER_COPPA)) {
            BidMachine.setCoppa(Boolean.valueOf(jSONObject.optBoolean(PARAMETER_COPPA)));
        }
        if (jSONObject.has(PARAMETER_US_PRIVACY_STRING)) {
            BidMachine.setUSPrivacyString(jSONObject.optString(PARAMETER_US_PRIVACY_STRING));
        }
        if (jSONObject.has(PARAMETER_SUBJECT_TO_GDPR)) {
            BidMachine.setSubjectToGDPR(Boolean.valueOf(jSONObject.optBoolean(PARAMETER_SUBJECT_TO_GDPR)));
        }
        if (jSONObject.has("consent")) {
            BidMachine.setConsentConfig(jSONObject.optBoolean("consent"), jSONObject.has(PARAMETER_GDPR_STRING) ? jSONObject.optString(PARAMETER_GDPR_STRING) : null);
        }
    }
}
