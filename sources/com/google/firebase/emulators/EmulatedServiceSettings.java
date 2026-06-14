package com.google.firebase.emulators;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public final class EmulatedServiceSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29628b;

    public EmulatedServiceSettings(@NonNull String str, int i10) {
        this.f29627a = str;
        this.f29628b = i10;
    }

    public String getHost() {
        return this.f29627a;
    }

    public int getPort() {
        return this.f29628b;
    }
}
