package main.java.com.example.demo.dto;

public class MaterialResponseDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @positice(message = "elija entre revista o libro")
    private String tipo;
    
    private boolean prestado;

    public 
}
