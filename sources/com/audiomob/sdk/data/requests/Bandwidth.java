package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class Bandwidth {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Bandwidth[] $VALUES;
    public static final Bandwidth WIFI = new Bandwidth("WIFI", 0);

    @SerializedName("2G")
    public static final Bandwidth _2G = new Bandwidth("_2G", 1);

    @SerializedName("3G")
    public static final Bandwidth _3G = new Bandwidth("_3G", 2);

    @SerializedName("4G")
    public static final Bandwidth _4G = new Bandwidth("_4G", 3);

    @SerializedName("5G")
    public static final Bandwidth _5G = new Bandwidth("_5G", 4);

    private static final /* synthetic */ Bandwidth[] $values() {
        return new Bandwidth[]{WIFI, _2G, _3G, _4G, _5G};
    }

    static {
        Bandwidth[] bandwidthArr$values = $values();
        $VALUES = bandwidthArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bandwidthArr$values);
    }

    private Bandwidth(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static Bandwidth valueOf(String str) {
        return (Bandwidth) Enum.valueOf(Bandwidth.class, str);
    }

    public static Bandwidth[] values() {
        return (Bandwidth[]) $VALUES.clone();
    }
}
