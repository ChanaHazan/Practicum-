package org.example.Data;

import java.util.Date;

public class Inquiry {
    static Integer nextCodeVal = 0;
    int Code;
    String descreption;
    Date localDateTime;
    Date creationDate;

    public Inquiry() {
        Code = 0;
        this.localDateTime = localDateTime;
        this.descreption = "";
        this.creationDate = localDateTime;
    }

    public void fillDataByUser(int code, String desc, Date LocalDateTime,Date creationDate){
        Code = code;
        this.localDateTime = localDateTime;
        this.descreption = descreption;
        this.creationDate = creationDate;
    }

}
