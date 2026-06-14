package com.moloco.sdk.acm.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@TypeConverters({com.moloco.sdk.acm.db.a.class})
@Database(entities = {b.class}, version = 1)
public abstract class MetricsDb extends RoomDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f47706a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile MetricsDb f47707b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public final MetricsDb a(Context context) {
            try {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return (MetricsDb) Room.databaseBuilder(applicationContext, MetricsDb.class, "metrics-db").build();
            } catch (Exception e10) {
                throw new IllegalStateException("Database creation failed", e10);
            }
        }

        @NotNull
        public final MetricsDb b(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            MetricsDb metricsDb = MetricsDb.f47707b;
            if (metricsDb == null) {
                synchronized (this) {
                    metricsDb = MetricsDb.f47707b;
                    if (metricsDb == null) {
                        MetricsDb metricsDbA = MetricsDb.f47706a.a(context);
                        MetricsDb.f47707b = metricsDbA;
                        metricsDb = metricsDbA;
                    }
                }
            }
            return metricsDb;
        }

        public a() {
        }
    }

    @NotNull
    public abstract d b();
}
