package org.mockito.cglib.transform;

import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Vector;
import org.apache.tools.ant.BuildException;
import org.apache.tools.ant.Project;
import org.apache.tools.ant.Task;
import org.apache.tools.ant.types.FileSet;

public abstract class AbstractProcessTask extends Task {
    private Vector filesets = new Vector();

    protected void beforeExecute() throws BuildException {
    }

    protected abstract void processFile(File file) throws Exception;

    public void addFileset(FileSet fileSet) {
        this.filesets.addElement(fileSet);
    }

    protected Collection getFiles() {
        HashMap hashMap = new HashMap();
        Project project = getProject();
        for (int i = 0; i < this.filesets.size(); i++) {
            FileSet fileSet = (FileSet) this.filesets.elementAt(i);
            String[] includedFiles = fileSet.getDirectoryScanner(project).getIncludedFiles();
            File dir = fileSet.getDir(project);
            for (String str : includedFiles) {
                File file = new File(dir, str);
                hashMap.put(file.getAbsolutePath(), file);
            }
        }
        return hashMap.values();
    }

    public void execute() throws BuildException {
        beforeExecute();
        for (File file : getFiles()) {
            try {
                processFile(file);
            } catch (Exception e) {
                throw new BuildException(e);
            }
        }
    }
}