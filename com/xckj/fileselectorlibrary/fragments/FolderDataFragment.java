package com.xckj.fileselectorlibrary.fragments;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.model.FileInfo;
import com.xckj.fileselectorlibrary.selector.DefaultFileIconCreator;
import com.xckj.fileselectorlibrary.selector.FileSelectorView;
import java.io.File;

public class FolderDataFragment extends BaseFileSelectorFragment {
    private TextView curPathTextView;
    private String fileSelectType;
    private FileSelectorView fileSelectorView;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_folder, viewGroup, false);
        this.fileSelectorView = (FileSelectorView) inflate.findViewById(R.id.file_selector_view);
        this.curPathTextView = (TextView) inflate.findViewById(R.id.txt_cur_path);
        upOrder();
        if (bundle != null) {
            this.fileSelectType = bundle.getString("fileType");
        } else {
            this.fileSelectType = getArguments().getString("fileType");
        }
        this.fileSelectorView.setSelectFilter(this.fileSelectType);
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        this.curPathTextView.setText(externalStorageDirectory.getAbsolutePath());
        this.fileSelectorView.setCurrentDirectory(externalStorageDirectory);
        this.fileSelectorView.setFileIconCreator(new FileSelectorView.FileIconCreator() { // from class: com.xckj.fileselectorlibrary.fragments.FolderDataFragment.1
            @Override // com.xckj.fileselectorlibrary.selector.FileSelectorView.FileIconCreator
            public Drawable getIcon(File file) {
                if (file == null) {
                    return FolderDataFragment.this.getResources().getDrawable(R.drawable.file_common);
                }
                return new DefaultFileIconCreator(FolderDataFragment.this.getContext().getApplicationContext()).getIcon(file);
            }
        });
        this.fileSelectorView.setOnFileSelectedListener(new FileSelectorView.OnFileSelectedListener() { // from class: com.xckj.fileselectorlibrary.fragments.FolderDataFragment.2
            @Override // com.xckj.fileselectorlibrary.selector.FileSelectorView.OnFileSelectedListener
            public void onSelected(FileInfo fileInfo) {
                FolderDataFragment.this.onFileSelected(fileInfo);
            }

            @Override // com.xckj.fileselectorlibrary.selector.FileSelectorView.OnFileSelectedListener
            public void onFilePathChanged(File file) {
                FolderDataFragment.this.curPathTextView.setText(file.getAbsolutePath());
            }
        });
        return inflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("fileType", this.fileSelectType);
        super.onSaveInstanceState(bundle);
    }

    public void reset(View view) {
        this.fileSelectorView.setTextSize(30.0f);
        this.fileSelectorView.setIconSize(200);
        this.fileSelectorView.setTextColor(-65536);
    }

    public void upOrder() {
        this.fileSelectorView.setFileSortComparator(new FileSelectorView.FileAscSortComparator());
    }

    public void downOrder() {
        this.fileSelectorView.setFileSortComparator(new FileSelectorView.FileDesSortComparator());
    }
}