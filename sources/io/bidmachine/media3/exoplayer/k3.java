package io.bidmachine.media3.exoplayer;

import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.z;

/* JADX INFO: loaded from: classes9.dex */
public interface k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z.b f59926a = new z.b(new Object());

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r7.b2 f59927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Timeline f59928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final z.b f59929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f59930d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f59931e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f59932f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f59933g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f59934h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f59935i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f59936j;

        public a(r7.b2 b2Var, Timeline timeline, z.b bVar, long j10, long j11, float f10, boolean z10, boolean z11, long j12, long j13) {
            this.f59927a = b2Var;
            this.f59928b = timeline;
            this.f59929c = bVar;
            this.f59930d = j10;
            this.f59931e = j11;
            this.f59932f = f10;
            this.f59933g = z10;
            this.f59934h = z11;
            this.f59935i = j12;
            this.f59936j = j13;
        }
    }

    c8.b getAllocator();

    default long getBackBufferDurationUs(r7.b2 b2Var) {
        return getBackBufferDurationUs();
    }

    default void onPrepared(r7.b2 b2Var) {
        onPrepared();
    }

    default void onReleased(r7.b2 b2Var) {
        onReleased();
    }

    default void onStopped(r7.b2 b2Var) {
        onStopped();
    }

    default void onTracksSelected(a aVar, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    default boolean retainBackBufferFromKeyframe(r7.b2 b2Var) {
        return retainBackBufferFromKeyframe();
    }

    default boolean shouldContinueLoading(a aVar) {
        return shouldContinueLoading(aVar.f59930d, aVar.f59931e, aVar.f59932f);
    }

    default boolean shouldContinuePreloading(Timeline timeline, z.b bVar, long j10) {
        Log.w("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    default boolean shouldStartPlayback(a aVar) {
        return shouldStartPlayback(aVar.f59928b, aVar.f59929c, aVar.f59931e, aVar.f59932f, aVar.f59934h, aVar.f59935i);
    }

    @Deprecated
    default long getBackBufferDurationUs() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    @Deprecated
    default void onPrepared() {
        throw new IllegalStateException("onPrepared not implemented");
    }

    @Deprecated
    default void onReleased() {
        throw new IllegalStateException("onReleased not implemented");
    }

    @Deprecated
    default void onStopped() {
        throw new IllegalStateException("onStopped not implemented");
    }

    @Deprecated
    default void onTracksSelected(r7.b2 b2Var, Timeline timeline, z.b bVar, j4[] j4VarArr, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        onTracksSelected(timeline, bVar, j4VarArr, trackGroupArray, tVarArr);
    }

    @Deprecated
    default boolean retainBackBufferFromKeyframe() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    @Deprecated
    default boolean shouldContinueLoading(long j10, long j11, float f10) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    @Deprecated
    default boolean shouldStartPlayback(Timeline timeline, z.b bVar, long j10, float f10, boolean z10, long j11) {
        return shouldStartPlayback(j10, f10, z10, j11);
    }

    @Deprecated
    default void onTracksSelected(Timeline timeline, z.b bVar, j4[] j4VarArr, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        onTracksSelected(j4VarArr, trackGroupArray, tVarArr);
    }

    @Deprecated
    default boolean shouldStartPlayback(long j10, float f10, boolean z10, long j11) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    @Deprecated
    default void onTracksSelected(j4[] j4VarArr, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }
}
