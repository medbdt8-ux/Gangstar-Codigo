package io.odeeo.sdk;

import android.media.AudioAttributes;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import io.odeeo.sdk.C4089r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.odeeo.sdk.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes10.dex */
public final class C4089r implements io.odeeo.internal.f1.d, AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AudioManager f76842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kotlin.f f76843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final MutableLiveData<d> f76844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LiveData<d> f76845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final MutableLiveData<Integer> f76846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LiveData<Integer> f76847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final MutableLiveData<b> f76848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final LiveData<b> f76849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f76850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f76851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public AudioFocusRequest f76852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final List<Integer> f76853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final List<Integer> f76854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final Set<Integer> f76855n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final Set<Integer> f76856o;

    /* JADX INFO: renamed from: io.odeeo.sdk.r$a */
    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.OdeeoAudioManager$1", f = "OdeeoAudioManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76857a;

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final void a(java.lang.Integer r3) {
            /*
                io.odeeo.internal.w1.b r0 = io.odeeo.internal.w1.b.f76269a
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "handleAudioFocusChange focusChange: "
                r1.append(r2)
                r1.append(r3)
                java.lang.String r2 = " isAudioFocused: "
                r1.append(r2)
                if (r3 != 0) goto L17
                goto L1f
            L17:
                int r3 = r3.intValue()
                r2 = 1
                if (r3 != r2) goto L1f
                goto L20
            L1f:
                r2 = 0
            L20:
                r1.append(r2)
                java.lang.String r3 = r1.toString()
                r0.d(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.C4089r.a.a(java.lang.Integer):void");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return C4089r.this.new a(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f76857a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C4089r.this.getFocusChangeEvents$odeeoSdk_release().observeForever(new Observer() { // from class: io.odeeo.sdk.q0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    C4089r.a.a((Integer) obj2);
                }
            });
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.r$b */
    public static abstract class b {

        /* JADX INFO: renamed from: io.odeeo.sdk.r$b$a */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final boolean f76859a;

            public a(boolean z10) {
                super(null);
                this.f76859a = z10;
            }

            public static /* synthetic */ a copy$default(a aVar, boolean z10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    z10 = aVar.isConnected();
                }
                return aVar.copy(z10);
            }

            public final boolean component1() {
                return isConnected();
            }

            @NotNull
            public final a copy(boolean z10) {
                return new a(z10);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && isConnected() == ((a) obj).isConnected();
            }

            public int hashCode() {
                boolean zIsConnected = isConnected();
                if (zIsConnected) {
                    return 1;
                }
                return zIsConnected ? 1 : 0;
            }

            @Override // io.odeeo.sdk.C4089r.b
            public boolean isConnected() {
                return this.f76859a;
            }

            @NotNull
            public String toString() {
                return "Wired(isConnected=" + isConnected() + ')';
            }
        }

        /* JADX INFO: renamed from: io.odeeo.sdk.r$b$b, reason: collision with other inner class name */
        public static final class C1060b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final boolean f76860a;

            public C1060b(boolean z10) {
                super(null);
                this.f76860a = z10;
            }

            public static /* synthetic */ C1060b copy$default(C1060b c1060b, boolean z10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    z10 = c1060b.isConnected();
                }
                return c1060b.copy(z10);
            }

            public final boolean component1() {
                return isConnected();
            }

            @NotNull
            public final C1060b copy(boolean z10) {
                return new C1060b(z10);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1060b) && isConnected() == ((C1060b) obj).isConnected();
            }

            public int hashCode() {
                boolean zIsConnected = isConnected();
                if (zIsConnected) {
                    return 1;
                }
                return zIsConnected ? 1 : 0;
            }

            @Override // io.odeeo.sdk.C4089r.b
            public boolean isConnected() {
                return this.f76860a;
            }

            @NotNull
            public String toString() {
                return "Wireless(isConnected=" + isConnected() + ')';
            }
        }

        public b() {
        }

        public abstract boolean isConnected();

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.r$c */
    public enum c {
        UNKNOWN(0),
        CONNECTED_WIRED(1),
        CONNECTED_WIRELESS(2),
        DISCONNECTED(3);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f76866a;

        c(int i10) {
            this.f76866a = i10;
        }

        public final int getIntValue() {
            return this.f76866a;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.r$d */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f76867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f76868b;

        public d(int i10, boolean z10) {
            this.f76867a = i10;
            this.f76868b = z10;
        }

        public static /* synthetic */ d copy$default(d dVar, int i10, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = dVar.f76867a;
            }
            if ((i11 & 2) != 0) {
                z10 = dVar.f76868b;
            }
            return dVar.copy(i10, z10);
        }

        public final int component1() {
            return this.f76867a;
        }

        public final boolean component2() {
            return this.f76868b;
        }

        @NotNull
        public final d copy(int i10, boolean z10) {
            return new d(i10, z10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f76867a == dVar.f76867a && this.f76868b == dVar.f76868b;
        }

        public final int getVolume() {
            return this.f76867a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            int iHashCode = Integer.hashCode(this.f76867a) * 31;
            boolean z10 = this.f76868b;
            ?? r12 = z10;
            if (z10) {
                r12 = 1;
            }
            return iHashCode + r12;
        }

        public final boolean isVolumeChangedByUser() {
            return this.f76868b;
        }

        @NotNull
        public String toString() {
            return "VolumeChangeEvent(volume=" + this.f76867a + ", isVolumeChangedByUser=" + this.f76868b + ')';
        }
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.r$e */
    public static final class e extends AudioDeviceCallback {

        /* JADX INFO: renamed from: io.odeeo.sdk.r$e$a */
        public static final class a extends Lambda implements oc.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f76870a = new a();

            public a() {
                super(1);
            }

            @Override // oc.l
            @NotNull
            public final CharSequence invoke(@NotNull AudioDeviceInfo it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CharSequence productName = it.getProductName();
                Intrinsics.checkNotNullExpressionValue(productName, "it.productName");
                return productName;
            }
        }

        /* JADX INFO: renamed from: io.odeeo.sdk.r$e$b */
        public static final class b extends Lambda implements oc.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f76871a = new b();

            public b() {
                super(1);
            }

            @Override // oc.l
            @NotNull
            public final CharSequence invoke(@NotNull AudioDeviceInfo it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CharSequence productName = it.getProductName();
                Intrinsics.checkNotNullExpressionValue(productName, "it.productName");
                return productName;
            }
        }

        public e() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(@NotNull AudioDeviceInfo[] addedDevices) {
            Intrinsics.checkNotNullParameter(addedDevices, "addedDevices");
            io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("Devices added: ", kotlin.collections.n.joinToString$default(addedDevices, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, a.f76870a, 31, (Object) null)));
            C4089r.this.processAddedAudioDevices$odeeoSdk_release(kotlin.collections.n.toList(addedDevices));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(@NotNull AudioDeviceInfo[] removedDevices) {
            Intrinsics.checkNotNullParameter(removedDevices, "removedDevices");
            io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("Devices removed: ", kotlin.collections.n.joinToString$default(removedDevices, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, b.f76871a, 31, (Object) null)));
            C4089r.this.processRemovedAudioDevices$odeeoSdk_release(kotlin.collections.n.toList(removedDevices));
        }
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.r$f */
    public static final class f extends Lambda implements oc.a {
        public f() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        public final Float invoke() {
            return Float.valueOf(C4089r.this.f76842a.getStreamMaxVolume(3));
        }
    }

    public C4089r(@NotNull AudioManager audioManager, @NotNull y volumeChangeNotifier) {
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        Intrinsics.checkNotNullParameter(volumeChangeNotifier, "volumeChangeNotifier");
        this.f76842a = audioManager;
        this.f76843b = kotlin.g.lazy(new f());
        MutableLiveData<d> mutableLiveData = new MutableLiveData<>();
        this.f76844c = mutableLiveData;
        this.f76845d = io.odeeo.internal.k2.y.throttle$default(io.odeeo.internal.k2.n.distinctUntilChanged(mutableLiveData), 0L, 1, null);
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.f76846e = mutableLiveData2;
        this.f76847f = io.odeeo.internal.k2.n.distinctUntilChanged(mutableLiveData2);
        MutableLiveData<b> mutableLiveData3 = new MutableLiveData<>();
        this.f76848g = mutableLiveData3;
        this.f76849h = io.odeeo.internal.k2.n.distinctUntilChanged(mutableLiveData3);
        this.f76850i = -1;
        this.f76853l = kotlin.collections.b0.listOf((Object[]) new Integer[]{4, 3, 11});
        this.f76854m = kotlin.collections.b0.listOf((Object[]) new Integer[]{8, 7});
        this.f76855n = new LinkedHashSet();
        this.f76856o = new LinkedHashSet();
        volumeChangeNotifier.register(this);
        audioManager.registerAudioDeviceCallback(new e(), new Handler(Looper.getMainLooper()));
        BuildersKt__Builders_commonKt.launch$default(kotlinx.coroutines.h0.f78910a, OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new a(null), 2, null);
    }

    public static /* synthetic */ float getDeviceVolumePercent$default(C4089r c4089r, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 3;
        }
        return c4089r.getDeviceVolumePercent(i10);
    }

    public final void a(int i10) {
        this.f76846e.postValue(Integer.valueOf(i10));
    }

    public final void abandonAudioFocus$odeeoSdk_release() {
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest = this.f76852k;
            if (audioFocusRequest != null) {
                this.f76842a.abandonAudioFocusRequest(audioFocusRequest);
            }
        } else {
            this.f76842a.abandonAudioFocus(this);
        }
        a(-1);
    }

    public final int b(int i10) {
        return (int) ((i10 * getStreamMaxVolume()) / 100.0f);
    }

    public final int getAudioManagerStreamVolume$odeeoSdk_release() {
        return this.f76842a.getStreamVolume(3);
    }

    @NotNull
    public final Set<Integer> getConnectedWiredDevices$odeeoSdk_release() {
        return this.f76855n;
    }

    @NotNull
    public final Set<Integer> getConnectedWirelessDevices$odeeoSdk_release() {
        return this.f76856o;
    }

    public final float getDeviceVolumePercent(int i10) {
        return io.odeeo.internal.k2.b.getDeviceVolumePercent(this.f76842a, i10);
    }

    @NotNull
    public final LiveData<Integer> getFocusChangeEvents$odeeoSdk_release() {
        return this.f76847f;
    }

    @NotNull
    public final LiveData<b> getHeadphoneEvents$odeeoSdk_release() {
        return this.f76849h;
    }

    @NotNull
    public final c getHeadphoneStatus$odeeoSdk_release() {
        return !this.f76855n.isEmpty() ? c.CONNECTED_WIRED : !this.f76856o.isEmpty() ? c.CONNECTED_WIRELESS : c.DISCONNECTED;
    }

    public final int getLastLogicChangedVolume$odeeoSdk_release() {
        return this.f76850i;
    }

    public final float getStreamMaxVolume() {
        return ((Number) this.f76843b.getValue()).floatValue();
    }

    @NotNull
    public final LiveData<d> getVolumeChangeEvents$odeeoSdk_release() {
        return this.f76845d;
    }

    @RequiresApi(23)
    public final void initializeAndReportConnectedDevices() {
        AudioDeviceInfo[] devices = this.f76842a.getDevices(3);
        Intrinsics.checkNotNullExpressionValue(devices, "audioManager.getDevices(…oManager.GET_DEVICES_ALL)");
        List<AudioDeviceInfo> list = kotlin.collections.n.toList(devices);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        synchronized (this) {
            try {
                for (AudioDeviceInfo audioDeviceInfo : list) {
                    int type = audioDeviceInfo.getType();
                    if (this.f76853l.contains(Integer.valueOf(type))) {
                        linkedHashSet.add(Integer.valueOf(audioDeviceInfo.getId()));
                    } else if (this.f76854m.contains(Integer.valueOf(type))) {
                        linkedHashSet2.add(Integer.valueOf(audioDeviceInfo.getId()));
                    }
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!linkedHashSet.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (linkedHashSet.contains(Integer.valueOf(((AudioDeviceInfo) obj).getId()))) {
                    arrayList.add(obj);
                }
            }
            processAddedAudioDevices$odeeoSdk_release(arrayList);
        }
        if (linkedHashSet2.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (linkedHashSet2.contains(Integer.valueOf(((AudioDeviceInfo) obj2).getId()))) {
                arrayList2.add(obj2);
            }
        }
        processAddedAudioDevices$odeeoSdk_release(arrayList2);
    }

    public final boolean isAudioFocused$odeeoSdk_release() {
        return isFocused$odeeoSdk_release();
    }

    public final boolean isFocused$odeeoSdk_release() {
        Integer value = this.f76847f.getValue();
        return value != null && value.intValue() == 1;
    }

    public final boolean isMusicPlayingOutsideApp() {
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        List activePlaybackConfigurations = this.f76842a.getActivePlaybackConfigurations();
        Intrinsics.checkNotNullExpressionValue(activePlaybackConfigurations, "audioManager.getActivePlaybackConfigurations()");
        Iterator it = activePlaybackConfigurations.iterator();
        while (it.hasNext()) {
            AudioAttributes audioAttributes = o0.a(it.next()).getAudioAttributes();
            if (audioAttributes != null && audioAttributes.getUsage() == 1 && kotlin.collections.b0.listOf((Object[]) new Integer[]{2, 1, 3}).contains(Integer.valueOf(audioAttributes.getContentType()))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isMuteEnabled() {
        return this.f76851j;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i10) {
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onAudioFocusChange focusChange: ", Integer.valueOf(i10)));
        a(i10);
    }

    @Override // io.odeeo.internal.f1.d
    public void onAudioVolumeChanged() {
        int audioManagerStreamVolume$odeeoSdk_release = getAudioManagerStreamVolume$odeeoSdk_release();
        this.f76844c.postValue(new d(audioManagerStreamVolume$odeeoSdk_release, this.f76850i != audioManagerStreamVolume$odeeoSdk_release));
        this.f76850i = -1;
    }

    @RequiresApi(23)
    public final void processAddedAudioDevices$odeeoSdk_release(@NotNull List<AudioDeviceInfo> addedDevices) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(addedDevices, "addedDevices");
        synchronized (this) {
            try {
                z10 = false;
                z11 = false;
                for (AudioDeviceInfo audioDeviceInfo : addedDevices) {
                    int type = audioDeviceInfo.getType();
                    if (this.f76853l.contains(Integer.valueOf(type))) {
                        int size = getConnectedWiredDevices$odeeoSdk_release().size();
                        getConnectedWiredDevices$odeeoSdk_release().add(Integer.valueOf(audioDeviceInfo.getId()));
                        if (size != getConnectedWiredDevices$odeeoSdk_release().size()) {
                            z10 = true;
                        }
                    } else if (this.f76854m.contains(Integer.valueOf(type))) {
                        int size2 = getConnectedWirelessDevices$odeeoSdk_release().size();
                        getConnectedWirelessDevices$odeeoSdk_release().add(Integer.valueOf(audioDeviceInfo.getId()));
                        if (size2 != getConnectedWirelessDevices$odeeoSdk_release().size()) {
                            z11 = true;
                        }
                    }
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.f76848g.postValue(new b.a(true));
        }
        if (z11) {
            this.f76848g.postValue(new b.C1060b(true));
        }
    }

    @RequiresApi(23)
    public final void processRemovedAudioDevices$odeeoSdk_release(@NotNull List<AudioDeviceInfo> removedDevices) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(removedDevices, "removedDevices");
        synchronized (this) {
            try {
                z10 = false;
                z11 = false;
                for (AudioDeviceInfo audioDeviceInfo : removedDevices) {
                    int type = audioDeviceInfo.getType();
                    if (this.f76853l.contains(Integer.valueOf(type))) {
                        int size = getConnectedWiredDevices$odeeoSdk_release().size();
                        getConnectedWiredDevices$odeeoSdk_release().remove(Integer.valueOf(audioDeviceInfo.getId()));
                        if (size != getConnectedWiredDevices$odeeoSdk_release().size()) {
                            z10 = true;
                        }
                    } else if (this.f76854m.contains(Integer.valueOf(type))) {
                        int size2 = getConnectedWirelessDevices$odeeoSdk_release().size();
                        getConnectedWirelessDevices$odeeoSdk_release().remove(Integer.valueOf(audioDeviceInfo.getId()));
                        if (size2 != getConnectedWirelessDevices$odeeoSdk_release().size()) {
                            z11 = true;
                        }
                    }
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.f76848g.postValue(new b.a(false));
        }
        if (z11) {
            this.f76848g.postValue(new b.C1060b(false));
        }
    }

    public final int requestAudioFocus$odeeoSdk_release() {
        int iRequestAudioFocus;
        if (isAudioFocused$odeeoSdk_release()) {
            return 1;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequestBuild = androidx.media3.exoplayer.g.a(3).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(1).setLegacyStreamType(3).build()).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this).build();
            this.f76852k = audioFocusRequestBuild;
            AudioManager audioManager = this.f76842a;
            Intrinsics.checkNotNull(audioFocusRequestBuild);
            iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequestBuild);
        } else {
            iRequestAudioFocus = this.f76842a.requestAudioFocus(this, 3, 3);
        }
        a(iRequestAudioFocus);
        return iRequestAudioFocus;
    }

    public final void setAudioFocused$odeeoSdk_release(boolean z10) {
        this.f76846e.postValue(Integer.valueOf(z10 ? 1 : -1));
    }

    public final void setLastLogicChangedVolume$odeeoSdk_release(int i10) {
        this.f76850i = i10;
    }

    public final void setMuteEnabled(boolean z10) {
        this.f76851j = z10;
    }

    public final void setVolumeToPercentLevel(int i10) {
        int iB = b(i10);
        float streamMaxVolume = 100.0f / getStreamMaxVolume();
        while (iB * streamMaxVolume < i10) {
            iB++;
            i10 = b(iB);
        }
        setVolumeToRawLevel(iB);
    }

    public final void setVolumeToRawLevel(int i10) {
        this.f76850i = i10;
        this.f76842a.setStreamVolume(3, i10, 0);
    }
}
