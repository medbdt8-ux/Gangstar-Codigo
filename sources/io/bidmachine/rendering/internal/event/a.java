package io.bidmachine.rendering.internal.event;

import android.text.TextUtils;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.model.EventTaskParams;
import io.bidmachine.rendering.model.EventTaskType;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.PrivacySheetParamsParser;
import io.bidmachine.util.UtilsKt;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.r;
import kotlin.text.j;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0873a f63945c = new C0873a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f63946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f63947b;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.event.a$a, reason: collision with other inner class name */
    public static final class C0873a {
        public /* synthetic */ C0873a(l lVar) {
            this();
        }

        private C0873a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63948a;

        static {
            int[] iArr = new int[EventTaskType.values().length];
            try {
                iArr[EventTaskType.Track.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EventTaskType.Open.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EventTaskType.NotifyOpen.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EventTaskType.Skip.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EventTaskType.Close.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EventTaskType.Mute.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EventTaskType.UnMute.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EventTaskType.Repeat.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EventTaskType.Show.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EventTaskType.Hide.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EventTaskType.Progress.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EventTaskType.Schedule.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EventTaskType.Start.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EventTaskType.LockVisibility.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EventTaskType.UnlockVisibility.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EventTaskType.SimulateClick.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EventTaskType.OpenPrivacySheet.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EventTaskType.ToggleStateGroups.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EventTaskType.Expand.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EventTaskType.Collapse.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            f63948a = iArr;
        }
    }

    public a(f eventTaskExecutor, String sourceName) {
        Intrinsics.checkNotNullParameter(eventTaskExecutor, "eventTaskExecutor");
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        this.f63946a = eventTaskExecutor;
        this.f63947b = sourceName;
    }

    private final void b(EventType eventType, EventTaskType eventTaskType) {
        t(eventType, eventTaskType);
        this.f63946a.b();
    }

    private final void c(EventType eventType, EventTaskType eventTaskType, Object obj) {
        String string = obj != null ? obj.toString() : null;
        if (string == null || j.isBlank(string)) {
            e(eventType, eventTaskType, "value");
            return;
        }
        PrivacySheetParams json = PrivacySheetParamsParser.parseJson(string);
        if (json == null) {
            e(eventType, eventTaskType, "value");
        } else {
            o(eventType, eventTaskType, "%s", string);
            this.f63946a.a(json);
        }
    }

    private final void d(EventType eventType, EventTaskType eventTaskType, Object obj, Object... objArr) {
        String strA = a(obj, Arrays.copyOf(objArr, objArr.length));
        if (strA == null || j.isBlank(strA)) {
            e(eventType, eventTaskType, "notify open url");
        } else {
            o(eventType, eventTaskType, "%s", strA);
            this.f63946a.d(strA);
        }
    }

    private final void e(EventType eventType, EventTaskType eventTaskType, String str) {
        n.a("Event", "Could not find required params (" + str + ") for execute task (" + eventType + ", " + eventTaskType + ')', new Object[0]);
    }

    private final void f(EventType eventType, EventTaskType eventTaskType, String str, Object obj) {
        Long longOrDefault$default;
        long jLongValue = (obj == null || (longOrDefault$default = UtilsKt.toLongOrDefault$default(obj, null, 1, null)) == null) ? Long.MIN_VALUE : longOrDefault$default.longValue();
        if (jLongValue < 0) {
            e(eventType, eventTaskType, "schedule time");
        } else {
            o(eventType, eventTaskType, "target - %s, timeMs - %s", str, Long.valueOf(jLongValue));
            this.f63946a.a(str, jLongValue);
        }
    }

    private final void g(EventType eventType, EventTaskType eventTaskType, String str, Object obj, Object... objArr) {
        Boolean booleanOrDefault$default = UtilsKt.toBooleanOrDefault$default(obj, null, 1, null);
        if (booleanOrDefault$default == null && objArr.length != 0) {
            booleanOrDefault$default = UtilsKt.toBooleanOrDefault$default(objArr[0], null, 1, null);
        }
        if (booleanOrDefault$default == null) {
            e(eventType, eventTaskType, "visibility value");
        } else {
            o(eventType, eventTaskType, "target - %s, lockVisibility - %s", str, booleanOrDefault$default);
            this.f63946a.a(str, booleanOrDefault$default.booleanValue());
        }
    }

    private final void h(EventType eventType, EventTaskType eventTaskType, String str, Object... objArr) {
        o(eventType, eventTaskType, "target - %s", str);
        f fVar = this.f63946a;
        Object objFirstOrNull = kotlin.collections.n.firstOrNull(objArr);
        fVar.a(str, objFirstOrNull != null ? UtilsKt.toIntOrDefault$default(objFirstOrNull, null, 1, null) : null);
    }

    private final void i(EventType eventType, EventTaskType eventTaskType) {
        t(eventType, eventTaskType);
        this.f63946a.a();
    }

    private final void j(EventType eventType, EventTaskType eventTaskType, Object obj) {
        String string = obj != null ? obj.toString() : null;
        if (string == null || j.isBlank(string)) {
            e(eventType, eventTaskType, "state groups value");
        } else {
            o(eventType, eventTaskType, "%s", string);
            this.f63946a.a(string);
        }
    }

    private final void k(EventType eventType, EventTaskType eventTaskType, Object obj, Object... objArr) {
        String strA = a(obj, Arrays.copyOf(objArr, objArr.length));
        if (strA == null || j.isBlank(strA)) {
            e(eventType, eventTaskType, "open url");
        } else {
            o(eventType, eventTaskType, "%s", strA);
            this.f63946a.b(strA);
        }
    }

    private final void l(EventType eventType, EventTaskType eventTaskType, String str) {
        o(eventType, eventTaskType, "target - %s", str);
        this.f63946a.c(str);
    }

    private final void m(EventType eventType, EventTaskType eventTaskType, String str, Object obj) {
        String string;
        if (obj == null || (string = obj.toString()) == null) {
            return;
        }
        o(eventType, eventTaskType, "target - %s, value - %s", str, string);
        this.f63946a.a(str, string);
    }

    private final void n(EventType eventType, EventTaskType eventTaskType, String str, Object obj, Object... objArr) {
        try {
            switch (b.f63948a[eventTaskType.ordinal()]) {
                case 1:
                    q(eventType, eventTaskType, obj);
                    break;
                case 2:
                    k(eventType, eventTaskType, obj, Arrays.copyOf(objArr, objArr.length));
                    break;
                case 3:
                    d(eventType, eventTaskType, obj, Arrays.copyOf(objArr, objArr.length));
                    break;
                case 4:
                    w(eventType, eventTaskType);
                    break;
                case 5:
                    b(eventType, eventTaskType);
                    break;
                case 6:
                    s(eventType, eventTaskType, str, Arrays.copyOf(objArr, objArr.length));
                    break;
                case 7:
                    y(eventType, eventTaskType, str, Arrays.copyOf(objArr, objArr.length));
                    break;
                case 8:
                    l(eventType, eventTaskType, str);
                    break;
                case 9:
                    x(eventType, eventTaskType, str, Arrays.copyOf(objArr, objArr.length));
                    break;
                case 10:
                    h(eventType, eventTaskType, str, Arrays.copyOf(objArr, objArr.length));
                    break;
                case 11:
                    v(eventType, eventTaskType, str, Arrays.copyOf(objArr, objArr.length));
                    break;
                case 12:
                    f(eventType, eventTaskType, str, obj);
                    break;
                case 13:
                    m(eventType, eventTaskType, str, obj);
                    break;
                case 14:
                    g(eventType, eventTaskType, str, obj, Arrays.copyOf(objArr, objArr.length));
                    break;
                case 15:
                    u(eventType, eventTaskType, str);
                    break;
                case 16:
                    r(eventType, eventTaskType, str);
                    break;
                case 17:
                    c(eventType, eventTaskType, obj);
                    break;
                case 18:
                    j(eventType, eventTaskType, obj);
                    break;
                case 19:
                    p(eventType, eventTaskType);
                    break;
                case 20:
                    i(eventType, eventTaskType);
                    break;
            }
        } catch (Throwable th) {
            n.b(th);
        }
    }

    private final void o(EventType eventType, EventTaskType eventTaskType, String str, Object... objArr) {
        if (n.a()) {
            if (str == null) {
                n.b("Event", "Event - " + eventType.getKey() + " (source - " + this.f63947b + "), Task - " + eventTaskType.getKey(), new Object[0]);
                return;
            }
            try {
                r rVar = r.f77944a;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                n.b("Event", "Event - " + eventType.getKey() + " (source - " + this.f63947b + "), Task - " + eventTaskType.getKey() + " (" + str2 + ')', new Object[0]);
            } catch (Throwable th) {
                n.b(th);
            }
        }
    }

    private final void p(EventType eventType, EventTaskType eventTaskType) {
        t(eventType, eventTaskType);
        this.f63946a.c();
    }

    private final void q(EventType eventType, EventTaskType eventTaskType, Object obj) {
        String string = obj != null ? obj.toString() : null;
        if (string == null || j.isBlank(string)) {
            e(eventType, eventTaskType, "track url");
        } else {
            o(eventType, eventTaskType, "%s", string);
            this.f63946a.g(string);
        }
    }

    private final void r(EventType eventType, EventTaskType eventTaskType, String str) {
        o(eventType, eventTaskType, "target - %s", str);
        this.f63946a.f(str);
    }

    private final void s(EventType eventType, EventTaskType eventTaskType, String str, Object... objArr) {
        o(eventType, eventTaskType, "target - %s", str);
        f fVar = this.f63946a;
        Object objFirstOrNull = kotlin.collections.n.firstOrNull(objArr);
        fVar.c(str, objFirstOrNull != null ? UtilsKt.toIntOrDefault$default(objFirstOrNull, null, 1, null) : null);
    }

    private final void t(EventType eventType, EventTaskType eventTaskType) {
        o(eventType, eventTaskType, null, new Object[0]);
    }

    private final void u(EventType eventType, EventTaskType eventTaskType, String str) {
        o(eventType, eventTaskType, "target - %s", str);
        this.f63946a.e(str);
    }

    private final void v(EventType eventType, EventTaskType eventTaskType, String str, Object... objArr) {
        if (objArr.length < 2) {
            e(eventType, eventTaskType, "progress parameters");
            return;
        }
        Long longOrDefault$default = UtilsKt.toLongOrDefault$default(objArr[0], null, 1, null);
        long jLongValue = longOrDefault$default != null ? longOrDefault$default.longValue() : Long.MIN_VALUE;
        Long longOrDefault$default2 = UtilsKt.toLongOrDefault$default(objArr[1], null, 1, null);
        long jLongValue2 = longOrDefault$default2 != null ? longOrDefault$default2.longValue() : Long.MIN_VALUE;
        if (jLongValue < 1 || jLongValue2 < 0) {
            e(eventType, eventTaskType, "maxProgressMs, currentProgressMs");
        } else {
            this.f63946a.a(str, jLongValue, jLongValue2, (jLongValue2 * 100.0f) / jLongValue);
        }
    }

    private final void w(EventType eventType, EventTaskType eventTaskType) {
        t(eventType, eventTaskType);
        this.f63946a.e();
    }

    private final void x(EventType eventType, EventTaskType eventTaskType, String str, Object... objArr) {
        o(eventType, eventTaskType, "target - %s", str);
        f fVar = this.f63946a;
        Object objFirstOrNull = kotlin.collections.n.firstOrNull(objArr);
        fVar.b(str, objFirstOrNull != null ? UtilsKt.toIntOrDefault$default(objFirstOrNull, null, 1, null) : null);
    }

    private final void y(EventType eventType, EventTaskType eventTaskType, String str, Object... objArr) {
        o(eventType, eventTaskType, "target - %s", str);
        f fVar = this.f63946a;
        Object objFirstOrNull = kotlin.collections.n.firstOrNull(objArr);
        fVar.d(str, objFirstOrNull != null ? UtilsKt.toIntOrDefault$default(objFirstOrNull, null, 1, null) : null);
    }

    @Override // io.bidmachine.rendering.internal.event.d
    public void a(EventType eventType, EventTaskParams eventTaskParams, Object... params) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventTaskParams, "eventTaskParams");
        Intrinsics.checkNotNullParameter(params, "params");
        n(eventType, eventTaskParams.getEventTaskType(), eventTaskParams.getTarget(), eventTaskParams.getValue(), Arrays.copyOf(params, params.length));
    }

    private final String a(Object obj, Object... objArr) {
        String string = obj != null ? obj.toString() : null;
        if (!TextUtils.isEmpty(string) || objArr.length == 0) {
            return string;
        }
        Object obj2 = objArr[0];
        if (obj2 != null) {
            return obj2.toString();
        }
        return null;
    }
}
