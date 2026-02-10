package peaksoft.springboot.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;


import java.util.List;

@Entity
@Table(name = "hospitals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Hospital{
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "hospital_gen"
    )
    @SequenceGenerator(
            name = "hospital_gen",
            sequenceName = "hospital_seq",
            allocationSize = 1
    )
    Long id;
    @Column(nullable = false)
    String name;
    @Column(nullable = false)
    String address;
    @OneToMany(mappedBy = "hospital", cascade = {CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    List<Doctor> doctors;
    @OneToMany(mappedBy = "hospital", cascade = {CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    List<Patient> patients;
    @OneToMany(mappedBy = "hospital", cascade = {CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH, CascadeType.REMOVE})
    List<Department> departments;
    @OneToMany(mappedBy = "hospital", cascade = {CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    List<Appointment> appointments;
}