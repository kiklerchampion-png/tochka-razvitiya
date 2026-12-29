package ru.tochkarazvitiya.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "generations")
public class Generation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private AppUser user;
    @Column(nullable = false)
    private String toolType;
    @Column(nullable = false, length = 3000)
    private String prompt;
    @Lob @Column(nullable = false)
    private String result;
    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    protected Generation() {}
    public Generation(AppUser user, String toolType, String prompt, String result) {
        this.user=user; this.toolType=toolType; this.prompt=prompt; this.result=result;
    }
    public Long getId(){return id;}
    public String getToolType(){return toolType;}
    public String getPrompt(){return prompt;}
    public String getResult(){return result;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public AppUser getUser(){return user;}
}
