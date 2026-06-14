package com.moloco.sdk.internal.services.events;

import com.google.protobuf.GeneratedMessageLite;
import com.moloco.sdk.UserIntent;
import com.moloco.sdk.internal.services.E;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49329a;

        static {
            int[] iArr = new int[a.AbstractC0733a.c.EnumC0735a.values().length];
            try {
                iArr[a.AbstractC0733a.c.EnumC0735a.f52715a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.AbstractC0733a.c.EnumC0735a.f52716b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.AbstractC0733a.c.EnumC0735a.f52717c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.AbstractC0733a.c.EnumC0735a.f52718e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.AbstractC0733a.c.EnumC0735a.f52719f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[a.AbstractC0733a.c.EnumC0735a.f52720g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[a.AbstractC0733a.c.EnumC0735a.f52721h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[a.AbstractC0733a.c.EnumC0735a.f52722i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[a.AbstractC0733a.c.EnumC0735a.f52723j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f49329a = iArr;
        }
    }

    @NotNull
    public static final UserIntent.UserAdInteractionExt.Button.Type a(@NotNull a.AbstractC0733a.c.EnumC0735a enumC0735a) {
        Intrinsics.checkNotNullParameter(enumC0735a, "<this>");
        switch (a.f49329a[enumC0735a.ordinal()]) {
            case 1:
                return UserIntent.UserAdInteractionExt.Button.Type.NONE;
            case 2:
                return UserIntent.UserAdInteractionExt.Button.Type.CLOSE;
            case 3:
                return UserIntent.UserAdInteractionExt.Button.Type.SKIP;
            case 4:
                return UserIntent.UserAdInteractionExt.Button.Type.DEC_SKIP;
            case 5:
                return UserIntent.UserAdInteractionExt.Button.Type.MUTE;
            case 6:
                return UserIntent.UserAdInteractionExt.Button.Type.UNMUTE;
            case 7:
                return UserIntent.UserAdInteractionExt.Button.Type.CTA;
            case 8:
                return UserIntent.UserAdInteractionExt.Button.Type.REPLAY;
            case 9:
                return UserIntent.UserAdInteractionExt.Button.Type.AD_BADGE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final UserIntent.UserAdInteractionExt.Position a(@NotNull a.AbstractC0733a.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        UserIntent.UserAdInteractionExt.Position.a aVarNewBuilder = UserIntent.UserAdInteractionExt.Position.newBuilder();
        aVarNewBuilder.setX(fVar.c());
        aVarNewBuilder.setY(fVar.d());
        GeneratedMessageLite generatedMessageLiteBuild = aVarNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
        return (UserIntent.UserAdInteractionExt.Position) generatedMessageLiteBuild;
    }

    @NotNull
    public static final UserIntent.UserAdInteractionExt.Size a(@NotNull a.AbstractC0733a.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        UserIntent.UserAdInteractionExt.Size.a aVarNewBuilder = UserIntent.UserAdInteractionExt.Size.newBuilder();
        aVarNewBuilder.setW(gVar.d());
        aVarNewBuilder.setH(gVar.c());
        GeneratedMessageLite generatedMessageLiteBuild = aVarNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
        return (UserIntent.UserAdInteractionExt.Size) generatedMessageLiteBuild;
    }

    @NotNull
    public static final UserIntent.UserAdInteractionExt.Size a(@NotNull E e10) {
        Intrinsics.checkNotNullParameter(e10, "<this>");
        UserIntent.UserAdInteractionExt.Size.a aVarNewBuilder = UserIntent.UserAdInteractionExt.Size.newBuilder();
        aVarNewBuilder.setW(e10.m());
        aVarNewBuilder.setH(e10.k());
        GeneratedMessageLite generatedMessageLiteBuild = aVarNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
        return (UserIntent.UserAdInteractionExt.Size) generatedMessageLiteBuild;
    }
}
