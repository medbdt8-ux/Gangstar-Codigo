package com.bytedance.sdk.component.ud.qdl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class mzz extends exu {
    List<String> qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    List<String> f12332ud;

    mzz(List<String> list, List<String> list2) {
        this.qdl = list;
        this.f12332ud = list2;
    }

    public static final class qdl {
        private final List<String> qdl = new ArrayList();

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        private final List<String> f12333ud = new ArrayList();

        public qdl qdl(String str, String str2) {
            this.qdl.add(str);
            this.f12333ud.add(str2);
            return this;
        }

        public mzz qdl() {
            return new mzz(this.qdl, this.f12333ud);
        }
    }
}
