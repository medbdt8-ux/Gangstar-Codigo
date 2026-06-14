package io.bidmachine.internal.version;

import android.content.Context;
import ga.b;
import io.bidmachine.BidMachineSharedPreferenceKt;
import io.bidmachine.SessionManagerKtWrapper;
import io.bidmachine.core.Logger;
import io.bidmachine.internal.version.VersionManager;
import io.bidmachine.util.version.Version;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class VersionManager {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f57089b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.a f57090a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VersionManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final VersionMilestone e(Context context, SessionManagerKtWrapper sessionManagerKtWrapper) {
        Version version;
        Version version2 = (Version) this.f57090a.invoke();
        BidMachineSharedPreferenceKt bidMachineSharedPreferenceKt = BidMachineSharedPreferenceKt.INSTANCE;
        List historyVersionMilestoneList = bidMachineSharedPreferenceKt.getHistoryVersionMilestoneList(context);
        VersionMilestone currentVersionMilestone = bidMachineSharedPreferenceKt.getCurrentVersionMilestone(context);
        Object next = null;
        Version version3 = currentVersionMilestone != null ? currentVersionMilestone.getVersion() : null;
        if (Intrinsics.areEqual(version2, version3)) {
            return currentVersionMilestone;
        }
        long sessionStartTime = sessionManagerKtWrapper.getSessionStartTime();
        Version version4 = version3;
        VersionMilestone versionMilestone = new VersionMilestone(version2, 0, sessionStartTime, sessionStartTime, 0L, 0L);
        List mutableList = b0.toMutableList((Collection) historyVersionMilestoneList);
        if (currentVersionMilestone != null) {
            mutableList.add(currentVersionMilestone.copy((15 & 1) != 0 ? currentVersionMilestone.f57092a : null, (15 & 2) != 0 ? currentVersionMilestone.f57093b : 0, (15 & 4) != 0 ? currentVersionMilestone.f57094c : 0L, (15 & 8) != 0 ? currentVersionMilestone.f57095d : 0L, (15 & 16) != 0 ? currentVersionMilestone.f57096e : 0L, (15 & 32) != 0 ? currentVersionMilestone.f57097f : currentVersionMilestone.getCurrentSessionDuration()));
        }
        bidMachineSharedPreferenceKt.setHistoryVersionMilestoneList(context, mutableList);
        if (version4 == null) {
            h(context, sessionStartTime);
        } else if (version2.compareTo(version4) < 0) {
            f(version4, version2);
        } else {
            Iterator it = historyVersionMilestoneList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Version version5 = ((VersionMilestone) next).getVersion();
                    do {
                        Object next2 = it.next();
                        Version version6 = ((VersionMilestone) next2).getVersion();
                        if (version5.compareTo(version6) < 0) {
                            next = next2;
                            version5 = version6;
                        }
                    } while (it.hasNext());
                }
            }
            VersionMilestone versionMilestone2 = (VersionMilestone) next;
            if (versionMilestone2 == null || (version = versionMilestone2.getVersion()) == null) {
                version = version4;
            }
            k(version4, version2, version);
        }
        return versionMilestone;
    }

    private final void f(final Version version, final Version version2) {
        Logger.w("VersionManager", new b() { // from class: l7.c
            @Override // ga.b
            public final Object get() {
                return VersionManager.g(version, version2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(Version from, Version to) {
        Intrinsics.checkNotNullParameter(from, "$from");
        Intrinsics.checkNotNullParameter(to, "$to");
        return "Downgrade detected: " + from + " -> " + to;
    }

    private final void h(Context context, long j10) {
        BidMachineSharedPreferenceKt bidMachineSharedPreferenceKt = BidMachineSharedPreferenceKt.INSTANCE;
        if (bidMachineSharedPreferenceKt.hasBMIFV(context)) {
            Logger.d("VersionManager", "Migration from old version detected");
        } else {
            Logger.d("VersionManager", "Install detected");
            bidMachineSharedPreferenceKt.setSdkInstallTime(context, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(VersionMilestone versionMilestone) {
        return "Pause session, milestone updated:\n" + versionMilestone;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(VersionMilestone versionMilestone) {
        return "New session, milestone updated:\n" + versionMilestone;
    }

    private final void k(final Version version, final Version version2, final Version version3) {
        Logger.d("VersionManager", new b() { // from class: l7.d
            @Override // ga.b
            public final Object get() {
                return VersionManager.l(version, version2, version3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l(Version from, Version to, Version version) {
        Intrinsics.checkNotNullParameter(from, "$from");
        Intrinsics.checkNotNullParameter(to, "$to");
        return "Upgrade detected: " + from + " -> " + to + ", last max version: " + version;
    }

    public final void onSessionPaused(@NotNull Context context, @NotNull SessionManagerKtWrapper sessionManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        BidMachineSharedPreferenceKt bidMachineSharedPreferenceKt = BidMachineSharedPreferenceKt.INSTANCE;
        VersionMilestone currentVersionMilestone = bidMachineSharedPreferenceKt.getCurrentVersionMilestone(context);
        final VersionMilestone versionMilestoneCopy = currentVersionMilestone != null ? currentVersionMilestone.copy((15 & 1) != 0 ? currentVersionMilestone.f57092a : null, (15 & 2) != 0 ? currentVersionMilestone.f57093b : 0, (15 & 4) != 0 ? currentVersionMilestone.f57094c : 0L, (15 & 8) != 0 ? currentVersionMilestone.f57095d : 0L, (15 & 16) != 0 ? currentVersionMilestone.f57096e : sessionManager.getSessionDurationMs(), (15 & 32) != 0 ? currentVersionMilestone.f57097f : 0L) : null;
        bidMachineSharedPreferenceKt.setCurrentVersionMilestone(context, versionMilestoneCopy);
        Logger.d("VersionManager", new b() { // from class: l7.b
            @Override // ga.b
            public final Object get() {
                return VersionManager.i(versionMilestoneCopy);
            }
        });
    }

    public final void onSessionStarted(@NotNull Context context, @NotNull SessionManagerKtWrapper sessionManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        VersionMilestone versionMilestoneE = e(context, sessionManager);
        final VersionMilestone versionMilestoneCopy = versionMilestoneE != null ? versionMilestoneE.copy((15 & 1) != 0 ? versionMilestoneE.f57092a : null, (15 & 2) != 0 ? versionMilestoneE.f57093b : versionMilestoneE.getSessionCount() + 1, (15 & 4) != 0 ? versionMilestoneE.f57094c : 0L, (15 & 8) != 0 ? versionMilestoneE.f57095d : sessionManager.getSessionStartTime(), (15 & 16) != 0 ? versionMilestoneE.f57096e : sessionManager.getSessionDurationMs(), (15 & 32) != 0 ? versionMilestoneE.f57097f : versionMilestoneE.getCurrentSessionDuration()) : null;
        BidMachineSharedPreferenceKt.INSTANCE.setCurrentVersionMilestone(context, versionMilestoneCopy);
        Logger.d("VersionManager", new b() { // from class: l7.a
            @Override // ga.b
            public final Object get() {
                return VersionManager.j(versionMilestoneCopy);
            }
        });
    }

    public VersionManager(@NotNull oc.a currentVersionProvider) {
        Intrinsics.checkNotNullParameter(currentVersionProvider, "currentVersionProvider");
        this.f57090a = currentVersionProvider;
    }

    public /* synthetic */ VersionManager(oc.a aVar, int i10, l lVar) {
        this((i10 & 1) != 0 ? new oc.a() { // from class: io.bidmachine.internal.version.VersionManager.1
            @Override // oc.a
            @NotNull
            public final Version invoke() {
                Version version = Version.f65002e.parseVersion("3.5.0");
                if (version != null) {
                    return version;
                }
                Logger.e("Unexpected version parsing error: 3.5.0");
                return new Version(0, 0, 0);
            }
        } : aVar);
    }
}
