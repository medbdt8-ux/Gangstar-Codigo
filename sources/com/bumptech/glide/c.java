package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10464a;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f10465a = new HashMap();

        a() {
        }

        a b(b bVar) {
            this.f10465a.put(bVar.getClass(), bVar);
            return this;
        }

        c c() {
            return new c(this);
        }

        a d(b bVar, boolean z10) {
            if (z10) {
                b(bVar);
            } else {
                this.f10465a.remove(bVar.getClass());
            }
            return this;
        }
    }

    interface b {
    }

    c(a aVar) {
        this.f10464a = Collections.unmodifiableMap(new HashMap(aVar.f10465a));
    }

    public boolean isEnabled(Class<? extends b> cls) {
        return this.f10464a.containsKey(cls);
    }
}
