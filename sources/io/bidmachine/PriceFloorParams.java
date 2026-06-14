package io.bidmachine;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public final class PriceFloorParams implements b9.j {
    private final Map<String, Double> priceFloorsMap = new HashMap();

    @NonNull
    Map<String, Double> getPriceFloors() {
        return this.priceFloorsMap;
    }

    @Override // b9.j
    public PriceFloorParams addPriceFloor(double d10) {
        addPriceFloor(UUID.randomUUID().toString(), d10);
        return this;
    }

    @Override // b9.j
    public PriceFloorParams addPriceFloor(@NonNull String str, double d10) {
        this.priceFloorsMap.put(str, Double.valueOf(d10));
        return this;
    }
}
