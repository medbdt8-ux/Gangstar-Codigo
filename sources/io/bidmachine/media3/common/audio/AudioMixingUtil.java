package io.bidmachine.media3.common.audio;

import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public final class AudioMixingUtil {
    private static float a(float f10) {
        return Util.constrainValue(f10 * (f10 < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
    }

    private static float b(ByteBuffer byteBuffer, boolean z10, boolean z11) {
        return z11 ? z10 ? byteBuffer.getShort() : a(byteBuffer.getFloat()) : z10 ? c(byteBuffer.getShort()) : byteBuffer.getFloat();
    }

    private static float c(short s10) {
        return s10 / (s10 < 0 ? 32768 : 32767);
    }

    public static boolean canMix(AudioProcessor.a aVar) {
        if (aVar.f57803a == -1 || aVar.f57804b == -1) {
            return false;
        }
        int i10 = aVar.f57805c;
        return i10 == 2 || i10 == 4;
    }

    public static ByteBuffer mix(ByteBuffer byteBuffer, AudioProcessor.a aVar, ByteBuffer byteBuffer2, AudioProcessor.a aVar2, ChannelMixingMatrix channelMixingMatrix, int i10, boolean z10, boolean z11) {
        AudioProcessor.a aVar3;
        boolean z12;
        if (aVar.f57805c == 2) {
            aVar3 = aVar2;
            z12 = true;
        } else {
            aVar3 = aVar2;
            z12 = false;
        }
        boolean z13 = aVar3.f57805c == 2;
        int inputChannelCount = channelMixingMatrix.getInputChannelCount();
        int outputChannelCount = channelMixingMatrix.getOutputChannelCount();
        float[] fArr = new float[inputChannelCount];
        float[] fArr2 = new float[outputChannelCount];
        for (int i11 = 0; i11 < i10; i11++) {
            if (z10) {
                int iPosition = byteBuffer2.position();
                for (int i12 = 0; i12 < outputChannelCount; i12++) {
                    fArr2[i12] = b(byteBuffer2, z13, z13);
                }
                byteBuffer2.position(iPosition);
            }
            for (int i13 = 0; i13 < inputChannelCount; i13++) {
                fArr[i13] = b(byteBuffer, z12, z13);
            }
            for (int i14 = 0; i14 < outputChannelCount; i14++) {
                for (int i15 = 0; i15 < inputChannelCount; i15++) {
                    fArr2[i14] = fArr2[i14] + (fArr[i15] * channelMixingMatrix.getMixingCoefficient(i15, i14));
                }
                if (z13) {
                    byteBuffer2.putShort((short) Util.constrainValue(fArr2[i14], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(z11 ? Util.constrainValue(fArr2[i14], -1.0f, 1.0f) : fArr2[i14]);
                }
                fArr2[i14] = 0.0f;
            }
        }
        return byteBuffer2;
    }

    public static boolean canMix(AudioProcessor.a aVar, AudioProcessor.a aVar2) {
        return aVar.f57803a == aVar2.f57803a && canMix(aVar) && canMix(aVar2);
    }
}
