package com.tencent.tbs.reader;

import android.content.Context;
import java.util.Map;

public interface ITbsReaderEntry {
    boolean canAutoUpdate();

    Object createTbsReader(Context context, Integer num, Object obj);

    void initRuntimeEnvironment();

    void initSettings(Map map);

    boolean isSupportCurrentPlatform();

    boolean isSupportExt(int i, String str);

    void setSdkVersionCode(int i);

    void setSdkVersionName(String str);
}