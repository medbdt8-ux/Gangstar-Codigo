package com.helpshift.user;

import com.helpshift.util.Utils;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f31223c;

    public e(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        this.f31221a = Utils.isEmpty(str) ? "" : str;
        this.f31222b = Utils.isEmpty(str2) ? "" : str2;
        this.f31223c = Utils.isEmpty(map) ? new HashMap<>() : map;
    }
}
