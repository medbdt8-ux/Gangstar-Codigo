package e8;

/* JADX INFO: loaded from: classes9.dex */
public interface g {
    public static final g N8 = new a();

    class a implements g {
        a() {
        }

        @Override // e8.g
        public void endTracks() {
            throw new UnsupportedOperationException();
        }

        @Override // e8.g
        public void seekMap(io.bidmachine.media3.extractor.h hVar) {
            throw new UnsupportedOperationException();
        }

        @Override // e8.g
        public io.bidmachine.media3.extractor.k track(int i10, int i11) {
            throw new UnsupportedOperationException();
        }
    }

    void endTracks();

    void seekMap(io.bidmachine.media3.extractor.h hVar);

    io.bidmachine.media3.extractor.k track(int i10, int i11);
}
