package com.moloco.sdk.internal.services.init;

import android.net.Uri;
import com.moloco.sdk.MetricsRequest;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.init.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d;
import io.ktor.http.ContentType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d f49443b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49444a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.f49357g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.f49352a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.f49353b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.f49354c.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.f49355e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[b.f49356f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f49444a = iArr;
        }
    }

    public n(@NotNull String endpoint, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d httpRequestClient) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(httpRequestClient, "httpRequestClient");
        this.f49442a = endpoint;
        this.f49443b = httpRequestClient;
    }

    @Override // com.moloco.sdk.internal.services.init.k
    @Nullable
    public Object a(long j10, @NotNull jc.c<? super kotlin.m> cVar) {
        MolocoLogger molocoLogger;
        try {
            molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.debug$default(molocoLogger, "InitTrackingApi", "Reporting InitTracking success", false, 4, null);
        } catch (Exception e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Failed to send notifySuccess post request", e10, false, 8, null);
        }
        if (this.f49442a.length() == 0) {
            MolocoLogger.debug$default(molocoLogger, "InitTrackingApi", "SDK InitTracking disabled", false, 4, null);
            return kotlin.m.f77947a;
        }
        Uri uriBuild = Uri.parse(this.f49442a).buildUpon().build();
        com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d dVar = this.f49443b;
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        d.a.a(dVar, string, a(j10), ContentType.a.f69277a.getProtoBuf(), null, 8, null);
        return kotlin.m.f77947a;
    }

    @Override // com.moloco.sdk.internal.services.init.k
    @Nullable
    public Object a(@NotNull i iVar, long j10, @NotNull jc.c<? super kotlin.m> cVar) {
        try {
            if (iVar instanceof i.a) {
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Reporting InitTracking client failure: " + ((i.a) iVar).a(), false, 4, null);
            } else {
                if (!(iVar instanceof i.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Reporting InitTracking server failure: " + ((i.b) iVar).a(), false, 4, null);
            }
        } catch (Exception e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Failed to send notifyFailure post request", e10, false, 8, null);
        }
        if (this.f49442a.length() == 0) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InitTrackingApi", "SDK InitTracking disabled", false, 4, null);
            return kotlin.m.f77947a;
        }
        Uri uriBuild = Uri.parse(this.f49442a).buildUpon().build();
        byte[] bArrA = a(iVar, j10);
        com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d dVar = this.f49443b;
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        d.a.a(dVar, string, bArrA, ContentType.a.f69277a.getProtoBuf(), null, 8, null);
        return kotlin.m.f77947a;
    }

    public final byte[] a(long j10) {
        MetricsRequest.SDKInitTrackingRequest.a aVarNewBuilder = MetricsRequest.SDKInitTrackingRequest.newBuilder();
        aVarNewBuilder.setLatencyMs(j10);
        aVarNewBuilder.setSuccess((MetricsRequest.SDKInitSuccessTrackingRequest) MetricsRequest.SDKInitSuccessTrackingRequest.newBuilder().build());
        byte[] byteArray = ((MetricsRequest.SDKInitTrackingRequest) aVarNewBuilder.build()).toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final byte[] a(i iVar, long j10) {
        MetricsRequest.SDKInitTrackingRequest.a aVarNewBuilder = MetricsRequest.SDKInitTrackingRequest.newBuilder();
        MetricsRequest.SDKInitFailureTrackingRequest.a aVarNewBuilder2 = MetricsRequest.SDKInitFailureTrackingRequest.newBuilder();
        if (iVar instanceof i.a) {
            MetricsRequest.SDKInitFailureTrackingRequest.ClientError.a aVarNewBuilder3 = MetricsRequest.SDKInitFailureTrackingRequest.ClientError.newBuilder();
            aVarNewBuilder3.setClientFailureType(a(((i.a) iVar).a()));
            aVarNewBuilder2.setClientError((MetricsRequest.SDKInitFailureTrackingRequest.ClientError) aVarNewBuilder3.build());
        } else if (iVar instanceof i.b) {
            MetricsRequest.SDKInitFailureTrackingRequest.ServerError.a aVarNewBuilder4 = MetricsRequest.SDKInitFailureTrackingRequest.ServerError.newBuilder();
            aVarNewBuilder4.setServerHttpStatus(((i.b) iVar).a());
            aVarNewBuilder2.setServerError((MetricsRequest.SDKInitFailureTrackingRequest.ServerError) aVarNewBuilder4.build());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        aVarNewBuilder.setFailure((MetricsRequest.SDKInitFailureTrackingRequest) aVarNewBuilder2.build());
        aVarNewBuilder.setLatencyMs(j10);
        byte[] byteArray = ((MetricsRequest.SDKInitTrackingRequest) aVarNewBuilder.build()).toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final MetricsRequest.SDKInitFailureTrackingRequest.ClientError.ClientErrorTypes a(b bVar) {
        switch (a.f49444a[bVar.ordinal()]) {
            case 1:
                return MetricsRequest.SDKInitFailureTrackingRequest.ClientError.ClientErrorTypes.UNKNOWN;
            case 2:
                return MetricsRequest.SDKInitFailureTrackingRequest.ClientError.ClientErrorTypes.HTTP_REQUEST_TIMEOUT;
            case 3:
                return MetricsRequest.SDKInitFailureTrackingRequest.ClientError.ClientErrorTypes.HTTP_UKNOWN_HOST;
            case 4:
                return MetricsRequest.SDKInitFailureTrackingRequest.ClientError.ClientErrorTypes.HTTP_SOCKET;
            case 5:
                return MetricsRequest.SDKInitFailureTrackingRequest.ClientError.ClientErrorTypes.HTTP_SSL_ERROR;
            case 6:
                return MetricsRequest.SDKInitFailureTrackingRequest.ClientError.ClientErrorTypes.ANDROID_WORK_MANAGER_ISSUE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
