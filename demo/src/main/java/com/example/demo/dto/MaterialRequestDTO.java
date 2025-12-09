package com.example.demo.dto;

public class MaterialRequestDTO {
    public class material{
        private String titulo;
        private String tipo; //libro o revista
    }

    public class libro extends material{
        private int paginas;
    }

    public class revista extends material{
        private int edicion;
    }
}
