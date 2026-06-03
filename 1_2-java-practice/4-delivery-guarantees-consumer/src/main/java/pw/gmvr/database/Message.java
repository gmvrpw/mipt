package pw.gmvr.database;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Entity
@Table(name = "messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String producerName;
    private String author;
    private String text;

    public Message() {
    }
    public Message(String producerName, String author, String text) {
        this.producerName = producerName;
        this.author = author;
        this.text = text;
    }
}