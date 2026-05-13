package edu.pja.sri.mkochanowskaS35136.sri04_jms.model;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AlertMessage {

    private long carStatusId;

    private String alertType;

    private String message;

    private boolean seriousFailure;
}
