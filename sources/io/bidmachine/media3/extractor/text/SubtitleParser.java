package io.bidmachine.media3.extractor.text;

import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.h;
import java.util.Objects;
import v8.f;

/* JADX INFO: loaded from: classes9.dex */
public interface SubtitleParser {

    public static class OutputOptions {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final OutputOptions f62166c = new OutputOptions(-9223372036854775807L, false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f62167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f62168b;

        private OutputOptions(long j10, boolean z10) {
            this.f62167a = j10;
            this.f62168b = z10;
        }

        public static OutputOptions allCues() {
            return f62166c;
        }

        public static OutputOptions cuesAfterThenRemainingCuesBefore(long j10) {
            return new OutputOptions(j10, true);
        }

        public static OutputOptions onlyCuesAfter(long j10) {
            return new OutputOptions(j10, false);
        }
    }

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62169a = new C0855a();

        /* JADX INFO: renamed from: io.bidmachine.media3.extractor.text.SubtitleParser$a$a, reason: collision with other inner class name */
        class C0855a implements a {
            C0855a() {
            }

            @Override // io.bidmachine.media3.extractor.text.SubtitleParser.a
            public SubtitleParser create(Format format) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }

            @Override // io.bidmachine.media3.extractor.text.SubtitleParser.a
            public int getCueReplacementBehavior(Format format) {
                return 1;
            }

            @Override // io.bidmachine.media3.extractor.text.SubtitleParser.a
            public boolean supportsFormat(Format format) {
                return false;
            }
        }

        SubtitleParser create(Format format);

        int getCueReplacementBehavior(Format format);

        boolean supportsFormat(Format format);
    }

    int getCueReplacementBehavior();

    void parse(byte[] bArr, int i10, int i11, OutputOptions outputOptions, h hVar);

    default void parse(byte[] bArr, OutputOptions outputOptions, h hVar) {
        parse(bArr, 0, bArr.length, outputOptions, hVar);
    }

    default v8.h parseToLegacySubtitle(byte[] bArr, int i10, int i11) {
        final ImmutableList.a aVarBuilder = ImmutableList.builder();
        OutputOptions outputOptions = OutputOptions.f62166c;
        Objects.requireNonNull(aVarBuilder);
        parse(bArr, i10, i11, outputOptions, new h() { // from class: v8.m
            @Override // io.bidmachine.media3.common.util.h
            public final void accept(Object obj) {
                aVarBuilder.add(obj);
            }
        });
        return new f(aVarBuilder.build());
    }

    default void reset() {
    }
}
