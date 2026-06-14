package a8;

import io.bidmachine.media3.datasource.DataSpec;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f3410a = new a();

    long getChunkEndTimeUs();

    long getChunkStartTimeUs();

    DataSpec getDataSpec();

    boolean isEnded();

    boolean next();

    void reset();

    class a implements n {
        a() {
        }

        @Override // a8.n
        public long getChunkEndTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // a8.n
        public long getChunkStartTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // a8.n
        public DataSpec getDataSpec() {
            throw new NoSuchElementException();
        }

        @Override // a8.n
        public boolean isEnded() {
            return true;
        }

        @Override // a8.n
        public boolean next() {
            return false;
        }

        @Override // a8.n
        public void reset() {
        }
    }
}
