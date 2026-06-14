package io.odeeo.internal.t;

import io.odeeo.internal.t.m;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f75121a = new l() { // from class: ac.e
        @Override // io.odeeo.internal.t.l
        public final List getDecoderInfos(String str, boolean z10, boolean z11) {
            return m.getDecoderInfos(str, z10, z11);
        }
    };

    List<j> getDecoderInfos(String str, boolean z10, boolean z11) throws m.c;
}
