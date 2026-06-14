package io.bidmachine.media3.exoplayer.source;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements h {
    @Override // io.bidmachine.media3.exoplayer.source.h
    public x0 create(List<? extends x0> list, List<List<Integer>> list2) {
        return new g(list, list2);
    }

    @Override // io.bidmachine.media3.exoplayer.source.h
    @Deprecated
    public x0 createCompositeSequenceableLoader(x0... x0VarArr) {
        return new g(x0VarArr);
    }

    @Override // io.bidmachine.media3.exoplayer.source.h
    public x0 empty() {
        return new g(ImmutableList.of(), ImmutableList.of());
    }
}
