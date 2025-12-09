package com.example.demo.dto;



public class MaterialResponseDTO extends MaterialRequestDTO{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    private boolean prestado;

}
