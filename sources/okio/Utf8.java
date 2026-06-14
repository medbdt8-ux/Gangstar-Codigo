package okio;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Utf8 {
    public static final boolean isIsoControl(int i10) {
        return (i10 >= 0 && i10 < 32) || (127 <= i10 && i10 < 160);
    }

    public static final boolean isUtf8Continuation(byte b10) {
        return (b10 & 192) == 128;
    }

    public static final int process2Utf8Bytes(@NotNull byte[] bArr, int i10, int i11, @NotNull oc.l yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i12 = i10 + 1;
        Integer numValueOf = Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT);
        if (i11 <= i12) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b10 = bArr[i10];
        byte b11 = bArr[i12];
        if ((b11 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        int i13 = (b11 ^ 3968) ^ (b10 << 6);
        if (i13 < 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        yield.invoke(Integer.valueOf(i13));
        return 2;
    }

    public static final int process3Utf8Bytes(@NotNull byte[] bArr, int i10, int i11, @NotNull oc.l yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i12 = i10 + 2;
        Integer numValueOf = Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT);
        if (i11 <= i12) {
            yield.invoke(numValueOf);
            int i13 = i10 + 1;
            return (i11 <= i13 || (bArr[i13] & 192) != 128) ? 1 : 2;
        }
        byte b10 = bArr[i10];
        byte b11 = bArr[i10 + 1];
        if ((b11 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b12 = bArr[i12];
        if ((b12 & 192) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        int i14 = ((b12 ^ (-123008)) ^ (b11 << 6)) ^ (b10 << 12);
        if (i14 < 2048) {
            yield.invoke(numValueOf);
            return 3;
        }
        if (55296 > i14 || i14 >= 57344) {
            yield.invoke(Integer.valueOf(i14));
            return 3;
        }
        yield.invoke(numValueOf);
        return 3;
    }

    public static final int process4Utf8Bytes(@NotNull byte[] bArr, int i10, int i11, @NotNull oc.l yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i12 = i10 + 3;
        Integer numValueOf = Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT);
        if (i11 <= i12) {
            yield.invoke(numValueOf);
            int i13 = i10 + 1;
            if (i11 <= i13 || (bArr[i13] & 192) != 128) {
                return 1;
            }
            int i14 = i10 + 2;
            return (i11 <= i14 || (bArr[i14] & 192) != 128) ? 2 : 3;
        }
        byte b10 = bArr[i10];
        byte b11 = bArr[i10 + 1];
        if ((b11 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b12 = bArr[i10 + 2];
        if ((b12 & 192) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        byte b13 = bArr[i12];
        if ((b13 & 192) != 128) {
            yield.invoke(numValueOf);
            return 3;
        }
        int i15 = (((b13 ^ 3678080) ^ (b12 << 6)) ^ (b11 << 12)) ^ (b10 << 18);
        if (i15 > 1114111) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (55296 <= i15 && i15 < 57344) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (i15 < 65536) {
            yield.invoke(numValueOf);
            return 4;
        }
        yield.invoke(Integer.valueOf(i15));
        return 4;
    }

    public static final void processUtf16Chars(@NotNull byte[] bArr, int i10, int i11, @NotNull oc.l yield) {
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i14 = i10;
        while (i14 < i11) {
            byte b10 = bArr[i14];
            if (b10 >= 0) {
                yield.invoke(Character.valueOf((char) b10));
                i14++;
                while (i14 < i11) {
                    byte b11 = bArr[i14];
                    if (b11 >= 0) {
                        i14++;
                        yield.invoke(Character.valueOf((char) b11));
                    }
                }
            } else {
                if ((b10 >> 5) == -2) {
                    int i15 = i14 + 1;
                    if (i11 > i15) {
                        byte b12 = bArr[i15];
                        if ((b12 & 192) == 128) {
                            int i16 = (b10 << 6) ^ (b12 ^ 3968);
                            yield.invoke(Character.valueOf(i16 < 128 ? (char) com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT : (char) i16));
                            kotlin.m mVar = kotlin.m.f77947a;
                        }
                    }
                    yield.invoke(Character.valueOf((char) com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                    kotlin.m mVar2 = kotlin.m.f77947a;
                } else if ((b10 >> 4) == -2) {
                    int i17 = i14 + 2;
                    if (i11 <= i17) {
                        yield.invoke(Character.valueOf((char) com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                        kotlin.m mVar3 = kotlin.m.f77947a;
                        int i18 = i14 + 1;
                        i12 = (i11 <= i18 || (bArr[i18] & 192) != 128) ? 1 : 2;
                    } else {
                        byte b13 = bArr[i14 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = bArr[i17];
                            if ((b14 & 192) == 128) {
                                int i19 = (b10 << 12) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                                yield.invoke(Character.valueOf((i19 >= 2048 && (55296 > i19 || i19 >= 57344)) ? (char) i19 : (char) com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                                kotlin.m mVar4 = kotlin.m.f77947a;
                                i12 = 3;
                            } else {
                                yield.invoke(Character.valueOf((char) com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                                kotlin.m mVar5 = kotlin.m.f77947a;
                            }
                        } else {
                            yield.invoke(Character.valueOf((char) com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                            kotlin.m mVar6 = kotlin.m.f77947a;
                        }
                    }
                } else if ((b10 >> 3) == -2) {
                    int i20 = i14 + 3;
                    if (i11 <= i20) {
                        yield.invoke(Character.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CHARACTER));
                        kotlin.m mVar7 = kotlin.m.f77947a;
                        int i21 = i14 + 1;
                        if (i11 > i21 && (bArr[i21] & 192) == 128) {
                            int i22 = i14 + 2;
                            i13 = (i11 <= i22 || (bArr[i22] & 192) != 128) ? 2 : 3;
                        }
                        i13 = 1;
                    } else {
                        byte b15 = bArr[i14 + 1];
                        if ((b15 & 192) == 128) {
                            byte b16 = bArr[i14 + 2];
                            if ((b16 & 192) == 128) {
                                byte b17 = bArr[i20];
                                if ((b17 & 192) == 128) {
                                    int i23 = (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << 12)) ^ (b10 << 18);
                                    if (i23 <= 1114111 && ((55296 > i23 || i23 >= 57344) && i23 >= 65536 && i23 != 65533)) {
                                        yield.invoke(Character.valueOf((char) ((i23 >>> 10) + com.applovin.shadow.okio.Utf8.HIGH_SURROGATE_HEADER)));
                                        yield.invoke(Character.valueOf((char) ((i23 & 1023) + com.applovin.shadow.okio.Utf8.LOG_SURROGATE_HEADER)));
                                    } else {
                                        yield.invoke(Character.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CHARACTER));
                                    }
                                    kotlin.m mVar8 = kotlin.m.f77947a;
                                    i13 = 4;
                                } else {
                                    yield.invoke(Character.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CHARACTER));
                                    kotlin.m mVar9 = kotlin.m.f77947a;
                                }
                            } else {
                                yield.invoke(Character.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CHARACTER));
                                kotlin.m mVar10 = kotlin.m.f77947a;
                            }
                        } else {
                            yield.invoke(Character.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CHARACTER));
                            kotlin.m mVar11 = kotlin.m.f77947a;
                            i13 = 1;
                        }
                    }
                    i14 += i13;
                } else {
                    yield.invoke(Character.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CHARACTER));
                    i14++;
                }
                i14 += i12;
            }
        }
    }

    public static final void processUtf8Bytes(@NotNull String str, int i10, int i11, @NotNull oc.l yield) {
        int i12;
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        while (i10 < i11) {
            char cCharAt2 = str.charAt(i10);
            if (Intrinsics.compare((int) cCharAt2, 128) < 0) {
                yield.invoke(Byte.valueOf((byte) cCharAt2));
                i10++;
                while (i10 < i11 && Intrinsics.compare((int) str.charAt(i10), 128) < 0) {
                    yield.invoke(Byte.valueOf((byte) str.charAt(i10)));
                    i10++;
                }
            } else {
                if (Intrinsics.compare((int) cCharAt2, 2048) < 0) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | 192)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 > cCharAt2 || cCharAt2 >= 57344) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    yield.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (Intrinsics.compare((int) cCharAt2, 56319) > 0 || i11 <= (i12 = i10 + 1) || 56320 > (cCharAt = str.charAt(i12)) || cCharAt >= 57344) {
                    yield.invoke(Byte.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_BYTE));
                } else {
                    int iCharAt = ((cCharAt2 << '\n') + str.charAt(i12)) - 56613888;
                    yield.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | 240)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                    i10 += 2;
                }
                i10++;
            }
        }
    }

    public static final void processUtf8CodePoints(@NotNull byte[] bArr, int i10, int i11, @NotNull oc.l yield) {
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i14 = i10;
        while (i14 < i11) {
            byte b10 = bArr[i14];
            if (b10 >= 0) {
                yield.invoke(Integer.valueOf(b10));
                i14++;
                while (i14 < i11) {
                    byte b11 = bArr[i14];
                    if (b11 >= 0) {
                        i14++;
                        yield.invoke(Integer.valueOf(b11));
                    }
                }
            } else {
                if ((b10 >> 5) == -2) {
                    int i15 = i14 + 1;
                    if (i11 > i15) {
                        byte b12 = bArr[i15];
                        if ((b12 & 192) == 128) {
                            int i16 = (b10 << 6) ^ (b12 ^ 3968);
                            yield.invoke(i16 < 128 ? Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT) : Integer.valueOf(i16));
                            kotlin.m mVar = kotlin.m.f77947a;
                        }
                    }
                    yield.invoke(Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                    kotlin.m mVar2 = kotlin.m.f77947a;
                } else if ((b10 >> 4) == -2) {
                    int i17 = i14 + 2;
                    if (i11 <= i17) {
                        yield.invoke(Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                        kotlin.m mVar3 = kotlin.m.f77947a;
                        int i18 = i14 + 1;
                        i12 = (i11 <= i18 || (bArr[i18] & 192) != 128) ? 1 : 2;
                    } else {
                        byte b13 = bArr[i14 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = bArr[i17];
                            if ((b14 & 192) == 128) {
                                int i19 = (b10 << 12) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                                yield.invoke((i19 >= 2048 && (55296 > i19 || i19 >= 57344)) ? Integer.valueOf(i19) : Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                                kotlin.m mVar4 = kotlin.m.f77947a;
                                i12 = 3;
                            } else {
                                yield.invoke(Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                                kotlin.m mVar5 = kotlin.m.f77947a;
                            }
                        } else {
                            yield.invoke(Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                            kotlin.m mVar6 = kotlin.m.f77947a;
                        }
                    }
                } else if ((b10 >> 3) == -2) {
                    int i20 = i14 + 3;
                    if (i11 <= i20) {
                        yield.invoke(Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                        kotlin.m mVar7 = kotlin.m.f77947a;
                        int i21 = i14 + 1;
                        if (i11 > i21 && (bArr[i21] & 192) == 128) {
                            int i22 = i14 + 2;
                            i13 = (i11 <= i22 || (bArr[i22] & 192) != 128) ? 2 : 3;
                        }
                        i13 = 1;
                    } else {
                        byte b15 = bArr[i14 + 1];
                        if ((b15 & 192) == 128) {
                            byte b16 = bArr[i14 + 2];
                            if ((b16 & 192) == 128) {
                                byte b17 = bArr[i20];
                                if ((b17 & 192) == 128) {
                                    int i23 = (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << 12)) ^ (b10 << 18);
                                    yield.invoke((i23 <= 1114111 && (55296 > i23 || i23 >= 57344) && i23 >= 65536) ? Integer.valueOf(i23) : Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                                    kotlin.m mVar8 = kotlin.m.f77947a;
                                    i13 = 4;
                                } else {
                                    yield.invoke(Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                                    kotlin.m mVar9 = kotlin.m.f77947a;
                                }
                            } else {
                                yield.invoke(Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                                kotlin.m mVar10 = kotlin.m.f77947a;
                            }
                        } else {
                            yield.invoke(Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                            kotlin.m mVar11 = kotlin.m.f77947a;
                            i13 = 1;
                        }
                    }
                    i14 += i13;
                } else {
                    yield.invoke(Integer.valueOf(com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT));
                    i14++;
                }
                i14 += i12;
            }
        }
    }

    public static final long size(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return size$default(str, 0, 0, 3, null);
    }

    public static /* synthetic */ long size$default(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return size(str, i10, i11);
    }

    public static final long size(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return size$default(str, i10, 0, 2, null);
    }

    public static final long size(@NotNull String str, int i10, int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 >= i10) {
            if (i11 > str.length()) {
                throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + str.length()).toString());
            }
            long j10 = 0;
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (cCharAt < 128) {
                    j10++;
                } else {
                    if (cCharAt < 2048) {
                        i12 = 2;
                    } else if (cCharAt < 55296 || cCharAt > 57343) {
                        i12 = 3;
                    } else {
                        int i13 = i10 + 1;
                        char cCharAt2 = i13 < i11 ? str.charAt(i13) : (char) 0;
                        if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                            j10++;
                            i10 = i13;
                        } else {
                            j10 += (long) 4;
                            i10 += 2;
                        }
                    }
                    j10 += (long) i12;
                }
                i10++;
            }
            return j10;
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
    }
}
