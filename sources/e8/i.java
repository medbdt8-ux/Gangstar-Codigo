package e8;

import android.net.Uri;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f54611a = new i() { // from class: e8.h
        @Override // e8.i
        public final e[] createExtractors() {
            return i.lambda$static$0();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ e[] lambda$static$0() {
        return new e[0];
    }

    e[] createExtractors();

    default e[] createExtractors(Uri uri, Map<String, List<String>> map) {
        return createExtractors();
    }

    default i experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
        return this;
    }

    @Deprecated
    default i experimentalSetTextTrackTranscodingEnabled(boolean z10) {
        return this;
    }

    default i setSubtitleParserFactory(SubtitleParser.a aVar) {
        return this;
    }
}
