package com.example.healthdiary;

public class Record {
    private String date;
    private String systolic;
    private String diastolic;
    private String pulse;
    private String sugar;
    private String feeling;
    private String note;

    public Record(String date, String systolic, String diastolic, String pulse, String sugar, String feeling, String note) {
        this.date = date;
        this.systolic = systolic;
        this.diastolic = diastolic;
        this.pulse = pulse;
        this.sugar = sugar;
        this.feeling = feeling;
        this.note = note;
    }

    public String getDate() { return date; }
    public String getSystolic() { return systolic; }
    public String getDiastolic() { return diastolic; }
    public String getPulse() { return pulse; }
    public String getSugar() { return sugar; }
    public String getFeeling() { return feeling; }
    public String getNote() { return note; }
}