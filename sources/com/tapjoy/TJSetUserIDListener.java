package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public interface TJSetUserIDListener {
    default void onSetUserIDFailure(int i10, String str) {
    }

    default void onSetUserIDSuccess() {
    }

    @Deprecated
    default void onSetUserIDFailure(String str) {
    }
}
