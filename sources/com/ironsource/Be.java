package com.ironsource;

import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f34467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final List<String> f34468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f34469c;

    public Be(@Nullable String str, @Nullable List<String> list, boolean z10) {
        this.f34467a = str;
        this.f34468b = list;
        this.f34469c = z10;
    }

    public final boolean a() {
        if (this.f34469c) {
            List<String> list = this.f34468b;
            if (list != null && !list.isEmpty()) {
                for (String str : list) {
                    String str2 = this.f34467a;
                    if (str2 != null && kotlin.text.j.startsWith$default(str2, str, false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        } else {
            List<String> list2 = this.f34468b;
            if (list2 != null && !list2.isEmpty()) {
                for (String str3 : list2) {
                    String str4 = this.f34467a;
                    if (str4 != null && kotlin.text.j.contains$default((CharSequence) str4, (CharSequence) str3, false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Nullable
    public final String b() {
        return this.f34467a;
    }

    public /* synthetic */ Be(String str, List list, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
        this(str, list, (i10 & 4) != 0 ? false : z10);
    }
}
