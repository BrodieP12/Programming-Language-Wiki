package org.example.compiletogether.model.ProgrammingLanguageData;

public class ProCon {
    private boolean isPro;
    private String reason;

    public ProCon(boolean isPro, String reason) {
        this.isPro = isPro;
        this.reason = reason;
    }

    public boolean isPro() {
        return isPro;
    }

    public void setPro(boolean pro) {
        isPro = pro;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
