package io.didomi.sdk.events;

import androidx.annotation.Keep;
import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class ErrorType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ErrorType[] $VALUES;
    public static final ErrorType NULL_PROPERTY = new ErrorType("NULL_PROPERTY", 0);
    public static final ErrorType CONFIG_FILE_ERROR = new ErrorType("CONFIG_FILE_ERROR", 1);
    public static final ErrorType INVALID_API_KEY = new ErrorType("INVALID_API_KEY", 2);
    public static final ErrorType INITIALIZATION_ERROR = new ErrorType("INITIALIZATION_ERROR", 3);
    public static final ErrorType WEB_SDK_ERROR = new ErrorType("WEB_SDK_ERROR", 4);
    public static final ErrorType ERROR_LOADING_UI_RESOURCE = new ErrorType("ERROR_LOADING_UI_RESOURCE", 5);

    private static final /* synthetic */ ErrorType[] $values() {
        return new ErrorType[]{NULL_PROPERTY, CONFIG_FILE_ERROR, INVALID_API_KEY, INITIALIZATION_ERROR, WEB_SDK_ERROR, ERROR_LOADING_UI_RESOURCE};
    }

    static {
        ErrorType[] errorTypeArr$values = $values();
        $VALUES = errorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr$values);
    }

    private ErrorType(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static ErrorType valueOf(String str) {
        return (ErrorType) Enum.valueOf(ErrorType.class, str);
    }

    public static ErrorType[] values() {
        return (ErrorType[]) $VALUES.clone();
    }
}
