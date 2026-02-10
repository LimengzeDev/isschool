package com.xckj.fileselectorlibrary.utils.ui.zoonview;

import android.content.Context;

public class IcsScroller extends GingerScroller {
    public IcsScroller(Context context) {
        super(context);
    }

    @Override // com.xckj.fileselectorlibrary.utils.ui.zoonview.GingerScroller, com.xckj.fileselectorlibrary.utils.ui.zoonview.ScrollerProxy
    public boolean computeScrollOffset() {
        return this.mScroller.computeScrollOffset();
    }
}