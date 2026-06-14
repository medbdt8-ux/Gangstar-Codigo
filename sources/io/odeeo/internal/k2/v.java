package io.odeeo.internal.k2;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final v f72923a = new v();

    public final void deleteAllWithPrefix(@NotNull SharedPreferences preferences, @NotNull SharedPreferences.Editor editor, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        try {
            Map<String, ?> all = preferences.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "preferences.all");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "it.key");
                if (kotlin.text.j.contains$default((CharSequence) key, (CharSequence) prefix, false, 2, (Object) null)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                editor.remove((String) ((Map.Entry) it.next()).getKey());
            }
        } catch (Exception unused) {
            io.odeeo.internal.w1.b.f76269a.w(Intrinsics.stringPlus("deleteAllWithPrefix: failed to delete keys with prefix ", prefix));
        }
    }

    @Nullable
    public final SharedPreferences getDefaultSharedPreferences(@Nullable Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(Intrinsics.stringPlus(context.getPackageName(), "_preferences"), 0);
    }
}
