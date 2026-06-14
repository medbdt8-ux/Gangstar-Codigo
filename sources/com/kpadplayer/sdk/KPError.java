package com.kpadplayer.sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class KPError extends Exception {
    public static final int BID_CLOSED = 10417;
    public static final int BID_EXPIRED = 10416;
    public static final int BID_WIN_NOT_CONFIRMED = 10415;

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int GENERAL_ERROR = 100;
    public static final int INSTANCE_ALREADY_LOADING = 10415;
    public static final int LOAD_ERROR = 10400;
    public static final int LOAD_FAILED_BAD_RESPONSE = 10403;
    public static final int LOAD_FAILED_WEB_VIEW_INIT = 10405;
    public static final int NETWORK_ERROR = 101;
    public static final int NEWER_LOAD_REQUEST = 10414;
    public static final int NO_FILL = 10404;
    public static final int SDK_INIT_ERROR_CODE = 1000;
    public static final int SDK_INIT_PARSING_ERROR_CODE = 1001;
    public static final int SHOW_ERROR = 10500;
    private final int code;

    @NotNull
    private final String message;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public enum Type {
        general("General error", 100),
        network("Network error", 101),
        loadFailed("Load failed", KPError.LOAD_ERROR),
        loadFailedBadResponse("Load failed", KPError.LOAD_FAILED_BAD_RESPONSE),
        loadFailedWebViewInit("Failed to init WebView", KPError.LOAD_FAILED_WEB_VIEW_INIT),
        noOffer("No offers", KPError.NO_FILL),
        showFailed("Show failed", KPError.SHOW_ERROR),
        newerLoadRequest("A newer load request is processed", KPError.NEWER_LOAD_REQUEST),
        instanceAlreadyLoading("Instance already loading", 10415);

        private int code;

        @NotNull
        private String message;

        Type(String str, int i10) {
            this.message = str;
            this.code = i10;
        }

        public final int getCode() {
            return this.code;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public final void setCode(int i10) {
            this.code = i10;
        }

        public final void setMessage(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.message = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KPError(int i10, @NotNull String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i10;
        this.message = message;
    }

    public final int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "code::" + this.code + " message::" + getMessage();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KPError(@NotNull Type errorType) {
        this(errorType.getCode(), errorType.getMessage());
        Intrinsics.checkNotNullParameter(errorType, "errorType");
    }
}
