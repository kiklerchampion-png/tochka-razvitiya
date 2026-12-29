package ru.tochkarazvitiya.library.validation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class GenerationInput {
    @NotBlank(message = "Укажи тему или задачу.")
    @Size(max = 1200, message = "Слишком длинный запрос.")
    private String topic;
    @Size(max = 100) private String subject = "";
    @Size(max = 40) private String grade = "";
    @Size(max = 100) private String format = "";
    @Size(max = 100) private String difficulty = "";
    @Size(max = 200) private String extra = "";

    public String getTopic(){return topic;}
    public void setTopic(String topic){this.topic=topic;}
    public String getSubject(){return subject;}
    public void setSubject(String subject){this.subject=subject;}
    public String getGrade(){return grade;}
    public void setGrade(String grade){this.grade=grade;}
    public String getFormat(){return format;}
    public void setFormat(String format){this.format=format;}
    public String getDifficulty(){return difficulty;}
    public void setDifficulty(String difficulty){this.difficulty=difficulty;}
    public String getExtra(){return extra;}
    public void setExtra(String extra){this.extra=extra;}
}
