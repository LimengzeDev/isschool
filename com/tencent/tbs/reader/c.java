package com.tencent.tbs.reader;

import android.content.Context;
import com.tencent.tbs.reader.ITbsReader;

public class c {
    public static final String b = "ReaderPluginPreLoad";
    protected ITbsReader.IReaderPlugin a;

    public c(Context context, ITbsReader iTbsReader) {
        this.a = null;
        if (iTbsReader != null) {
            this.a = iTbsReader.getReaderPlugin();
        }
        ITbsReader.IReaderPlugin iReaderPlugin = this.a;
        if (iReaderPlugin != null) {
            iReaderPlugin.initPlugin(context);
        }
    }

    public int a(Context context, String str) {
        ITbsReader.IReaderPlugin iReaderPlugin = this.a;
        if (iReaderPlugin != null) {
            return iReaderPlugin.downloadPlugin(context, str);
        }
        return 0;
    }

    public void a() {
        ITbsReader.IReaderPlugin iReaderPlugin = this.a;
        if (iReaderPlugin != null) {
            iReaderPlugin.destroy();
        }
    }
}