package models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Plataforma {
    private List<Estudante> estudantes;
    private List<Bootcamp> bootcamps;
    private List<Matricula> matriculas;

    public Plataforma() {
        this.estudantes = new ArrayList<>();
        this.bootcamps = new ArrayList<>();
        this.matriculas = new ArrayList<>();
    }

    public void cadastrarEstudante(Estudante estudante) {
        this.estudantes.add(estudante);
    }

    public void cadastrarBootcamp(Bootcamp bootcamp) {
        this.bootcamps.add(bootcamp);
    }

    public void matricular(Estudante estudante, Bootcamp bootcamp) {
        this.matriculas.add(new Matricula(bootcamp, estudante));
    }
    
    public Estudante procurarEstudante(int estudanteId) throws Exception {
        Estudante estudante = this.estudantes.get(estudanteId);
        if (estudante == null) {
            throw new Exception("Estudante não encontrado");
        }
        return estudante;
    }

    public Bootcamp procurarBootcamp(int bootcampId) throws Exception {
        Bootcamp bootcamp = this.bootcamps.get(bootcampId);
        if (bootcamp == null) {
            throw new Exception("Bootcamp não encontrado");
        }
        return bootcamp;
    }

    public Matricula procurarMatricula(int matriculaId) throws Exception {
        Matricula matricula = this.matriculas.get(matriculaId);
        if (matricula == null) {
            throw new Exception("Matrícula não encontrada");
        }
        return matricula;
    }

    public List<Estudante> getEstudantes() {
        return this.estudantes;
    }

    public List<Bootcamp> getBootcamps() {
        return this.bootcamps;
    }

    public List<Matricula> getMatriculas() {
        return this.matriculas;
    }
}
