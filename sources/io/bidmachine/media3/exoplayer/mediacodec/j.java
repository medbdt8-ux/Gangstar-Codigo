package io.bidmachine.media3.exoplayer.mediacodec;

import android.media.LoudnessCodecController;
import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import android.media.MediaCodec;
import android.os.Bundle;
import com.google.common.util.concurrent.MoreExecutors;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.mediacodec.j;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashSet f60107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f60108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LoudnessCodecController f60109c;

    class a implements LoudnessCodecController$OnLoudnessCodecUpdateListener {
        a() {
        }

        public Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle) {
            return j.this.f60108b.onLoudnessParameterUpdate(bundle);
        }
    }

    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f60111a = new b() { // from class: io.bidmachine.media3.exoplayer.mediacodec.k
            @Override // io.bidmachine.media3.exoplayer.mediacodec.j.b
            public final Bundle onLoudnessParameterUpdate(Bundle bundle) {
                return j.b.a(bundle);
            }
        };

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ Bundle a(Bundle bundle) {
            return bundle;
        }

        Bundle onLoudnessParameterUpdate(Bundle bundle);
    }

    public j() {
        this(b.f60111a);
    }

    public void addMediaCodec(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.f60109c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            Assertions.checkState(this.f60107a.add(mediaCodec));
        }
    }

    public void release() {
        this.f60107a.clear();
        LoudnessCodecController loudnessCodecController = this.f60109c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    public void removeMediaCodec(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.f60107a.remove(mediaCodec) || (loudnessCodecController = this.f60109c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public void setAudioSessionId(int i10) {
        LoudnessCodecController loudnessCodecController = this.f60109c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f60109c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i10, MoreExecutors.directExecutor(), new a());
        this.f60109c = loudnessCodecControllerCreate;
        Iterator it = this.f60107a.iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    public j(b bVar) {
        this.f60107a = new HashSet();
        this.f60108b = bVar;
    }
}
