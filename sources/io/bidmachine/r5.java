package io.bidmachine;

import android.content.Context;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.BoolValue;
import com.explorestack.protobuf.adcom.Context;
import io.bidmachine.analytics.BidMachineAnalytics;
import io.bidmachine.core.TimeManager;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.sdk.ContextualData;
import io.bidmachine.protobuf.sdk.Session;
import io.bidmachine.utils.time.DateUtils;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
final class r5 {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f63535a;

        static {
            int[] iArr = new int[AdsType.values().length];
            f63535a = iArr;
            try {
                iArr[AdsType.Banner.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63535a[AdsType.Interstitial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63535a[AdsType.Rewarded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63535a[AdsType.Native.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    r5() {
    }

    private ContextualData.Builder i(AdsType adsType, String str, Map map) {
        try {
            final ContextualData.Builder mediatorName = ContextualData.newBuilder().setMediatorName(str);
            Utils.ifNotNull(adsType, new Executable() { // from class: io.bidmachine.k5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    r5.n(mediatorName, (AdsType) obj);
                }
            });
            ContextualData.ImpressionData.Builder builderJ = j(map);
            Objects.requireNonNull(mediatorName);
            Utils.ifNotNull(builderJ, new Executable() { // from class: io.bidmachine.l5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    mediatorName.setData((ContextualData.ImpressionData.Builder) obj);
                }
            });
            return mediatorName;
        } catch (Throwable unused) {
            return null;
        }
    }

    private ContextualData.ImpressionData.Builder j(Map map) {
        try {
            final ContextualData.ImpressionData.Builder builderNewBuilder = ContextualData.ImpressionData.newBuilder();
            Integer numConvertToIntOrDefault = Utils.convertToIntOrDefault(map.get("imimd"), null);
            Objects.requireNonNull(builderNewBuilder);
            Utils.ifNotNull(numConvertToIntOrDefault, new Executable() { // from class: io.bidmachine.m5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builderNewBuilder.setImimd(((Integer) obj).intValue());
                }
            });
            Utils.ifNotNull(Utils.convertToIntOrDefault(map.get("imd"), null), new Executable() { // from class: io.bidmachine.n5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builderNewBuilder.setImd(((Integer) obj).intValue());
                }
            });
            Utils.ifNotNull(Utils.convertToFloatOrDefault(map.get("imwp"), null), new Executable() { // from class: io.bidmachine.o5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builderNewBuilder.setImwp(((Float) obj).floatValue());
                }
            });
            Utils.ifNotNull(Utils.convertToFloatOrDefault(map.get("wp"), null), new Executable() { // from class: io.bidmachine.p5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builderNewBuilder.setWp(((Float) obj).floatValue());
                }
            });
            Utils.ifNotNull(map.get("imagency"), new Executable() { // from class: io.bidmachine.q5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    r5.o(builderNewBuilder, obj);
                }
            });
            Utils.ifNotNull(map.get("agency"), new Executable() { // from class: io.bidmachine.f5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    r5.p(builderNewBuilder, obj);
                }
            });
            Utils.ifNotNull(map.get("imcurl"), new Executable() { // from class: io.bidmachine.g5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    r5.q(builderNewBuilder, obj);
                }
            });
            Utils.ifNotNull(map.get("clcurl"), new Executable() { // from class: io.bidmachine.h5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    r5.r(builderNewBuilder, obj);
                }
            });
            return builderNewBuilder;
        } catch (Throwable unused) {
            return null;
        }
    }

    private Session.Builder k(Context context, AdsType adsType) {
        try {
            final Session.Builder sessionId = Session.newBuilder().setSessionId(SessionManager.get().getSessionId());
            Session.Context.Builder builderL = l(context, adsType);
            Objects.requireNonNull(sessionId);
            Utils.ifNotNull(builderL, new Executable() { // from class: io.bidmachine.e5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    sessionId.setContext((Session.Context.Builder) obj);
                }
            });
            return sessionId;
        } catch (Throwable unused) {
            return null;
        }
    }

    private Session.Context.Builder l(Context context, AdsType adsType) {
        try {
            Date date = new Date(k2.D(context));
            SessionManager sessionManager = SessionManager.get();
            final Session.Context.Builder retention = Session.Context.newBuilder().setSessionduration(sessionManager.getSessionDurationSec()).setLastSessionDuration(sessionManager.getLastSessionDurationSec()).setSc(SessionManager.get().getSessionCount()).setRetention(DateUtils.daysBetween(date, new Date(TimeManager.currentTimeMillis())));
            for (Map.Entry<String, Map<String, Object>> entry : BidMachineAnalytics.getImpData(m(adsType)).entrySet()) {
                Map<String, Object> value = entry.getValue();
                if (!value.isEmpty()) {
                    ContextualData.Builder builderI = i(adsType, entry.getKey(), value);
                    Objects.requireNonNull(retention);
                    Utils.ifNotNull(builderI, new Executable() { // from class: io.bidmachine.i5
                        @Override // io.bidmachine.Executable
                        public final void execute(Object obj) {
                            retention.addData((ContextualData.Builder) obj);
                        }
                    });
                }
            }
            Utils.ifNotNull(BidMachineAnalytics.getProperty("iap"), new Executable() { // from class: io.bidmachine.j5
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    r5.s(retention, obj);
                }
            });
            return retention;
        } catch (Throwable unused) {
            return null;
        }
    }

    private int m(AdsType adsType) {
        if (adsType == null) {
            return 0;
        }
        int i10 = a.f63535a[adsType.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 4;
                    if (i10 != 4) {
                        return 0;
                    }
                }
            }
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(ContextualData.Builder builder, AdsType adsType) {
        builder.setPlacement(adsType.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(ContextualData.ImpressionData.Builder builder, Object obj) {
        builder.setImagency(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p(ContextualData.ImpressionData.Builder builder, Object obj) {
        builder.setAgency(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(ContextualData.ImpressionData.Builder builder, Object obj) {
        builder.setImcurl(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(ContextualData.ImpressionData.Builder builder, Object obj) {
        builder.setClcurl(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(Session.Context.Builder builder, Object obj) {
        if (obj instanceof Boolean) {
            builder.setIap(BoolValue.of(((Boolean) obj).booleanValue()));
        }
    }

    void g(Context context, Context.User.Builder builder, AdsType adsType) {
        Session.Builder builderK = k(context, adsType);
        if (builderK != null) {
            builder.addExtProto(Any.pack(builderK.build()));
        }
    }

    void h(android.content.Context context, RequestTokenPayload.Builder builder, AdsType adsType) {
        Session.Builder builderK = k(context, adsType);
        if (builderK != null) {
            builder.setSession(builderK);
        }
    }
}
