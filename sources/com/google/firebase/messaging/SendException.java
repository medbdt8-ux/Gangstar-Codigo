package com.google.firebase.messaging;

import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class SendException extends Exception {
    private final int errorCode;

    SendException(String str) {
        super(str);
        this.errorCode = a(str);
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        lowerCase.hashCode();
        switch (lowerCase) {
        }
        return 0;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
