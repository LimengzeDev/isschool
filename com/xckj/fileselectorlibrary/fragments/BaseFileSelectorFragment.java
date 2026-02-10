package com.xckj.fileselectorlibrary.fragments;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.xckj.fileselectorlibrary.model.FileInfo;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import java.util.List;

public abstract class BaseFileSelectorFragment extends Fragment {

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnRecyclerItemClickListener {
        void onItemClick(int i, List<FileInfo> list);
    }

    public void onFileSelected(FileInfo fileInfo) {
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("path", fileInfo.getFilePath());
        getActivity().setResult(-1, intent);
        FileSelectorUtil.cleanFileInfo();
        getActivity().finish();
    }
}