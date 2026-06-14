package com.android.billingclient.api;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f6135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BillingResult f6136b;

    public zzcw(BillingResult billingResult, @Nullable List list) {
        this.f6135a = list;
        this.f6136b = billingResult;
    }

    public final BillingResult zza() {
        return this.f6136b;
    }

    @Nullable
    public final List zzb() {
        return this.f6135a;
    }
}
