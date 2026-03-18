package com.example.GUIA_N1.model;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class prestamo {

    private int idPrestamo;
    private String idLibro;
    private String runSolicitante;
    private Date fechaSolicitud;
    private Date fechaEntrega;
    private int cantidadDias;
    private int multas;

}
