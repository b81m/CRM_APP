package ru.crm.CRM_APP.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "teachers")
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "teacher_sequence")
    @SequenceGenerator(name = "teacher_sequence", sequenceName = "teacher_sequence", allocationSize = 5)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "appearance_image_name")
    private String appearanceImageName;
    @Column(name = "image_type")
    private String imageType;

    public Teacher(MultipartFile teacherImage, User user) {
        this.user = user;
        this.appearanceImageName = teacherImage.getOriginalFilename();
        this.imageType = teacherImage.getContentType();
    }
}
