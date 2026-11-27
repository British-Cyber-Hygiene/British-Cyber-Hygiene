package com.SinghCyberHygiene.ComercialSite.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
@Entity
@Table(name="querydetails")
public class QueryDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    private String title;
    private String querytype;
    private String query_type;
    private String priority;
    private String discription;
    private String gdprconsent;
    private String status = "OPEN";
    private String action ;
    private String referenceCode;
    private Long phone;
    private LocalDateTime consentTimestamp;
    private String consentText;
    private String ipAddress;
    private String trackingId;


    }


    //public boolean getgdprConsent() {
      //  return true;
    //}
/*
    public void setTrackingId(String trackingId) {
        this.trackingId = trackingId;
    }

    public String getTrackingId() {
        return trackingId;
    }*/
    /*// getters & setters
    public boolean isConsentGiven() { return consentGiven; }
    public void setConsentGiven(boolean consentGiven) { this.consentGiven = consentGiven; }
    public LocalDateTime getConsentTimestamp() { return consentTimestamp; }
    public void setConsentTimestamp(LocalDateTime consentTimestamp) { this.consentTimestamp = consentTimestamp; }
    public String getConsentText() { return consentText; }
    public void setConsentText(String consentText) { this.consentText = consentText; }
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
}*/

