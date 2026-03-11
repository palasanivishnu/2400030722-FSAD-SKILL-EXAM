package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name="ticket")
public class Ticket {

@Id
int id;
String name;
String date;
String status;
String source;
String destination;

public Ticket(){}

public Ticket(int id,String name,String date,String status,String source,String destination){
this.id=id;
this.name=name;
this.date=date;
this.status=status;
this.source=source;
this.destination=destination;
}
}