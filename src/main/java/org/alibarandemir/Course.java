package org.alibarandemir;

public class Course {

    private String name;
    private int note;

    public Course(String name){
        this.name=name;
        this.note=0;
    }


    public boolean isValidNote(int note){
        if(note<0 && note<100){
            return true;
        }
        return false;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNote() {
        return note;
    }

    public void setNote(int note) {
        this.note = note;
    }
}
