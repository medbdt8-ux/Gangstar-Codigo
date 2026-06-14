package com.audiomob.sdk.data.enums;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import kc.a;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class StatusCode {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ StatusCode[] $VALUES;

    @NotNull
    public static final Companion Companion;
    private final int code;
    public static final StatusCode Ok = new StatusCode("Ok", 0, 200);
    public static final StatusCode Created = new StatusCode("Created", 1, 201);
    public static final StatusCode NoAdAvailable = new StatusCode("NoAdAvailable", 2, 204);
    public static final StatusCode InvalidRequest = new StatusCode("InvalidRequest", 3, 400);
    public static final StatusCode IncorrectApiKey = new StatusCode("IncorrectApiKey", 4, 401);
    public static final StatusCode NotFound = new StatusCode("NotFound", 5, 404);
    public static final StatusCode FrequencyReached = new StatusCode("FrequencyReached", 6, CommonGatewayClient.CODE_TOO_MANY_REQUESTS);
    public static final StatusCode ServerError = new StatusCode("ServerError", 7, 500);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @Nullable
        public final StatusCode fromCode(int i10) {
            for (StatusCode statusCode : StatusCode.values()) {
                if (statusCode.getCode() == i10) {
                    return statusCode;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ StatusCode[] $values() {
        return new StatusCode[]{Ok, Created, NoAdAvailable, InvalidRequest, IncorrectApiKey, NotFound, FrequencyReached, ServerError};
    }

    static {
        StatusCode[] statusCodeArr$values = $values();
        $VALUES = statusCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(statusCodeArr$values);
        Companion = new Companion(null);
    }

    private StatusCode(String str, int i10, int i11) {
        this.code = i11;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static StatusCode valueOf(String str) {
        return (StatusCode) Enum.valueOf(StatusCode.class, str);
    }

    public static StatusCode[] values() {
        return (StatusCode[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
