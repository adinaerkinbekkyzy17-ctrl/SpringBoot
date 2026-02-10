package peaksoft.springboot.entity;

import jakarta.persistence.*;

import lombok.*;
import lombok.experimental.FieldDefaults;
import peaksoft.springboot.enums.Gender;


import java.util.List;

@Entity
@Table(name = "patients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Patient {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "patient_gen"
    )
    @SequenceGenerator(
            name = "patient_gen",
            sequenceName = "patient_seq",
            allocationSize = 1
    )
    Long id;

    @Column(nullable = false)
    String firstName;

    @Column(nullable = false)
    String lastName;
    private Integer age;



    @Column(nullable = false)
    String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    Gender gender;

    @Column(nullable = false, unique = true)
    String email;

    @ManyToOne(
            cascade = {CascadeType.MERGE, CascadeType.DETACH},
            optional = false
    )
    @JoinColumn(name = "hospital_id", nullable = false)
    Hospital hospital;

    @OneToMany(
            mappedBy = "patient",
            cascade = {
                    CascadeType.MERGE,
                    CascadeType.REFRESH,
                    CascadeType.DETACH
            }
    )
    List<Appointment> appointments;
}