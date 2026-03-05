package com.coding.vehicle.entity;

import javax.persistence.*;

@Entity
@Table(name="cancellationreasons")
public class CancellationReasons {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="cancellationid")
    private int cancellationId;

    private String reasons;
    private boolean status;

    public CancellationReasons(){

    }

    public CancellationReasons(int cancellationId, String reasons, boolean status) {
        this.cancellationId = cancellationId;
        this.reasons = reasons;
        this.status = status;
    }

    public int getCancellationId() {
        return cancellationId;
    }

    public void setCancellationId(int cancellationId) {
        this.cancellationId = cancellationId;
    }

    public String getReasons() {
        return reasons;
    }

    public void setReasons(String reasons) {
        this.reasons = reasons;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CancellationReasons{" +
                "cancellationId=" + cancellationId +
                ", reasons='" + reasons + '\'' +
                ", status=" + status +
                '}';
    }
}
