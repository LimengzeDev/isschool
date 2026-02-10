package com.tencent.tbs.reader;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.tbs.logger.TBSLogger;
import com.tencent.tbs.reader.ITbsReader;

public class e {
    public static final String b = "TbsReaderCore";
    protected ITbsReader.IReaderCore a;

    public e(Context context, ITbsReader iTbsReader) {
        this.a = null;
        if (iTbsReader != null) {
            this.a = iTbsReader.getReaderCore();
        }
    }

    public int a(Context context, Bundle bundle, FrameLayout frameLayout, View view) {
        ITbsReader.IReaderCore iReaderCore = this.a;
        if (iReaderCore == null || bundle == null) {
            TBSLogger.e(b, "init failed!");
            return -1;
        }
        int openFile = iReaderCore.openFile(context, bundle, frameLayout, view);
        int i = openFile != 0 ? ITbsReader.TBS_READER_TYPE_SDK_OPEN_FILE_ERR : 1100;
        b i2 = b.i();
        i2.a(i, "ViewOpenFile:" + openFile, (Throwable) null);
        Log.i(b, "OpenFile result = " + openFile);
        TBSLogger.i(b, "OpenFile result = " + openFile);
        return openFile;
    }

    public void a() {
        ITbsReader.IReaderCore iReaderCore = this.a;
        if (iReaderCore != null) {
            iReaderCore.closeFile();
        }
    }

    public void a(Integer num, Integer num2) {
        ITbsReader.IReaderCore iReaderCore = this.a;
        if (iReaderCore != null) {
            iReaderCore.onSizeChanged(num, num2);
        }
    }

    public boolean a(Context context) {
        ITbsReader.IReaderCore iReaderCore = this.a;
        if (iReaderCore != null) {
            return iReaderCore.init(context);
        }
        return false;
    }

    public void b() {
        a();
        ITbsReader.IReaderCore iReaderCore = this.a;
        if (iReaderCore != null) {
            iReaderCore.destroy();
        }
        this.a = null;
    }
}