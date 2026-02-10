package com.xiaomi.push;

import android.content.Context;
import java.util.List;

public class ds extends com.xiaomi.clientreport.processor.b {
    public ds(Context context) {
        super(context);
    }

    @Override // com.xiaomi.clientreport.processor.b
    public void a(List<String> list) {
        dt.a(this.a, list);
    }
}