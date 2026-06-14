package io.didomi.sdk;

import com.google.gson.JsonObject;

/* JADX INFO: loaded from: classes10.dex */
public final class xk {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(JsonObject jsonObject, String... strArr) {
        for (String str : strArr) {
            if (!jsonObject.has(str)) {
                return false;
            }
        }
        return true;
    }
}
