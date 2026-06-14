package androidx.compose.foundation.text;

import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class KeyMappingKt {

    @NotNull
    private static final KeyMapping defaultKeyMapping;

    static {
        final KeyMapping keyMappingCommonKeyMapping = commonKeyMapping(new PropertyReference1Impl() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            @Nullable
            public Object get(@Nullable Object obj) {
                return Boolean.valueOf(KeyEvent_androidKt.m3072isCtrlPressedZmokQxo(((KeyEvent) obj).m3057unboximpl()));
            }
        });
        defaultKeyMapping = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$2$1
            @Override // androidx.compose.foundation.text.KeyMapping
            @Nullable
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo736mapZmokQxo(@NotNull android.view.KeyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                KeyCommand keyCommand = null;
                if (KeyEvent_androidKt.m3074isShiftPressedZmokQxo(event) && KeyEvent_androidKt.m3072isCtrlPressedZmokQxo(event)) {
                    long jM3068getKeyZmokQxo = KeyEvent_androidKt.m3068getKeyZmokQxo(event);
                    MappedKeys mappedKeys = MappedKeys.INSTANCE;
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo, mappedKeys.m759getDirectionLeftEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LEFT_WORD;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo, mappedKeys.m760getDirectionRightEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_RIGHT_WORD;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo, mappedKeys.m761getDirectionUpEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo, mappedKeys.m758getDirectionDownEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (KeyEvent_androidKt.m3072isCtrlPressedZmokQxo(event)) {
                    long jM3068getKeyZmokQxo2 = KeyEvent_androidKt.m3068getKeyZmokQxo(event);
                    MappedKeys mappedKeys2 = MappedKeys.INSTANCE;
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m759getDirectionLeftEK5gGoQ())) {
                        keyCommand = KeyCommand.LEFT_WORD;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m760getDirectionRightEK5gGoQ())) {
                        keyCommand = KeyCommand.RIGHT_WORD;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m761getDirectionUpEK5gGoQ())) {
                        keyCommand = KeyCommand.PREV_PARAGRAPH;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m758getDirectionDownEK5gGoQ())) {
                        keyCommand = KeyCommand.NEXT_PARAGRAPH;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m763getHEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m757getDeleteEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_NEXT_WORD;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m754getBackspaceEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_PREV_WORD;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m753getBackslashEK5gGoQ())) {
                        keyCommand = KeyCommand.DESELECT;
                    }
                } else if (KeyEvent_androidKt.m3074isShiftPressedZmokQxo(event)) {
                    long jM3068getKeyZmokQxo3 = KeyEvent_androidKt.m3068getKeyZmokQxo(event);
                    MappedKeys mappedKeys3 = MappedKeys.INSTANCE;
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m766getMoveHomeEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_HOME;
                    } else if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m765getMoveEndEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_END;
                    }
                }
                return keyCommand == null ? keyMappingCommonKeyMapping.mo736mapZmokQxo(event) : keyCommand;
            }
        };
    }

    @NotNull
    public static final KeyMapping commonKeyMapping(@NotNull final l shortcutModifier) {
        Intrinsics.checkNotNullParameter(shortcutModifier, "shortcutModifier");
        return new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt.commonKeyMapping.1
            @Override // androidx.compose.foundation.text.KeyMapping
            @Nullable
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo736mapZmokQxo(@NotNull android.view.KeyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (((Boolean) shortcutModifier.invoke(KeyEvent.m3051boximpl(event))).booleanValue() && KeyEvent_androidKt.m3074isShiftPressedZmokQxo(event)) {
                    if (Key.m2473equalsimpl0(KeyEvent_androidKt.m3068getKeyZmokQxo(event), MappedKeys.INSTANCE.m773getZEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (((Boolean) shortcutModifier.invoke(KeyEvent.m3051boximpl(event))).booleanValue()) {
                    long jM3068getKeyZmokQxo = KeyEvent_androidKt.m3068getKeyZmokQxo(event);
                    MappedKeys mappedKeys = MappedKeys.INSTANCE;
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo, mappedKeys.m755getCEK5gGoQ()) ? true : Key.m2473equalsimpl0(jM3068getKeyZmokQxo, mappedKeys.m764getInsertEK5gGoQ())) {
                        return KeyCommand.COPY;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo, mappedKeys.m771getVEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo, mappedKeys.m772getXEK5gGoQ())) {
                        return KeyCommand.CUT;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo, mappedKeys.m752getAEK5gGoQ())) {
                        return KeyCommand.SELECT_ALL;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo, mappedKeys.m773getZEK5gGoQ())) {
                        return KeyCommand.UNDO;
                    }
                    return null;
                }
                if (KeyEvent_androidKt.m3072isCtrlPressedZmokQxo(event)) {
                    return null;
                }
                if (KeyEvent_androidKt.m3074isShiftPressedZmokQxo(event)) {
                    long jM3068getKeyZmokQxo2 = KeyEvent_androidKt.m3068getKeyZmokQxo(event);
                    MappedKeys mappedKeys2 = MappedKeys.INSTANCE;
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m759getDirectionLeftEK5gGoQ())) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m760getDirectionRightEK5gGoQ())) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m761getDirectionUpEK5gGoQ())) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m758getDirectionDownEK5gGoQ())) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m768getPageUpEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m767getPageDownEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m766getMoveHomeEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m765getMoveEndEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo2, mappedKeys2.m764getInsertEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                long jM3068getKeyZmokQxo3 = KeyEvent_androidKt.m3068getKeyZmokQxo(event);
                MappedKeys mappedKeys3 = MappedKeys.INSTANCE;
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m759getDirectionLeftEK5gGoQ())) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m760getDirectionRightEK5gGoQ())) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m761getDirectionUpEK5gGoQ())) {
                    return KeyCommand.UP;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m758getDirectionDownEK5gGoQ())) {
                    return KeyCommand.DOWN;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m768getPageUpEK5gGoQ())) {
                    return KeyCommand.PAGE_UP;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m767getPageDownEK5gGoQ())) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m766getMoveHomeEK5gGoQ())) {
                    return KeyCommand.LINE_START;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m765getMoveEndEK5gGoQ())) {
                    return KeyCommand.LINE_END;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m762getEnterEK5gGoQ())) {
                    return KeyCommand.NEW_LINE;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m754getBackspaceEK5gGoQ())) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m757getDeleteEK5gGoQ())) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m769getPasteEK5gGoQ())) {
                    return KeyCommand.PASTE;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m756getCutEK5gGoQ())) {
                    return KeyCommand.CUT;
                }
                if (Key.m2473equalsimpl0(jM3068getKeyZmokQxo3, mappedKeys3.m770getTabEK5gGoQ())) {
                    return KeyCommand.TAB;
                }
                return null;
            }
        };
    }

    @NotNull
    public static final KeyMapping getDefaultKeyMapping() {
        return defaultKeyMapping;
    }
}
