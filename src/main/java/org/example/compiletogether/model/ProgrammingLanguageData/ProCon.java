package org.example.compiletogether.model.ProgrammingLanguageData;

public class ProCon {
    private int id;
    private boolean pro;
    private String reason;

    public ProCon(boolean pro, String reason) {
        this.id = 0;
        this.pro = pro;
        this.reason = reason;
    }

    public ProCon(int id, boolean pro, String reason) {
        this.id = id;
        this.pro = pro;
        this.reason = reason;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isPro() {
        return pro;
    }

    public void setPro(boolean pro) {
        this.pro = pro;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
