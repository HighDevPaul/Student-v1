public class Student {


    private int numărMatricol;
    private String prenume;
    private String nume;
    private String formațieDeStudiu;


    public Student(int numărMatricol, String prenume, String nume, String formațieDeStudiu) {
        this.numărMatricol = numărMatricol;
        this.prenume = prenume;
        this.nume = nume;
        this.formațieDeStudiu = formațieDeStudiu;
    }


    @Override
    public String toString() {
        return "Student {" +
                "\n  Număr Matricol  : " + numărMatricol +
                "\n  Prenume         : " + prenume +
                "\n  Nume            : " + nume +
                "\n  Formație Studiu : " + formațieDeStudiu +
                "\n}";
    }


    public static void main(String[] args) {
        Student student = new Student(12345, "Ion", "Popescu", "CTI-RO 1A");
        System.out.println(student);
    }
}