package com.tapjoy;

import android.content.SharedPreferences;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class TJPreferencesMigration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TJKeyValueStorage f53073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f53074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f53075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f53076d;

    public TJPreferencesMigration(@NotNull TJKeyValueStorage tjKeyValueStorage, @NotNull SharedPreferences migratingPreferences, @NotNull Map<String, String> migratingKeysMapping, @NotNull List<String> listOfDoubles) {
        Intrinsics.checkNotNullParameter(tjKeyValueStorage, "tjKeyValueStorage");
        Intrinsics.checkNotNullParameter(migratingPreferences, "migratingPreferences");
        Intrinsics.checkNotNullParameter(migratingKeysMapping, "migratingKeysMapping");
        Intrinsics.checkNotNullParameter(listOfDoubles, "listOfDoubles");
        this.f53073a = tjKeyValueStorage;
        this.f53074b = migratingPreferences;
        this.f53075c = migratingKeysMapping;
        this.f53076d = listOfDoubles;
    }

    public final void a(String str, Object obj) {
        if (this.f53074b.contains(str)) {
            Object objValueOf = obj instanceof Boolean ? Boolean.valueOf(this.f53074b.getBoolean(str, false)) : obj instanceof Float ? Float.valueOf(this.f53074b.getFloat(str, 0.0f)) : obj instanceof Integer ? Integer.valueOf(this.f53074b.getInt(str, 0)) : obj instanceof Long ? Long.valueOf(this.f53074b.getLong(str, 0L)) : obj instanceof String ? this.f53074b.getString(str, null) : null;
            String str2 = (String) this.f53075c.get(str);
            if (str2 == null) {
                str2 = str;
            }
            if (objValueOf != null) {
                try {
                    if (this.f53076d.contains(str)) {
                        this.f53073a.setValue(str2, Double.valueOf(Double.parseDouble(objValueOf.toString())));
                    } else {
                        this.f53073a.setValue(str2, objValueOf);
                    }
                } catch (IllegalArgumentException unused) {
                    TapjoyLog.d("Failed to migrate key: " + str);
                }
            }
            this.f53074b.edit().remove(str).apply();
        }
    }

    public final void migrateAllKeysIfExists() {
        Map<String, ?> all = this.f53074b.getAll();
        if (all != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                if (this.f53075c.containsKey(entry.getKey())) {
                    String key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    a(key, entry.getValue());
                }
            }
        }
    }
}
