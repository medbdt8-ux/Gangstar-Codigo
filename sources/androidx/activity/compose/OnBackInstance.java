package androidx.activity.compose;

import androidx.activity.BackEventCompat;
import androidx.activity.OnBackPressedCallback;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
final class OnBackInstance {

    @NotNull
    private final Channel channel = ChannelKt.Channel$default(-2, BufferOverflow.f78471a, null, 4, null);
    private boolean isPredictiveBack;

    @NotNull
    private final Job job;

    public OnBackInstance(@NotNull s sVar, boolean z10, @NotNull p pVar, @NotNull OnBackPressedCallback onBackPressedCallback) {
        this.isPredictiveBack = z10;
        this.job = BuildersKt__Builders_commonKt.launch$default(sVar, null, null, new OnBackInstance$job$1(onBackPressedCallback, pVar, this, null), 3, null);
    }

    public final void cancel() {
        this.channel.cancel(new CancellationException("onBack cancelled"));
        Job.DefaultImpls.cancel$default(this.job, (CancellationException) null, 1, (Object) null);
    }

    public final boolean close() {
        return SendChannel.DefaultImpls.close$default(this.channel, null, 1, null);
    }

    @NotNull
    public final Channel getChannel() {
        return this.channel;
    }

    @NotNull
    public final Job getJob() {
        return this.job;
    }

    public final boolean isPredictiveBack() {
        return this.isPredictiveBack;
    }

    @NotNull
    /* JADX INFO: renamed from: send-JP2dKIU, reason: not valid java name */
    public final Object m8sendJP2dKIU(@NotNull BackEventCompat backEventCompat) {
        return this.channel.mo8115trySendJP2dKIU(backEventCompat);
    }

    public final void setPredictiveBack(boolean z10) {
        this.isPredictiveBack = z10;
    }
}
