package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
public interface l extends TemporalAccessor {
    l h(long j10, q qVar);

    /* JADX INFO: renamed from: i */
    l m(j$.time.i iVar);

    l l(long j10, t tVar);

    default l c(long j10, t tVar) {
        return j10 == Long.MIN_VALUE ? l(Long.MAX_VALUE, tVar).l(1L, tVar) : l(-j10, tVar);
    }
}
