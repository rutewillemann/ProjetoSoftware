package memory;

import entity.*;

import java.util.*;

public class BancoMemoria {

    public static List<Candidato> candidatos = new ArrayList<>();
    public static Map<String, Perfil> perfis = new HashMap<>();
    public static List<ONG> ongs = new ArrayList<>();
    public static List<Campanha> campanhas = new ArrayList<>();

    static {
        // Candidatos para testar
        Candidato c1 = new Candidato("12312312300", "filano@gmail.com"); candidatos.add(c1);
        Candidato c2 = new Candidato("45645645600", "cicrano@outlook.com"); candidatos.add(c2);
        Candidato c3 = new Candidato("78978978900", "beltrano@hotmail.com"); candidatos.add(c3);

        // Perfil
        perfis.put(c1.getCpf(), new Perfil(
                c1,
                List.of(
                        new Habilidade("Comunicação", "Avançado"),
                        new Habilidade("Organização", "Intermediário")
                ),
                List.of(
                        new Interesse("Educação", "Social"),
                        new Interesse("Inclusão", "Humanitário")
                )
        ));

        perfis.put(c2.getCpf(), new Perfil(
                c2,
                List.of(
                        new Habilidade("TI", "Avançado")
                ),
                List.of(
                        new Interesse("Tecnologia", "Digital")
                )
        ));

        perfis.put(c3.getCpf(), new Perfil(
                c3,
                List.of(
                        new Habilidade("Design", "Intermediário")
                ),
                List.of(
                        new Interesse("Arte", "Cultural")
                )
        ));

        // ONGs
        ongs.add(new ONG(1L, "ONG Educação"));
        ongs.add(new ONG(2L, "ONG Ambiental"));
        ongs.add(new ONG(3L, "ONG Tecnologia"));


        // Campanhas
        campanhas.add(new Campanha(1L, "Campanha Educação"));
        campanhas.add(new Campanha(2L, "Campanha Ambiental"));
        campanhas.add(new Campanha(303L, "Campanha Aula de Programação"));
    }
}
