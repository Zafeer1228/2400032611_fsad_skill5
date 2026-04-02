
package com.example.autowired;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 501;
    private String name = "Spring Professional";
    private String dateOfCompletion = "2026-03-10";

    public String toString() {
        return "Certification ID: " + id +
               ", Name: " + name +
               ", Date Of Completion: " + dateOfCompletion;
    }
}
