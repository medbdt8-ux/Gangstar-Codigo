package com.facebook.login;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public enum CodeChallengeMethod {
    S256("S256"),
    PLAIN("plain");

    CodeChallengeMethod(String str) {
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static CodeChallengeMethod[] valuesCustom() {
        CodeChallengeMethod[] codeChallengeMethodArrValuesCustom = values();
        return (CodeChallengeMethod[]) Arrays.copyOf(codeChallengeMethodArrValuesCustom, codeChallengeMethodArrValuesCustom.length);
    }

    /* synthetic */ CodeChallengeMethod(String str, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? "S256" : str);
    }
}
