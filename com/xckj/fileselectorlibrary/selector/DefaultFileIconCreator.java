package com.xckj.fileselectorlibrary.selector;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.selector.FileSelectorView;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class DefaultFileIconCreator implements FileSelectorView.FileIconCreator {
    private Context context;
    private Map<String, BitmapDrawable> savedFileIconMap = new HashMap();

    public DefaultFileIconCreator(Context context) {
        this.context = context;
    }

    @Override // com.xckj.fileselectorlibrary.selector.FileSelectorView.FileIconCreator
    public Drawable getIcon(File file) {
        if (file == null) {
            return this.context.getResources().getDrawable(R.drawable.is_folder_back);
        }
        if (file.isDirectory()) {
            return this.context.getResources().getDrawable(R.drawable.folder);
        }
        file.getName().substring(file.getName().lastIndexOf(".") + 1).toUpperCase();
        int fileTypeImageId = FileSelectorUtil.getFileTypeImageId(file.getName());
        if (Build.VERSION.SDK_INT >= 21) {
            return (BitmapDrawable) this.context.getDrawable(fileTypeImageId);
        }
        return (BitmapDrawable) this.context.getResources().getDrawable(fileTypeImageId);
    }
}