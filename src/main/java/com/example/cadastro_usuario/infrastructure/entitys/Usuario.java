package com.example.cadastro_usuario.infrastructure.entitys;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table (name = "usuario")  //saber que é uma tabela
@Entity                   //esse tbm tem que por pelo msm motivo

public class Usuario {

    //primeira coluna
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)     //o que tem @ é do framework
    private Integer id;  // nao é variavel normal, propósitos maiores, por iso é um Integer, um obj, variaveis complexas precisam de tipos complexos

    //segunda coluna
    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "nome")
    private String nome;


}
