package io.bidmachine.media3.extractor.ogg;

import androidx.media3.common.MimeTypes;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.OpusUtil;
import io.bidmachine.media3.extractor.VorbisUtil;
import io.bidmachine.media3.extractor.ogg.g;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class OpusReader extends g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f62105o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f62106p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f62107n;

    OpusReader() {
    }

    private static boolean n(v vVar, byte[] bArr) {
        if (vVar.bytesLeft() < bArr.length) {
            return false;
        }
        int position = vVar.getPosition();
        byte[] bArr2 = new byte[bArr.length];
        vVar.readBytes(bArr2, 0, bArr.length);
        vVar.setPosition(position);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean verifyBitstreamType(v vVar) {
        return n(vVar, f62105o);
    }

    @Override // io.bidmachine.media3.extractor.ogg.g
    protected long f(v vVar) {
        return c(OpusUtil.getPacketDurationUs(vVar.getData()));
    }

    @Override // io.bidmachine.media3.extractor.ogg.g
    protected boolean i(v vVar, long j10, g.b bVar) {
        if (n(vVar, f62105o)) {
            byte[] bArrCopyOf = Arrays.copyOf(vVar.getData(), vVar.limit());
            int channelCount = OpusUtil.getChannelCount(bArrCopyOf);
            List<byte[]> listBuildInitializationData = OpusUtil.buildInitializationData(bArrCopyOf);
            if (bVar.f62164a != null) {
                return true;
            }
            bVar.f62164a = new Format.b().setContainerMimeType(MimeTypes.AUDIO_OGG).setSampleMimeType("audio/opus").setChannelCount(channelCount).setSampleRate(androidx.media3.extractor.OpusUtil.SAMPLE_RATE).setInitializationData(listBuildInitializationData).build();
            return true;
        }
        byte[] bArr = f62106p;
        if (!n(vVar, bArr)) {
            Assertions.checkStateNotNull(bVar.f62164a);
            return false;
        }
        Assertions.checkStateNotNull(bVar.f62164a);
        if (this.f62107n) {
            return true;
        }
        this.f62107n = true;
        vVar.skipBytes(bArr.length);
        r vorbisComments = VorbisUtil.parseVorbisComments(ImmutableList.copyOf(VorbisUtil.readVorbisCommentHeader(vVar, false, false).f61577b));
        if (vorbisComments == null) {
            return true;
        }
        bVar.f62164a = bVar.f62164a.buildUpon().setMetadata(vorbisComments.copyWithAppendedEntriesFrom(bVar.f62164a.f57306l)).build();
        return true;
    }

    @Override // io.bidmachine.media3.extractor.ogg.g
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f62107n = false;
        }
    }
}
