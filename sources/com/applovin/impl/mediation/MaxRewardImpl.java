package com.applovin.impl.mediation;

import androidx.annotation.NonNull;
import com.applovin.mediation.MaxReward;

/* JADX INFO: loaded from: classes3.dex */
public class MaxRewardImpl implements MaxReward {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7928b;

    private MaxRewardImpl(int i10, String str) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Reward amount must be greater than or equal to 0");
        }
        this.f7927a = str;
        this.f7928b = i10;
    }

    public static MaxReward create(int i10, String str) {
        return new MaxRewardImpl(i10, str);
    }

    public static MaxReward createDefault() {
        return create(0, "");
    }

    @Override // com.applovin.mediation.MaxReward
    public final int getAmount() {
        return this.f7928b;
    }

    @Override // com.applovin.mediation.MaxReward
    public final String getLabel() {
        return this.f7927a;
    }

    @NonNull
    public String toString() {
        return "MaxReward{amount=" + this.f7928b + ", label=" + this.f7927a + "}";
    }
}
