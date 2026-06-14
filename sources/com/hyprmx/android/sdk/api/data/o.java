package com.hyprmx.android.sdk.api.data;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class o {
    public static /* synthetic */ int a(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("Date")) {
            return 1;
        }
        if (str.equals("SingleSelectSet")) {
            return 2;
        }
        if (str.equals("NaturalNumber")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant com.hyprmx.android.sdk.api.data.RequiredInformation.Type.".concat(str));
    }
}
