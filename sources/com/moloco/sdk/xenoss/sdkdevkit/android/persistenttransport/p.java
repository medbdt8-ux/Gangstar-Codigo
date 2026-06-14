package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.work.Configuration;
import androidx.work.Operation;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.google.common.util.concurrent.k0;
import com.moloco.sdk.internal.MolocoLogger;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkManager f52780a;

    public p(@NotNull Context context) {
        WorkManager workManagerB;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            workManagerB = a(context);
        } catch (IllegalStateException e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "WorkManager not initialized already, performing initialization", e10, false, 8, null);
            workManagerB = b(context);
        }
        this.f52780a = workManagerB;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.o
    @NotNull
    public Operation a(@NotNull WorkRequest workRequest) {
        Intrinsics.checkNotNullParameter(workRequest, "workRequest");
        Operation operationEnqueue = this.f52780a.enqueue(workRequest);
        Intrinsics.checkNotNullExpressionValue(operationEnqueue, "enqueue(...)");
        return operationEnqueue;
    }

    public final WorkManager b(Context context) {
        Configuration configurationBuild = new Configuration.Builder().build();
        Intrinsics.checkNotNullExpressionValue(configurationBuild, "build(...)");
        try {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "Trying to initialize work manager as one is not already available", null, false, 12, null);
            try {
                WorkManager.initialize(context, configurationBuild);
            } catch (IllegalStateException e10) {
                e = e10;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "WorkManager initialized already at this point, retrieving instance", e, false, 8, null);
            }
        } catch (IllegalStateException e11) {
            e = e11;
        }
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "Trying to retrieve work manager instance", null, false, 12, null);
        try {
            return a(context);
        } catch (IllegalStateException e12) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "WorkManager instance couldn't be re-initialized, cannot provide WorkManager", null, false, 12, null);
            throw new IllegalStateException("Cannot provide MolocoWorkManager. Failed to re-initialize WorkManager", e12);
        }
    }

    @VisibleForTesting(otherwise = 5)
    @NotNull
    public final k0 a(@NotNull UUID id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        k0 workInfoById = this.f52780a.getWorkInfoById(id2);
        Intrinsics.checkNotNullExpressionValue(workInfoById, "getWorkInfoById(...)");
        return workInfoById;
    }

    public final WorkManager a(Context context) {
        WorkManager workManager = WorkManager.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(workManager, "getInstance(...)");
        return workManager;
    }
}
