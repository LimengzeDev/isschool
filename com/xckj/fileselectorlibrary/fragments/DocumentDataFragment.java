package com.xckj.fileselectorlibrary.fragments;

import android.app.ProgressDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.adapter.FolderDataRecycleAdapter;
import com.xckj.fileselectorlibrary.fragments.BaseFileSelectorFragment;
import com.xckj.fileselectorlibrary.model.FileInfo;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import com.xckj.fileselectorlibrary.utils.FileTimeComparator;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class DocumentDataFragment extends BaseFileSelectorFragment {
    private String fileNameFilter;
    private ImageView noFilePage;
    private ProgressDialog progressDialog;
    private RecyclerView rvDoc;
    private ArrayList<FileInfo> fileData = new ArrayList<>();
    private boolean isVisibleToUser = false;
    private boolean isGetDataFinish = false;
    public FileTimeComparator comparator = new FileTimeComparator();
    private Handler mHandler = new Handler() { // from class: com.xckj.fileselectorlibrary.fragments.DocumentDataFragment.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                if (DocumentDataFragment.this.isAdded() && DocumentDataFragment.this.getActivity() != null && !DocumentDataFragment.this.getActivity().isFinishing() && DocumentDataFragment.this.progressDialog != null) {
                    DocumentDataFragment.this.progressDialog.dismiss();
                }
                DocumentDataFragment.this.initData();
            }
            super.handleMessage(message);
        }
    };

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getData();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_document, viewGroup, false);
        this.rvDoc = inflate.findViewById(R.id.rv_doc);
        this.noFilePage = (ImageView) inflate.findViewById(R.id.error_page);
        ArrayList<FileInfo> arrayList = this.fileData;
        if (arrayList != null && arrayList.size() > 0) {
            initData();
        }
        return inflate;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.xckj.fileselectorlibrary.fragments.DocumentDataFragment$2] */
    private void getData() {
        if (this.isVisibleToUser) {
            ProgressDialog progressDialog = new ProgressDialog(getActivity(), 3);
            this.progressDialog = progressDialog;
            progressDialog.setMessage(getString(R.string.loading));
            this.progressDialog.setCanceledOnTouchOutside(false);
            this.progressDialog.show();
        }
        String string = getArguments().getString("fileFilter");
        this.fileNameFilter = string;
        if (IsStringUtil.isEmpty(string)) {
            this.fileNameFilter = FileSelectorUtil.FILE_SELECT_TYPE_ALL;
        }
        new Thread() { // from class: com.xckj.fileselectorlibrary.fragments.DocumentDataFragment.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                DocumentDataFragment.this.getFolderData();
            }
        }.start();
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    public void setUserVisibleHint(boolean z) {
        ProgressDialog progressDialog;
        this.isVisibleToUser = z;
        if (z && !this.isGetDataFinish && (((progressDialog = this.progressDialog) == null || !progressDialog.isShowing()) && getActivity() != null && !isAdded() && !getActivity().isFinishing())) {
            ProgressDialog progressDialog2 = new ProgressDialog(getActivity(), 3);
            this.progressDialog = progressDialog2;
            progressDialog2.setMessage(getString(R.string.loading));
            this.progressDialog.setCanceledOnTouchOutside(false);
            this.progressDialog.show();
        }
        super.setUserVisibleHint(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        if (!isAdded() || getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        boolean z = getArguments().getBoolean("is_image");
        BaseFileSelectorFragment.OnRecyclerItemClickListener onRecyclerItemClickListener = new BaseFileSelectorFragment.OnRecyclerItemClickListener() { // from class: com.xckj.fileselectorlibrary.fragments.DocumentDataFragment.3
            @Override // com.xckj.fileselectorlibrary.fragments.BaseFileSelectorFragment.OnRecyclerItemClickListener
            public void onItemClick(int i, List<FileInfo> list) {
                DocumentDataFragment.this.onFileSelected(list.get(i));
            }
        };
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        ArrayList<FileInfo> arrayList = this.fileData;
        if (arrayList != null && arrayList.size() > 0) {
            this.noFilePage.setVisibility(8);
            this.rvDoc.setVisibility(0);
            this.rvDoc.setLayoutManager(linearLayoutManager);
            this.rvDoc.setAdapter(new FolderDataRecycleAdapter(getActivity(), this.fileData, z, onRecyclerItemClickListener));
            return;
        }
        this.noFilePage.setVisibility(0);
        this.rvDoc.setVisibility(8);
    }

    public void getFolderData() {
        this.isGetDataFinish = false;
        getAllDocumentData();
        this.mHandler.sendEmptyMessage(1);
        this.isGetDataFinish = true;
    }

    public void getDocumentData(int i) {
        String[] strArr = {"_id", "mime_type", "_size", "date_modified", "_data"};
        String str = i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "" : "(_data LIKE '%.txt')" : "(_data LIKE '%.pdf')" : "(_data LIKE '%.ppt' or _data LIKE '%.pptx')" : "(_data LIKE '%.xls' or _data LIKE '%.xlsx')" : "(_data LIKE '%.doc' or _data LIKE '%.docx')";
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        Cursor query = getActivity().getContentResolver().query(MediaStore.Files.getContentUri("external"), strArr, str, null, "_data DESC");
        int columnIndexOrThrow = query != null ? query.getColumnIndexOrThrow("_data") : 0;
        while (query.moveToNext()) {
            String string = query.getString(columnIndexOrThrow);
            File file = new File(string);
            FileInfo fileInfoFromFile = FileSelectorUtil.getFileInfoFromFile(file);
            if (FileSelectorUtil.FILE_SELECT_TYPE_ALL.equals(this.fileNameFilter) || string.endsWith(this.fileNameFilter)) {
                if (file.exists() && file.isFile()) {
                    this.fileData.add(fileInfoFromFile);
                }
            }
        }
        query.close();
    }

    public void getAllDocumentData() {
        int i;
        String[] strArr = {"_id", "mime_type", "_size", "date_modified", "_data"};
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        Cursor query = getActivity().getContentResolver().query(MediaStore.Files.getContentUri("external"), strArr, "(_data LIKE '%.doc' or _data LIKE '%.docx' or _data LIKE '%.xls' or _data LIKE '%.xlsx' or _data LIKE '%.ppt' or _data LIKE '%.pptx' or _data LIKE '%.pdf' or _data LIKE '%.txt')", null, "date_modified DESC");
        int i2 = 0;
        if (query != null) {
            i2 = query.getColumnIndexOrThrow("_data");
            i = query.getColumnIndexOrThrow("_size");
        } else {
            i = 0;
        }
        while (query.moveToNext()) {
            String string = query.getString(i2);
            long j = query.getLong(i);
            File file = new File(string);
            FileInfo fileInfoFromFile = FileSelectorUtil.getFileInfoFromFile(file);
            if (FileSelectorUtil.FILE_SELECT_TYPE_ALL.equals(this.fileNameFilter) || string.endsWith(this.fileNameFilter)) {
                if (file.exists() && file.isFile() && j > 0) {
                    this.fileData.add(fileInfoFromFile);
                }
            }
        }
        query.close();
        Collections.sort(this.fileData, this.comparator);
    }

    public void changeFileSelect() {
        Iterator<FileInfo> it = this.fileData.iterator();
        while (it.hasNext()) {
            FileInfo next = it.next();
            next.setIsSelect(0);
            Iterator<FileInfo> it2 = FileSelectorUtil.getFileInfoData().iterator();
            while (it2.hasNext()) {
                if (it2.next().getFilePath().equals(next.getFilePath())) {
                    next.setIsSelect(1);
                }
            }
        }
    }
}