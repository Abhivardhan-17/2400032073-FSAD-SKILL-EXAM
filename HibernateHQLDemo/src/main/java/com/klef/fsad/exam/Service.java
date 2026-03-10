package com.klef.fsad.exam;

import jakarta.persistence.*;

@Entity
public class Service {

@Id
@GeneratedValue
private int id;

String name;
String date;
String status;

}