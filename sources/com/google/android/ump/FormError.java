package com.google.android.ump;

import androidx.annotation.RecentlyNonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class FormError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25934b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
        public static final int INTERNAL_ERROR = 1;
        public static final int INTERNET_ERROR = 2;
        public static final int INVALID_OPERATION = 3;
        public static final int TIME_OUT = 4;
    }

    public FormError(int i10, @RecentlyNonNull String str) {
        this.f25933a = i10;
        this.f25934b = str;
    }

    public int getErrorCode() {
        return this.f25933a;
    }

    @RecentlyNonNull
    public String getMessage() {
        return this.f25934b;
    }
}
