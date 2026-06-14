package io.bidmachine.media3.common.audio;

import io.bidmachine.media3.common.audio.AudioProcessor;

/* JADX INFO: loaded from: classes9.dex */
public final class j extends f {
    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public /* bridge */ /* synthetic */ long getDurationAfterProcessorApplied(long j10) {
        return super.getDurationAfterProcessorApplied(j10);
    }

    @Override // io.bidmachine.media3.common.audio.f
    public AudioProcessor.a onConfigure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int i10 = aVar.f57805c;
        if (i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4) {
            return i10 != 2 ? new AudioProcessor.a(aVar.f57803a, aVar.f57804b, 2) : AudioProcessor.a.f57802e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void queueInput(java.nio.ByteBuffer r12) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.common.audio.j.queueInput(java.nio.ByteBuffer):void");
    }
}
