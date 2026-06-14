package com.unity3d.ads.core.domain.events;

import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import gatewayprotocol.v1.TransactionEventRequestOuterClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface GetTransactionData {
    @NotNull
    TransactionEventRequestOuterClass.TransactionData invoke(@NotNull PurchaseBridge purchaseBridge, @NotNull String str);
}
