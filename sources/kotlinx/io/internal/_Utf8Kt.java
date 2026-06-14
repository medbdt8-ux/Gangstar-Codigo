package kotlinx.io.internal;

import com.applovin.shadow.okio.Utf8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class _Utf8Kt {
    @NotNull
    public static final String commonToUtf8String(@NotNull byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i10;
        int i20 = 3;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (i19 < 0 || i11 > bArr.length || i19 > i11) {
            throw new IndexOutOfBoundsException("size=" + bArr.length + " beginIndex=" + i19 + " endIndex=" + i11);
        }
        char[] cArr = new char[i11 - i19];
        int i21 = 0;
        while (i19 < i11) {
            byte b10 = bArr[i19];
            if (b10 >= 0) {
                i17 = i21 + 1;
                cArr[i21] = (char) b10;
                i19++;
                while (i19 < i11) {
                    byte b11 = bArr[i19];
                    if (b11 < 0) {
                        break;
                    }
                    i19++;
                    cArr[i17] = (char) b11;
                    i17++;
                }
                m mVar = m.f77947a;
            } else if ((b10 >> 5) == -2) {
                int i22 = i19 + 1;
                if (i11 <= i22) {
                    i17 = i21 + 1;
                    cArr[i21] = (char) Utf8.REPLACEMENT_CODE_POINT;
                } else {
                    byte b12 = bArr[i22];
                    if ((b12 & 192) == 128) {
                        int i23 = (b10 << 6) ^ (b12 ^ 3968);
                        if (i23 < 128) {
                            i17 = i21 + 1;
                            cArr[i21] = (char) Utf8.REPLACEMENT_CODE_POINT;
                        } else {
                            i17 = i21 + 1;
                            cArr[i21] = (char) i23;
                        }
                        m mVar2 = m.f77947a;
                        i18 = 2;
                        i19 += i18;
                    } else {
                        i17 = i21 + 1;
                        cArr[i21] = (char) Utf8.REPLACEMENT_CODE_POINT;
                    }
                }
                m mVar3 = m.f77947a;
                i18 = 1;
                i19 += i18;
            } else {
                if ((b10 >> 4) == -2) {
                    int i24 = i19 + 2;
                    if (i11 <= i24) {
                        i14 = i21 + 1;
                        cArr[i21] = (char) Utf8.REPLACEMENT_CODE_POINT;
                        m mVar4 = m.f77947a;
                        int i25 = i19 + 1;
                        i16 = (i11 <= i25 || (bArr[i25] & 192) != 128) ? 1 : 2;
                    } else {
                        byte b13 = bArr[i19 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = bArr[i24];
                            if ((b14 & 192) == 128) {
                                int i26 = ((b14 ^ (-123008)) ^ (b13 << 6)) ^ (b10 << 12);
                                if (i26 < 2048) {
                                    i15 = i21 + 1;
                                    cArr[i21] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                } else if (55296 > i26 || i26 >= 57344) {
                                    char c10 = (char) i26;
                                    i15 = i21 + 1;
                                    cArr[i21] = c10;
                                } else {
                                    i15 = i21 + 1;
                                    cArr[i21] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                }
                                m mVar5 = m.f77947a;
                                i14 = i15;
                                i16 = i20;
                            } else {
                                i14 = i21 + 1;
                                cArr[i21] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                m mVar6 = m.f77947a;
                            }
                        } else {
                            i14 = i21 + 1;
                            cArr[i21] = (char) Utf8.REPLACEMENT_CODE_POINT;
                            m mVar7 = m.f77947a;
                        }
                    }
                    i19 += i16;
                    i21 = i14;
                } else {
                    if ((b10 >> 3) == -2) {
                        int i27 = i19 + 3;
                        if (i11 <= i27) {
                            i12 = i21 + 1;
                            cArr[i21] = Utf8.REPLACEMENT_CHARACTER;
                            m mVar8 = m.f77947a;
                            int i28 = i19 + 1;
                            if (i11 <= i28 || (bArr[i28] & 192) != 128) {
                                i20 = 1;
                            } else {
                                int i29 = i19 + 2;
                                if (i11 <= i29 || (bArr[i29] & 192) != 128) {
                                    i20 = 2;
                                }
                            }
                            i19 += i20;
                        } else {
                            byte b15 = bArr[i19 + 1];
                            if ((b15 & 192) == 128) {
                                byte b16 = bArr[i19 + 2];
                                if ((b16 & 192) == 128) {
                                    byte b17 = bArr[i27];
                                    if ((b17 & 192) == 128) {
                                        int i30 = (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << 12)) ^ (b10 << 18);
                                        if (i30 > 1114111) {
                                            i12 = i21 + 1;
                                            cArr[i21] = Utf8.REPLACEMENT_CHARACTER;
                                        } else if ((55296 > i30 || i30 >= 57344) && i30 >= 65536) {
                                            if (i30 != 65533) {
                                                cArr[i21] = (char) ((i30 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                                                i13 = i21 + 2;
                                                cArr[i21 + 1] = (char) ((i30 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                                            } else {
                                                cArr[i21] = Utf8.REPLACEMENT_CHARACTER;
                                                i13 = i21 + 1;
                                            }
                                            m mVar9 = m.f77947a;
                                            i12 = i13;
                                            i20 = 4;
                                        } else {
                                            i12 = i21 + 1;
                                            cArr[i21] = Utf8.REPLACEMENT_CHARACTER;
                                        }
                                        m mVar10 = m.f77947a;
                                        i20 = 4;
                                    } else {
                                        i12 = i21 + 1;
                                        cArr[i21] = Utf8.REPLACEMENT_CHARACTER;
                                        m mVar11 = m.f77947a;
                                        i20 = 3;
                                    }
                                    i19 += i20;
                                } else {
                                    i12 = i21 + 1;
                                    cArr[i21] = Utf8.REPLACEMENT_CHARACTER;
                                    m mVar12 = m.f77947a;
                                    i20 = 2;
                                    i19 += i20;
                                }
                            } else {
                                i12 = i21 + 1;
                                cArr[i21] = Utf8.REPLACEMENT_CHARACTER;
                                m mVar13 = m.f77947a;
                                i20 = 1;
                                i19 += i20;
                            }
                        }
                    } else {
                        i12 = i21 + 1;
                        cArr[i21] = Utf8.REPLACEMENT_CHARACTER;
                        i19++;
                    }
                    i21 = i12;
                }
                i20 = 3;
            }
            i21 = i17;
            i20 = 3;
        }
        return j.concatToString(cArr, 0, i21);
    }

    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        return commonToUtf8String(bArr, i10, i11);
    }

    public static final boolean isIsoControl(int i10) {
        return (i10 >= 0 && i10 < 32) || (127 <= i10 && i10 < 160);
    }

    public static final boolean isUtf8Continuation(byte b10) {
        return (b10 & 192) == 128;
    }

    public static final int process2Utf8Bytes(@NotNull byte[] bArr, int i10, int i11, @NotNull l yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i12 = i10 + 1;
        Integer numValueOf = Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT);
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

    public static final int process3Utf8Bytes(@NotNull byte[] bArr, int i10, int i11, @NotNull l yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i12 = i10 + 2;
        Integer numValueOf = Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT);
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

    public static final int process4Utf8Bytes(@NotNull byte[] bArr, int i10, int i11, @NotNull l yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i12 = i10 + 3;
        Integer numValueOf = Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT);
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

    public static final void processUtf16Chars(@NotNull byte[] bArr, int i10, int i11, @NotNull l yield) {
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
                            yield.invoke(Character.valueOf(i16 < 128 ? (char) Utf8.REPLACEMENT_CODE_POINT : (char) i16));
                            m mVar = m.f77947a;
                        }
                    }
                    yield.invoke(Character.valueOf((char) Utf8.REPLACEMENT_CODE_POINT));
                    m mVar2 = m.f77947a;
                } else if ((b10 >> 4) == -2) {
                    int i17 = i14 + 2;
                    if (i11 <= i17) {
                        yield.invoke(Character.valueOf((char) Utf8.REPLACEMENT_CODE_POINT));
                        m mVar3 = m.f77947a;
                        int i18 = i14 + 1;
                        i12 = (i11 <= i18 || (bArr[i18] & 192) != 128) ? 1 : 2;
                    } else {
                        byte b13 = bArr[i14 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = bArr[i17];
                            if ((b14 & 192) == 128) {
                                int i19 = (b10 << 12) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                                yield.invoke(Character.valueOf((i19 >= 2048 && (55296 > i19 || i19 >= 57344)) ? (char) i19 : (char) Utf8.REPLACEMENT_CODE_POINT));
                                m mVar4 = m.f77947a;
                                i12 = 3;
                            } else {
                                yield.invoke(Character.valueOf((char) Utf8.REPLACEMENT_CODE_POINT));
                                m mVar5 = m.f77947a;
                            }
                        } else {
                            yield.invoke(Character.valueOf((char) Utf8.REPLACEMENT_CODE_POINT));
                            m mVar6 = m.f77947a;
                        }
                    }
                } else if ((b10 >> 3) == -2) {
                    int i20 = i14 + 3;
                    if (i11 <= i20) {
                        yield.invoke(Character.valueOf(Utf8.REPLACEMENT_CHARACTER));
                        m mVar7 = m.f77947a;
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
                                        yield.invoke(Character.valueOf((char) ((i23 >>> 10) + Utf8.HIGH_SURROGATE_HEADER)));
                                        yield.invoke(Character.valueOf((char) ((i23 & 1023) + Utf8.LOG_SURROGATE_HEADER)));
                                    } else {
                                        yield.invoke(Character.valueOf(Utf8.REPLACEMENT_CHARACTER));
                                    }
                                    m mVar8 = m.f77947a;
                                    i13 = 4;
                                } else {
                                    yield.invoke(Character.valueOf(Utf8.REPLACEMENT_CHARACTER));
                                    m mVar9 = m.f77947a;
                                }
                            } else {
                                yield.invoke(Character.valueOf(Utf8.REPLACEMENT_CHARACTER));
                                m mVar10 = m.f77947a;
                            }
                        } else {
                            yield.invoke(Character.valueOf(Utf8.REPLACEMENT_CHARACTER));
                            m mVar11 = m.f77947a;
                            i13 = 1;
                        }
                    }
                    i14 += i13;
                } else {
                    yield.invoke(Character.valueOf(Utf8.REPLACEMENT_CHARACTER));
                    i14++;
                }
                i14 += i12;
            }
        }
    }

    public static final void processUtf8CodePoints(@NotNull byte[] bArr, int i10, int i11, @NotNull l yield) {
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
                            yield.invoke(i16 < 128 ? Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT) : Integer.valueOf(i16));
                            m mVar = m.f77947a;
                        }
                    }
                    yield.invoke(Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                    m mVar2 = m.f77947a;
                } else if ((b10 >> 4) == -2) {
                    int i17 = i14 + 2;
                    if (i11 <= i17) {
                        yield.invoke(Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                        m mVar3 = m.f77947a;
                        int i18 = i14 + 1;
                        i12 = (i11 <= i18 || (bArr[i18] & 192) != 128) ? 1 : 2;
                    } else {
                        byte b13 = bArr[i14 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = bArr[i17];
                            if ((b14 & 192) == 128) {
                                int i19 = (b10 << 12) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                                yield.invoke((i19 >= 2048 && (55296 > i19 || i19 >= 57344)) ? Integer.valueOf(i19) : Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                                m mVar4 = m.f77947a;
                                i12 = 3;
                            } else {
                                yield.invoke(Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                                m mVar5 = m.f77947a;
                            }
                        } else {
                            yield.invoke(Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                            m mVar6 = m.f77947a;
                        }
                    }
                } else if ((b10 >> 3) == -2) {
                    int i20 = i14 + 3;
                    if (i11 <= i20) {
                        yield.invoke(Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                        m mVar7 = m.f77947a;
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
                                    yield.invoke((i23 <= 1114111 && (55296 > i23 || i23 >= 57344) && i23 >= 65536) ? Integer.valueOf(i23) : Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                                    m mVar8 = m.f77947a;
                                    i13 = 4;
                                } else {
                                    yield.invoke(Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                                    m mVar9 = m.f77947a;
                                }
                            } else {
                                yield.invoke(Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                                m mVar10 = m.f77947a;
                            }
                        } else {
                            yield.invoke(Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                            m mVar11 = m.f77947a;
                            i13 = 1;
                        }
                    }
                    i14 += i13;
                } else {
                    yield.invoke(Integer.valueOf(Utf8.REPLACEMENT_CODE_POINT));
                    i14++;
                }
                i14 += i12;
            }
        }
    }
}
