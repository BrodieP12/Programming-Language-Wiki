package org.example.compiletogether.model.ProgrammingLanguageData;

public class FileExtensions {
    private int id;
    private String fileExtension;

    public FileExtensions(String fileExtension) {
        this.id = 0;
        this.fileExtension = fileExtension;
    }

    public FileExtensions(int id, String fileExtension) {
        this.id = id;
        this.fileExtension = fileExtension;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFileExtension() {
        return fileExtension;
    }

    public void setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension;
    }
}
