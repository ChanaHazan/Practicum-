package org.example.Data;

import java.util.Date;

public class Complaint extends Inquiry{
    int Code;
    String descreption;
    Date LocalDateTime;
    Date creationDate;
    String assignedBranch;


    public Complaint() {
        super();
    }
    public void fillDataByUser(int code, String desc, Date LocalDateTime,Date creationDate){
        Code = code;
        this.localDateTime = localDateTime;
        this.descreption = descreption;
        this.creationDate = creationDate;
    }

    public void Handaling()
    {
        System.out.println(descreption +", code: "+ Code);
    }
}
