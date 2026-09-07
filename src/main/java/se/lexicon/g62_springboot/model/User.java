package se.lexicon.g62_springboot.model;

import lombok.*;

import java.time.Instant;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode

public class User {

    private Long id;
    private String email;
    private String fullName;
    private Instant createDate;

}
