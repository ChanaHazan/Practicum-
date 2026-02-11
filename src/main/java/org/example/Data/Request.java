package org.example.Data;

import java.util.Date;

public class Request extends Inquiry{
    int Code;
    String descreption;
    Date LocalDateTime;
    Date creationDate;

    public Request() {
        super();
    }
    public void fillDataByUser(int code, String desc, Date LocalDateTime,Date creationDate){
        Code = code;
        this.localDateTime = localDateTime;
        this.descreption = descreption;
        this.creationDate = creationDate;
    }
}
