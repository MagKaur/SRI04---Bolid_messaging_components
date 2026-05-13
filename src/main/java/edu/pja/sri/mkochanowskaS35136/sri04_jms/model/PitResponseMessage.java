package edu.pja.sri.mkochanowskaS35136.sri04_jms.model;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PitResponseMessage {

    private long requestId;

    private boolean accepted;

    private String message;
}
