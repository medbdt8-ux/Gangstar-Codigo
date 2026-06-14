package l2;

/* JADX INFO: loaded from: classes5.dex */
public interface h {
    public static final h S8 = new a();

    class a implements h {
        a() {
        }

        @Override // l2.h
        public void endTracks() {
            throw new UnsupportedOperationException();
        }

        @Override // l2.h
        public void seekMap(com.google.android.exoplayer2.extractor.g gVar) {
            throw new UnsupportedOperationException();
        }

        @Override // l2.h
        public com.google.android.exoplayer2.extractor.h track(int i10, int i11) {
            throw new UnsupportedOperationException();
        }
    }

    void endTracks();

    void seekMap(com.google.android.exoplayer2.extractor.g gVar);

    com.google.android.exoplayer2.extractor.h track(int i10, int i11);
}
