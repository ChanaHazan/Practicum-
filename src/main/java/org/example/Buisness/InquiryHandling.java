package org.example.Buisness;

import org.example.Data.Complaint;
import org.example.Data.Inquiry;
import org.example.Data.Question;
import org.example.Data.Request;

import java.util.Scanner;


public class InquiryHandling extends Thread{
    Scanner scan=new Scanner(System.in);
    private Inquiry currentInquiry;

    public void createInquiry(){
        System.out.println("enter: 1-question , 2-request , 3-complaint");
        int x=scan.nextInt();
        switch (x){
            case 1:
                currentInquiry=new Question();
                break;
            case 2:
                currentInquiry=new Request();
                break;
            case 3:
                currentInquiry=new Complaint();
                break;
            default:
                break;
        }
    }
}
