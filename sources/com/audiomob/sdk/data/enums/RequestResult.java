package com.audiomob.sdk.data.enums;

import com.facebook.internal.AnalyticsEvents;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class RequestResult {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ RequestResult[] $VALUES;
    public static final RequestResult Success = new RequestResult("Success", 0);
    public static final RequestResult NotAvailable = new RequestResult("NotAvailable", 1);
    public static final RequestResult FrequencyReached = new RequestResult("FrequencyReached", 2);
    public static final RequestResult IncorrectApiKey = new RequestResult("IncorrectApiKey", 3);
    public static final RequestResult Failed = new RequestResult(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED, 4);
    public static final RequestResult Unknown = new RequestResult(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, 5);
    public static final RequestResult Timeout = new RequestResult(AndroidInitializeBoldSDK.MSG_TIMEOUT, 6);
    public static final RequestResult InvalidBody = new RequestResult("InvalidBody", 7);
    public static final RequestResult JsonDecodeFailed = new RequestResult("JsonDecodeFailed", 8);
    public static final RequestResult NotFound = new RequestResult("NotFound", 9);

    private static final /* synthetic */ RequestResult[] $values() {
        return new RequestResult[]{Success, NotAvailable, FrequencyReached, IncorrectApiKey, Failed, Unknown, Timeout, InvalidBody, JsonDecodeFailed, NotFound};
    }

    static {
        RequestResult[] requestResultArr$values = $values();
        $VALUES = requestResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(requestResultArr$values);
    }

    private RequestResult(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static RequestResult valueOf(String str) {
        return (RequestResult) Enum.valueOf(RequestResult.class, str);
    }

    public static RequestResult[] values() {
        return (RequestResult[]) $VALUES.clone();
    }
}
